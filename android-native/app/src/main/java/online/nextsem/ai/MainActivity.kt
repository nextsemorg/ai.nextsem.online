package online.nextsem.ai

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.OAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.messaging.FirebaseMessaging
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private fun nowIsoUtc(): String = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
    timeZone = TimeZone.getTimeZone("UTC")
}.format(Date())

class MainActivity : ComponentActivity() {
    private val auth by lazy { FirebaseAuth.getInstance() }
    private val db by lazy { FirebaseFirestore.getInstance() }
    private lateinit var googleSignInClient: GoogleSignInClient

    private var currentUserState by mutableStateOf<FirebaseUser?>(null)
    private var authErrorState by mutableStateOf("")
    private var isSigningIn by mutableStateOf(false)

    private val notifPermLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    private fun startWebGoogleFallback(priorCode: Int? = null) {
        val provider = OAuthProvider.newBuilder("google.com").build()
        auth.startActivityForSignInWithProvider(this, provider)
            .addOnSuccessListener {
                isSigningIn = false
                authErrorState = ""
                currentUserState = auth.currentUser
            }
            .addOnFailureListener { e ->
                isSigningIn = false
                val prefix = if (priorCode != null) "GSI($priorCode) -> " else ""
                authErrorState = "${prefix}Sign-In failed: ${e.localizedMessage ?: "Unknown error"}"
            }
    }

    private val signInLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { res ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(res.data)
        try {
            val account = task.getResult(ApiException::class.java)
            val idToken = account.idToken
            if (idToken == null) {
                startWebGoogleFallback(null)
                return@registerForActivityResult
            }
            auth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null))
                .addOnSuccessListener {
                    isSigningIn = false
                    authErrorState = ""
                    currentUserState = auth.currentUser
                }
                .addOnFailureListener { e ->
                    isSigningIn = false
                    authErrorState = "Firebase Auth error: ${e.localizedMessage}"
                }
        } catch (e: ApiException) {
            if (e.statusCode == 12501) {
                isSigningIn = false
                authErrorState = "Sign-In cancelled. Please choose your Google account."
            } else {
                startWebGoogleFallback(e.statusCode)
            }
        } catch (e: Exception) {
            isSigningIn = false
            authErrorState = "Sign-In error: ${e.localizedMessage}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val webClientId = runCatching { getString(R.string.default_web_client_id) }
            .getOrDefault("454349991008-92mdsqhf4sfog109tu6n6l0pgtmqb7e5.apps.googleusercontent.com")
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)
        currentUserState = auth.currentUser

        // Native Google Play In-App Update check
        try {
            val appUpdateManager = AppUpdateManagerFactory.create(this)
            appUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
                if (info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                    info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
                ) {
                    @Suppress("DEPRECATION")
                    appUpdateManager.startUpdateFlowForResult(info, AppUpdateType.IMMEDIATE, this, 9001)
                }
            }
        } catch (_: Exception) {}

        // Subscribe to FCM topic for broadcast update & lesson notifications + ask Android 13+ permission
        try {
            FirebaseMessaging.getInstance().subscribeToTopic("all_users")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
            val wm = WorkManager.getInstance(this)
            val constraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val periodic = PeriodicWorkRequestBuilder<UpdateCheckWorker>(6, TimeUnit.HOURS)
                .setConstraints(constraints)
                .build()
            wm.enqueueUniquePeriodicWork("nextsem_update_check", ExistingPeriodicWorkPolicy.KEEP, periodic)
            wm.enqueue(OneTimeWorkRequestBuilder<UpdateCheckWorker>().setConstraints(constraints).build())
        } catch (_: Exception) {}

        val chapters = LessonRepository.loadChapters(this)
        val (jobsFeed, videosFeed) = FeedRepository.loadFeeds(this)

        setContent {
            val prefs = remember { getSharedPreferences("nextsem_native", Context.MODE_PRIVATE) }
            var themeMode by remember { mutableStateOf(prefs.getString("theme", "light") ?: "light") }
            val scope = rememberCoroutineScope()

            val colors = when (themeMode) {
                "dark" -> darkColorScheme(
                    primary = Color(0xFF818CF8),
                    background = Color(0xFF0B1120),
                    surface = Color(0xFF1E293B)
                )
                "coffee" -> darkColorScheme(
                    primary = Color(0xFFD97706),
                    background = Color(0xFF17110D),
                    surface = Color(0xFF281E17)
                )
                else -> lightColorScheme(
                    primary = Color(0xFF6366F1),
                    background = Color(0xFFF8FAFC),
                    surface = Color(0xFFFFFFFF)
                )
            }
            val themeIcon = when (themeMode) { "dark" -> "🌙"; "coffee" -> "☕"; else -> "☀️" }
            fun cycleTheme() {
                themeMode = when (themeMode) { "light" -> "dark"; "dark" -> "coffee"; else -> "light" }
                prefs.edit().putString("theme", themeMode).apply()
            }

            val isLightTheme = themeMode == "light"
            val view = LocalView.current
            SideEffect {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = isLightTheme
                    isAppearanceLightNavigationBars = isLightTheme
                }
            }

            MaterialTheme(colorScheme = colors) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                val user = currentUserState
                if (user == null) {
                    LandingHeroScreen(
                        jobs = jobsFeed,
                        videos = videosFeed,
                        onSignIn = {
                            authErrorState = ""
                            isSigningIn = true
                            try {
                                signInLauncher.launch(googleSignInClient.signInIntent)
                            } catch (e: Exception) {
                                Toast.makeText(this@MainActivity, "Opening browser sign-in...", Toast.LENGTH_SHORT).show()
                                startWebGoogleFallback()
                            }
                        },
                        onCycleTheme = { cycleTheme() },
                        themeIcon = themeIcon,
                        authError = authErrorState,
                        isSigningIn = isSigningIn
                    )
                } else {
                    var loaded by remember(user.uid) { mutableStateOf(false) }
                    var forceOnboarding by remember(user.uid) { mutableStateOf(false) }
                    var draft by remember(user.uid) { mutableStateOf(OnboardingDraft()) }
                    var passedSet by remember(user.uid) { mutableStateOf(setOf<String>()) }
                    var quizSet by remember(user.uid) { mutableStateOf(setOf<String>()) }
                    var streak by remember(user.uid) { mutableStateOf(1) }
                    var learners by remember { mutableStateOf<List<LearnerPublic>>(emptyList()) }
                    var adminStudents by remember { mutableStateOf<List<AdminStudent>>(emptyList()) }
                    var unlockedAll by remember(user.uid) { mutableStateOf(false) }
                    var unlockedIds by remember(user.uid) { mutableStateOf(setOf<String>()) }
                    val isAdmin = (user.email ?: "").equals("nextsem.academy@gmail.com", ignoreCase = true)
                    var onbMsg by remember { mutableStateOf("") }
                    var onbErr by remember { mutableStateOf(false) }

                    var tab by remember { mutableStateOf(0) }
                    var chapIdx by remember { mutableStateOf(0) }
                    val allLessons = remember(chapters) { chapters.flatMap { it.lessons } }
                    var activeId by remember { mutableStateOf(allLessons.firstOrNull()?.id ?: "01") }

                    suspend fun syncCloud(pSet: Set<String>, qSet: Set<String>, dr: OnboardingDraft) {
                        val xp = pSet.size * 100 + qSet.size * 50
                        val rank = when {
                            xp >= 2800 -> "AI Engineer 2027"
                            xp >= 2000 -> "Agent Architect"
                            xp >= 1200 -> "RAG Builder"
                            xp >= 400 -> "Python Explorer"
                            else -> "Novice"
                        }
                        val draftMap = mapOf(
                            "gh" to dr.gh, "ghOk" to dr.ghOk,
                            "li" to dr.li, "liOk" to dr.liOk,
                            "nk" to dr.nk, "nkOk" to dr.nkOk,
                            "cvOk" to dr.cvOk, "cvLiOk" to dr.cvLiOk, "cvNkOk" to dr.cvNkOk
                        )
                        val studentData = mapOf(
                            "uid" to user.uid,
                            "name" to (user.displayName ?: user.email?.substringBefore("@") ?: "Student"),
                            "email" to (user.email ?: ""),
                            "photoURL" to (user.photoUrl?.toString() ?: ""),
                            "xp" to xp,
                            "streak" to streak,
                            "passedIds" to pSet.toList(),
                            "quizIds" to qSet.toList(),
                            "rank" to rank,
                            "onboardingDraft" to draftMap,
                            "updatedAt" to nowIsoUtc()
                        )
                        val learnerData = mapOf(
                            "uid" to user.uid,
                            "name" to (user.displayName ?: user.email?.substringBefore("@") ?: "Learner"),
                            "photoURL" to (user.photoUrl?.toString() ?: ""),
                            "xp" to xp,
                            "streak" to streak,
                            "doneCount" to pSet.size,
                            "rank" to rank,
                            "day1Ready" to pSet.contains("00"),
                            "updatedAt" to nowIsoUtc()
                        )
                        try {
                            db.collection("students").document(user.uid).set(studentData, SetOptions.merge()).await()
                            db.collection("learners").document(user.uid).set(learnerData, SetOptions.merge()).await()
                        } catch (_: Exception) {}
                    }

                    LaunchedEffect(user.uid) {
                        try {
                            val snap = db.collection("students").document(user.uid).get().await()
                            if (snap.exists()) {
                                val p = (snap.get("passedIds") as? List<*>)?.mapNotNull { it?.toString() }?.toSet() ?: emptySet()
                                val q = (snap.get("quizIds") as? List<*>)?.mapNotNull { it?.toString() }?.toSet() ?: emptySet()
                                val dMap = snap.get("onboardingDraft") as? Map<*, *>
                                val dr = OnboardingDraft(
                                    gh = dMap?.get("gh")?.toString() ?: "",
                                    ghOk = dMap?.get("ghOk") as? Boolean ?: false,
                                    li = dMap?.get("li")?.toString() ?: "",
                                    liOk = dMap?.get("liOk") as? Boolean ?: false,
                                    nk = dMap?.get("nk")?.toString() ?: "",
                                    nkOk = dMap?.get("nkOk") as? Boolean ?: false,
                                    cvOk = dMap?.get("cvOk") as? Boolean ?: false,
                                    cvLiOk = dMap?.get("cvLiOk") as? Boolean ?: false,
                                    cvNkOk = dMap?.get("cvNkOk") as? Boolean ?: false
                                )
                                passedSet = p; quizSet = q; draft = dr
                                streak = (snap.getLong("streak") ?: 1L).toInt()
                                unlockedAll = snap.getBoolean("unlockedAll") ?: false
                                unlockedIds = (snap.get("unlockedIds") as? List<*>)?.mapNotNull { it?.toString() }?.toSet() ?: emptySet()
                                val skippedLocal = prefs.getBoolean("onb_skipped_${user.uid}", false) || (dMap?.get("skipped") as? Boolean ?: false)
                                forceOnboarding = !(isAdmin || unlockedAll || skippedLocal || (p.contains("00") && dr.cvOk))
                            } else {
                                val skippedLocal = prefs.getBoolean("onb_skipped_${user.uid}", false)
                                forceOnboarding = !(isAdmin || skippedLocal)
                            }
                            val pendingItems = buildList {
                                if (!draft.ghOk) add("GitHub")
                                if (!draft.liOk) add("LinkedIn")
                                if (!draft.nkOk) add("Naukri")
                                if (!draft.cvOk) add("Resume")
                            }.joinToString(", ")
                            prefs.edit().putString("pending_setup_items", pendingItems).apply()
                            if (pendingItems.isNotEmpty()) {
                                WorkManager.getInstance(this@MainActivity).enqueueUniquePeriodicWork(
                                    "nextsem_setup_reminder",
                                    ExistingPeriodicWorkPolicy.KEEP,
                                    PeriodicWorkRequestBuilder<SetupReminderWorker>(12, TimeUnit.HOURS).build()
                                )
                            } else {
                                WorkManager.getInstance(this@MainActivity).cancelUniqueWork("nextsem_setup_reminder")
                            }
                            if (isAdmin) {
                                val sSnap = db.collection("students").get().await()
                                adminStudents = sSnap.documents.map { d ->
                                    val pList = (d.get("passedIds") as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList()
                                    AdminStudent(
                                        uid = d.id,
                                        name = d.getString("name") ?: "Student",
                                        email = d.getString("email") ?: "",
                                        photoURL = d.getString("photoURL") ?: "",
                                        xp = (d.getLong("xp") ?: 0L).toInt(),
                                        doneCount = pList.size,
                                        unlockedAll = d.getBoolean("unlockedAll") ?: false,
                                        unlockedIds = (d.get("unlockedIds") as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList(),
                                        setupDone = pList.contains("00")
                                    )
                                }.sortedByDescending { it.xp }
                            }
                            val lSnap = db.collection("learners").get().await()
                            learners = lSnap.documents.map { d ->
                                LearnerPublic(
                                    uid = d.getString("uid") ?: "",
                                    name = d.getString("name") ?: "Learner",
                                    photoURL = d.getString("photoURL") ?: "",
                                    xp = (d.getLong("xp") ?: 0L).toInt(),
                                    streak = (d.getLong("streak") ?: 1L).toInt(),
                                    doneCount = (d.getLong("doneCount") ?: 0L).toInt(),
                                    rank = d.getString("rank") ?: "Novice",
                                    day1Ready = d.getBoolean("day1Ready") ?: false
                                )
                            }.sortedByDescending { it.xp }
                        } catch (_: Exception) {}
                        loaded = true
                    }

                    if (!loaded) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    } else if (forceOnboarding) {
                        OnboardingScreen(
                            userEmail = user.displayName ?: user.email ?: "",
                            draft = draft,
                            statusMsg = onbMsg,
                            isError = onbErr,
                            themeIcon = themeIcon,
                            onCycleTheme = { cycleTheme() },
                            onConnectGitHub = {
                                onbErr = false; onbMsg = "Connecting GitHub..."
                                val ghProvider = OAuthProvider.newBuilder("github.com").build()
                                val pendingTask = user.startActivityForLinkWithProvider(this@MainActivity, ghProvider)
                                pendingTask.addOnSuccessListener { res ->
                                    val profile = res.additionalUserInfo?.profile
                                    val login = profile?.get("login")?.toString() ?: res.additionalUserInfo?.username ?: ""
                                    if (login.isNotEmpty()) {
                                        scope.launch {
                                            val err = checkGitHubPublicRepos(login)
                                            if (err != null) {
                                                draft = draft.copy(gh = login, ghOk = false)
                                                onbErr = true; onbMsg = "Connected @$login! $err"
                                            } else {
                                                draft = draft.copy(gh = login, ghOk = true)
                                                syncCloud(passedSet, quizSet, draft)
                                                onbErr = false; onbMsg = "✓ GitHub @$login connected & verified!"
                                            }
                                        }
                                    } else {
                                        onbErr = true; onbMsg = "GitHub connected — enter your username below to verify."
                                    }
                                }.addOnFailureListener { e ->
                                    onbErr = true; onbMsg = "GitHub OAuth: ${e.localizedMessage ?: "Enter username below."}"
                                }
                            },
                            onSaveGitHub = { gh ->
                                scope.launch {
                                    onbErr = false; onbMsg = "Checking GitHub public repos..."
                                    val err = checkGitHubPublicRepos(gh)
                                    if (err != null) {
                                        onbErr = true; onbMsg = err
                                    } else {
                                        draft = draft.copy(gh = gh, ghOk = true)
                                        syncCloud(passedSet, quizSet, draft)
                                        onbErr = false; onbMsg = "✓ GitHub saved!"
                                    }
                                }
                            },
                            onSaveLinkedIn = { li ->
                                if (li.contains("linkedin.com/in/", ignoreCase = true)) {
                                    draft = draft.copy(li = li, liOk = true)
                                    onbErr = false; onbMsg = "✓ LinkedIn saved!"
                                    scope.launch { syncCloud(passedSet, quizSet, draft) }
                                } else {
                                    onbErr = true; onbMsg = "Enter valid LinkedIn URL (linkedin.com/in/your-name)."
                                }
                            },
                            onSaveNaukri = { nk ->
                                if (nk.length >= 4) {
                                    draft = draft.copy(nk = nk, nkOk = true)
                                    onbErr = false; onbMsg = "✓ Naukri saved!"
                                    scope.launch { syncCloud(passedSet, quizSet, draft) }
                                } else {
                                    onbErr = true; onbMsg = "Enter your Naukri profile URL or registered email."
                                }
                            },
                            onSaveResume = { liChk, nkChk ->
                                if (liChk && nkChk) {
                                    draft = draft.copy(cvOk = true, cvLiOk = true, cvNkOk = true)
                                    onbErr = false; onbMsg = "✓ Resume upload verified!"
                                    scope.launch { syncCloud(passedSet, quizSet, draft) }
                                } else {
                                    onbErr = true; onbMsg = "Upload Resume PDF to both LinkedIn & Naukri and check both boxes."
                                }
                            },
                            onFinishAll = {
                                if (draft.ghOk && draft.liOk && draft.nkOk && draft.cvOk) {
                                    val p = passedSet + "00"; val q = quizSet + "00"
                                    passedSet = p; quizSet = q
                                    scope.launch { syncCloud(p, q, draft) }
                                    prefs.edit().putString("pending_setup_items", "").apply()
                                    WorkManager.getInstance(this@MainActivity).cancelUniqueWork("nextsem_setup_reminder")
                                    forceOnboarding = false
                                    activeId = "01"
                                } else {
                                    onbErr = true; onbMsg = "Please save all 4 steps, or tap 'Skip for Now' below to start learning!"
                                }
                            },
                            onSkipForNow = {
                                prefs.edit().putBoolean("onb_skipped_${user.uid}", true).apply()
                                val pendingItems = buildList {
                                    if (!draft.ghOk) add("GitHub")
                                    if (!draft.liOk) add("LinkedIn")
                                    if (!draft.nkOk) add("Naukri")
                                    if (!draft.cvOk) add("Resume")
                                }.joinToString(", ")
                                prefs.edit().putString("pending_setup_items", pendingItems).apply()
                                if (pendingItems.isNotEmpty()) {
                                    WorkManager.getInstance(this@MainActivity).enqueueUniquePeriodicWork(
                                        "nextsem_setup_reminder",
                                        ExistingPeriodicWorkPolicy.KEEP,
                                        PeriodicWorkRequestBuilder<SetupReminderWorker>(12, TimeUnit.HOURS).build()
                                    )
                                }
                                scope.launch {
                                    try {
                                        db.collection("students").document(user.uid)
                                            .set(mapOf("onboardingDraft" to mapOf("skipped" to true)), SetOptions.merge()).await()
                                    } catch (_: Exception) {}
                                }
                                forceOnboarding = false
                            },
                            onSignOut = {
                                auth.signOut()
                                googleSignInClient.signOut()
                                currentUserState = null
                            }
                        )
                    } else {
                        val xp = passedSet.size * 100 + quizSet.size * 50
                        val activeLesson = allLessons.find { it.id == activeId } ?: allLessons.first()
                        Scaffold(
                            topBar = {
                                @OptIn(ExperimentalMaterial3Api::class)
                                TopAppBar(
                                    title = {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Image(painterResource(R.drawable.app_logo), "Logo", Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)))
                                            Text("Become AI Engineer", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                                        }
                                    },
                                    actions = {
                                        Text("$xp XP", fontWeight = FontWeight.Bold, color = IndigoAccent, fontSize = 13.sp)
                                        IconButton(onClick = { cycleTheme() }) { Text(themeIcon, fontSize = 16.sp) }
                                    }
                                )
                            },
                            bottomBar = {
                                NavigationBar {
                                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Map, "Path") }, label = { Text("Path") })
                                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.Code, "Practice") }, label = { Text("Practice") })
                                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.List, "Roadmap") }, label = { Text("Roadmap") })
                                    NavigationBarItem(selected = tab == 3, onClick = { tab = 3 }, icon = { Icon(Icons.Default.Person, "Dashboard") }, label = { Text("Dashboard") })
                                    if (isAdmin) {
                                        NavigationBarItem(selected = tab == 4, onClick = { tab = 4 }, icon = { Icon(Icons.Default.AdminPanelSettings, "Admin") }, label = { Text("Admin") })
                                    }
                                }
                            }
                        ) { pad ->
                            Box(modifier = Modifier.fillMaxSize().padding(pad)) {
                                when (tab) {
                                    0 -> PathTab(
                                        chapters = chapters, chapIdx = chapIdx, activeId = activeId,
                                        passedSet = passedSet, quizSet = quizSet, streak = streak, learners = learners,
                                        unlockAll = isAdmin || unlockedAll,
                                        unlockedIds = unlockedIds,
                                        onShiftChapter = { delta -> chapIdx = (chapIdx + delta + chapters.size) % chapters.size },
                                        onSelectLesson = { id -> activeId = id; tab = 1 },
                                        onContinueNext = {
                                            val nxt = allLessons.find { !(passedSet.contains(it.id) && quizSet.contains(it.id)) } ?: allLessons.first()
                                            activeId = nxt.id; tab = 1
                                        }
                                    )
                                    1 -> PracticeTab(
                                        lesson = activeLesson,
                                        isCodePassed = passedSet.contains(activeLesson.id),
                                        isQuizPassed = quizSet.contains(activeLesson.id),
                                        onCodePass = { id ->
                                            val p = passedSet + id; passedSet = p
                                            scope.launch { syncCloud(p, quizSet, draft) }
                                        },
                                        onQuizPass = { id ->
                                            val q = quizSet + id; quizSet = q
                                            scope.launch { syncCloud(passedSet, q, draft) }
                                        },
                                        onNextQuest = {
                                            val idx = allLessons.indexOfFirst { it.id == activeId }
                                            if (idx >= 0 && idx + 1 < allLessons.size) {
                                                val nxt = allLessons[idx + 1]
                                                activeId = nxt.id
                                            }
                                        }
                                    )
                                    2 -> RoadmapTab(chapters = chapters, passedSet = passedSet, quizSet = quizSet)
                                    3 -> DashboardTab(
                                        name = user.displayName ?: "Student",
                                        email = user.email ?: "",
                                        photoUrl = user.photoUrl?.toString() ?: "",
                                        xp = xp,
                                        doneCount = allLessons.count { passedSet.contains(it.id) && quizSet.contains(it.id) },
                                        totalCount = allLessons.size,
                                        draft = draft,
                                        onOpenOnboarding = { forceOnboarding = true },
                                        onSignOut = {
                                            auth.signOut()
                                            googleSignInClient.signOut()
                                            currentUserState = null
                                        }
                                    )
                                    4 -> if (isAdmin) AdminTab(
                                        students = adminStudents,
                                        totalLessons = allLessons.size,
                                        onRefresh = {
                                            scope.launch {
                                                try {
                                                    val sSnap = db.collection("students").get().await()
                                                    adminStudents = sSnap.documents.map { d ->
                                                        val pList = (d.get("passedIds") as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList()
                                                        AdminStudent(
                                                            uid = d.id,
                                                            name = d.getString("name") ?: "Student",
                                                            email = d.getString("email") ?: "",
                                                            photoURL = d.getString("photoURL") ?: "",
                                                            xp = (d.getLong("xp") ?: 0L).toInt(),
                                                            doneCount = pList.size,
                                                            unlockedAll = d.getBoolean("unlockedAll") ?: false,
                                                            unlockedIds = (d.get("unlockedIds") as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList(),
                                                            setupDone = pList.contains("00")
                                                        )
                                                    }.sortedByDescending { it.xp }
                                                } catch (_: Exception) {}
                                            }
                                        },
                                        onToggleUnlockAll = { target ->
                                            scope.launch {
                                                try {
                                                    db.collection("students").document(target.uid).update("unlockedAll", !target.unlockedAll).await()
                                                    adminStudents = adminStudents.map { if (it.uid == target.uid) it.copy(unlockedAll = !target.unlockedAll) else it }
                                                } catch (_: Exception) {}
                                            }
                                        },
                                        onSetUnlockedIds = { target, ids ->
                                            scope.launch {
                                                try {
                                                    db.collection("students").document(target.uid).update("unlockedIds", ids).await()
                                                    adminStudents = adminStudents.map { if (it.uid == target.uid) it.copy(unlockedIds = ids) else it }
                                                } catch (_: Exception) {}
                                            }
                                        },
                                        onDeleteUser = { target ->
                                            scope.launch {
                                                try {
                                                    db.collection("students").document(target.uid).delete().await()
                                                    runCatching { db.collection("learners").document(target.uid).delete().await() }
                                                    adminStudents = adminStudents.filterNot { it.uid == target.uid }
                                                } catch (_: Exception) {}
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
                }
            }
        }
    }

    private suspend fun checkGitHubPublicRepos(username: String): String? = withContext(Dispatchers.IO) {
        if (username.length < 2) return@withContext "Enter a valid GitHub username."
        try {
            val conn = URL("https://api.github.com/users/$username/repos?type=public&per_page=5").openConnection() as HttpURLConnection
            conn.setRequestProperty("User-Agent", "NextSem-Android")
            conn.connectTimeout = 8000
            conn.readTimeout = 8000
            if (conn.responseCode == 404) return@withContext "GitHub user '$username' not found!"
            if (conn.responseCode == 200) {
                val body = conn.inputStream.bufferedReader().readText()
                if (JSONArray(body).length() == 0) return@withContext "User '$username' has 0 public repos. Create 1 public repo first!"
            }
            null
        } catch (_: Exception) { null }
    }
}
