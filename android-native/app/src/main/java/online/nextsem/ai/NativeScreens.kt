package online.nextsem.ai

import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

val IndigoAccent = Color(0xFF6366F1)
val EmeraldOk = Color(0xFF10B981)

private fun openAppOrUrl(ctx: Context, appPkg: String, url: String) {
    val pkgIntent = ctx.packageManager.getLaunchIntentForPackage(appPkg)
    if (pkgIntent != null) {
        try {
            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply { setPackage(appPkg) })
            return
        } catch (_: Exception) {}
        try {
            ctx.startActivity(pkgIntent)
            return
        } catch (_: Exception) {}
    }
    ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
}

@Composable
fun LandingHeroScreen(
    jobs: List<JobItem> = emptyList(),
    videos: List<VideoItem> = emptyList(),
    onSignIn: () -> Unit,
    onCycleTheme: () -> Unit,
    themeIcon: String,
    authError: String = "",
    isSigningIn: Boolean = false
) {
    val ctx = LocalContext.current
    val scroll = rememberScrollState()
    var jobList by remember(jobs) { mutableStateOf(jobs.shuffled()) }
    var videoList by remember(videos) { mutableStateOf(videos.shuffled()) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "AI by NS",
                    modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                )
                Column {
                    Text("Become AI Engineer", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp)
                    Text("learn with NextSem", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onCycleTheme, contentPadding = PaddingValues(horizontal = 10.dp)) {
                    Text(themeIcon, fontSize = 15.sp)
                }
                Button(onClick = onSignIn, enabled = !isSigningIn, colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)) {
                    Text(if (isSigningIn) "..." else "Sign In", fontWeight = FontWeight.Bold)
                }
            }
        }

        if (authError.isNotEmpty()) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2)), shape = RoundedCornerShape(12.dp)) {
                Text(authError, color = Color(0xFFB91C1C), fontWeight = FontWeight.SemiBold, fontSize = 13.sp, modifier = Modifier.padding(12.dp))
            }
        }

        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("BCA SEM 1–6 • PRACTICAL AI TRACK", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                Text("Become an AI Engineer", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 30.sp)
                Text("Build real AI apps, RAG & Agents — not just theory.", fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Image(
                    painter = painterResource(id = R.drawable.hero_ai_engineer),
                    contentDescription = "AI Engineer Workspace",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(12.dp))
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip("₹6–50 LPA", "India Salary", Modifier.weight(1f))
                    StatChip("2 Hrs/Day", "Daily Class", Modifier.weight(1f))
                    StatChip("45 Quests", "Zero to Job", Modifier.weight(1f))
                }
                Button(
                    onClick = onSignIn,
                    enabled = !isSigningIn,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                ) {
                    Text(if (isSigningIn) "Signing In..." else "Start Your Career (Google Sign-In) →", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        }

        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("WHAT YOU BUILD", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip("1. Python & APIs", "FastAPI & SQL", Modifier.weight(1f))
                    StatChip("2. Smart RAG", "Company PDFs + AI", Modifier.weight(1f))
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip("3. AI Agents", "Auto Workflows", Modifier.weight(1f))
                    StatChip("4. Production", "Evals & Security", Modifier.weight(1f))
                }
            }
        }

        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("INDIA FRESHER SALARIES (NOIDA • GURUGRAM • BLR)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                SalaryRow("IT & Service (Noida, Gurugram, Pune)", "Junior AI Engineer", "₹6–12 LPA")
                HorizontalDivider()
                SalaryRow("Tech Startups (Gurugram, Noida, BLR)", "RAG & Agent Engineer", "₹12–20 LPA")
                HorizontalDivider()
                SalaryRow("Top AI Teams (Bengaluru, Remote)", "Production AI Engineer", "₹25–50 LPA")
            }
        }

        if (jobList.isNotEmpty()) {
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("LIVE AI JOBS (${jobList.size}+)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                        OutlinedButton(onClick = { jobList = jobs.shuffled() }, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)) {
                            Text("↻ Refresh", fontSize = 11.sp)
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(jobList.take(40)) { j ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
                                modifier = Modifier
                                    .width(235.dp)
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                                    .clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(j.url))) }
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(j.source, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                                    Text(j.title, fontWeight = FontWeight.Bold, fontSize = 13.5.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Text(j.company, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(j.loc, fontSize = 11.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text("Apply on Site →", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = EmeraldOk)
                                }
                            }
                        }
                    }
                }
            }
        }

        if (videoList.isNotEmpty()) {
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("AI ENGINEER SCOPE 2027 & AHEAD (${videoList.size} VIDEOS)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                        OutlinedButton(onClick = { videoList = videos.shuffled() }, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)) {
                            Text("↻ Shuffle", fontSize = 11.sp)
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(videoList.take(40)) { v ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
                                modifier = Modifier
                                    .width(235.dp)
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                                    .clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=${v.id}"))) }
                            ) {
                                Column {
                                    AsyncImage(
                                        model = "https://i.ytimg.com/vi/${v.id}/hqdefault.jpg",
                                        contentDescription = v.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxWidth().height(125.dp)
                                    )
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(v.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                        Text("${v.ch} • Watch on YouTube →", fontSize = 11.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("SEM 1 TO SEM 6 TRACK", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                Text("• Sem 1 ✓: Basic Computer Knowledge", fontWeight = FontWeight.Bold, color = EmeraldOk)
                Text("• Sem 2–3: Python, Git, FastAPI & SQL")
                Text("• Sem 4–5: Smart RAG, AI Agents & MCP")
                Text("• Sem 6: Live Capstone & Placements")
                Button(
                    onClick = onSignIn,
                    enabled = !isSigningIn,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldOk)
                ) {
                    Text(if (isSigningIn) "Signing In..." else "Start Your Career Now →", fontWeight = FontWeight.Bold)
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("About" to "about", "Contact" to "contact", "Privacy" to "privacy", "Terms" to "terms").forEach { (label, slug) ->
                Text(
                    text = label,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.clickable {
                        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://ai.nextsem.online/$slug/")))
                    }
                )
            }
        }
    }
}

@Composable
private fun StatChip(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(10.dp)
    ) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun SalaryRow(hub: String, role: String, pay: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(role, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(hub, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(pay, fontWeight = FontWeight.ExtraBold, color = EmeraldOk, fontSize = 14.sp)
    }
}

@Composable
fun OnboardingScreen(
    userEmail: String,
    draft: OnboardingDraft,
    statusMsg: String,
    isError: Boolean,
    themeIcon: String = "☀️",
    onCycleTheme: () -> Unit = {},
    onConnectGitHub: () -> Unit = {},
    onSaveGitHub: (String) -> Unit,
    onSaveLinkedIn: (String) -> Unit,
    onSaveNaukri: (String) -> Unit,
    onSaveResume: (Boolean, Boolean) -> Unit,
    onFinishAll: () -> Unit,
    onSkipForNow: () -> Unit = {},
    onSignOut: () -> Unit
) {
    val ctx = LocalContext.current
    var ghInput by remember(draft.gh) { mutableStateOf(draft.gh) }
    var liInput by remember(draft.li) { mutableStateOf(draft.li) }
    var nkInput by remember(draft.nk) { mutableStateOf(draft.nk) }
    var chkLi by remember(draft.cvLiOk) { mutableStateOf(draft.cvLiOk) }
    var chkNk by remember(draft.cvNkOk) { mutableStateOf(draft.cvNkOk) }

    val doneCount = listOf(draft.ghOk, draft.liOk, draft.nkOk, draft.cvOk).count { it }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                try {
                    val cb = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                    val clip = cb?.primaryClip?.getItemAt(0)?.coerceToText(ctx)?.toString()?.trim() ?: ""
                    if (clip.contains("github.com/", ignoreCase = true) && !draft.ghOk) {
                        val u = clip.substringAfter("github.com/").substringBefore("/").substringBefore("?").trim()
                        if (u.length >= 2) { ghInput = u; onSaveGitHub(u) }
                    } else if (clip.contains("linkedin.com/in/", ignoreCase = true) && !draft.liOk) {
                        liInput = clip; onSaveLinkedIn(clip)
                    } else if (clip.contains("naukri.com/", ignoreCase = true) && !draft.nkOk) {
                        nkInput = clip; onSaveNaukri(clip)
                    }
                } catch (_: Exception) {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "AI by NS",
                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(9.dp))
                )
                Column {
                    Text("Become AI Engineer", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp)
                    Text("One-Time Day 1 Career Setup", fontSize = 11.5.sp, color = IndigoAccent, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = onCycleTheme, contentPadding = PaddingValues(horizontal = 8.dp)) {
                    Text(themeIcon, fontSize = 14.sp)
                }
                OutlinedButton(onClick = onSignOut, contentPadding = PaddingValues(horizontal = 10.dp)) {
                    Text("Sign Out", fontSize = 12.sp)
                }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = IndigoAccent.copy(alpha = 0.12f)), shape = RoundedCornerShape(12.dp)) {
            Text(
                text = "Progress: $doneCount/4 steps saved — Save each step as you go and come back anytime. Lesson 01 unlocks after all 4 steps.",
                modifier = Modifier.padding(12.dp),
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp
            )
        }

        // Step 1: GitHub
        StepCard("1. GitHub Account + Public Repo", draft.ghOk) {
            Button(
                onClick = onConnectGitHub,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24292F))
            ) { Text("Connect Your GitHub Account →", color = Color.White, fontWeight = FontWeight.Bold) }
            OutlinedButton(
                onClick = { openAppOrUrl(ctx, "com.github.android", "https://github.com") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Open GitHub App →") }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Create Account →", color = IndigoAccent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/signup"))) }
                )
                Text(
                    "Create 1 Public Repo →", color = IndigoAccent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/new"))) }
                )
            }
            OutlinedTextField(
                value = ghInput, onValueChange = { ghInput = it },
                label = { Text("Your GitHub Username (e.g. manoj-bca)") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onSaveGitHub(ghInput.trim()) }, colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)) {
                Text("Verify & Save GitHub Step")
            }
        }

        // Step 2: LinkedIn
        StepCard("2. LinkedIn Profile", draft.liOk) {
            Button(
                onClick = { openAppOrUrl(ctx, "com.linkedin.android", "https://www.linkedin.com/in/me") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0A66C2))
            ) { Text("Open LinkedIn App & Connect →", color = Color.White, fontWeight = FontWeight.Bold) }
            Text(
                "Don't have one yet? Create LinkedIn Profile →", color = IndigoAccent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/signup"))) }
            )
            OutlinedTextField(
                value = liInput, onValueChange = { liInput = it },
                label = { Text("https://www.linkedin.com/in/your-name") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onSaveLinkedIn(liInput.trim()) }, colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)) {
                Text("Save LinkedIn Step")
            }
        }

        // Step 3: Naukri
        StepCard("3. Naukri.com Profile", draft.nkOk) {
            Button(
                onClick = { openAppOrUrl(ctx, "naukriApp.appModules.login", "https://www.naukri.com/mnjuser/profile") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF275DF5))
            ) { Text("Open Naukri App & Connect →", color = Color.White, fontWeight = FontWeight.Bold) }
            Text(
                "New to Naukri? Create Account →", color = IndigoAccent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.naukri.com/registration/createAccount"))) }
            )
            OutlinedTextField(
                value = nkInput, onValueChange = { nkInput = it },
                label = { Text("Naukri URL or Registered Email") }, singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onSaveNaukri(nkInput.trim()) }, colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)) {
                Text("Save Naukri Step")
            }
        }

        // Step 4: Resume
        StepCard("4. AI Engineer Resume: Build, Upload & Verify", draft.cvOk) {
            Button(
                onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://ai.nextsem.online/resume/"))) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldOk)
            ) { Text("Start / Build A4 Resume PDF →", fontWeight = FontWeight.Bold) }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com/in/me"))) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0A66C2))
                ) { Text("Upload on LinkedIn →", fontSize = 11.5.sp, color = Color.White) }
                Button(
                    onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.naukri.com/mnjuser/profile"))) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF275DF5))
                ) { Text("Upload on Naukri →", fontSize = 11.5.sp, color = Color.White) }
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { chkLi = !chkLi }) {
                Checkbox(checked = chkLi, onCheckedChange = { chkLi = it })
                Text("Uploaded Resume PDF to LinkedIn", fontSize = 13.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { chkNk = !chkNk }) {
                Checkbox(checked = chkNk, onCheckedChange = { chkNk = it })
                Text("Uploaded Resume PDF to Naukri.com", fontSize = 13.sp)
            }
            Button(onClick = { onSaveResume(chkLi, chkNk) }, colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)) {
                Text("Verify Uploads & Save Step")
            }
        }

        if (statusMsg.isNotEmpty()) {
            Card(colors = CardDefaults.cardColors(containerColor = if (isError) Color(0xFFFEE2E2) else Color(0xFFD1FAE5))) {
                Text(
                    statusMsg,
                    modifier = Modifier.padding(12.dp),
                    color = if (isError) Color(0xFFB91C1C) else Color(0xFF047857),
                    fontWeight = FontWeight.SemiBold, fontSize = 13.sp
                )
            }
        }

        Button(
            onClick = onFinishAll,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = EmeraldOk)
        ) {
            Text("Start Lesson 01 →", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
        OutlinedButton(
            onClick = onSkipForNow,
            modifier = Modifier.fillMaxWidth().height(46.dp)
        ) {
            Text("Skip for Now (Connect Later & Start Learning) →", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
        }
    }
}

@Composable
private fun StepCard(title: String, done: Boolean, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().border(1.dp, if (done) EmeraldOk else MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.weight(1f))
                Text(if (done) "✓ Saved" else "Pending", color = if (done) EmeraldOk else MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            content()
        }
    }
}

@Composable
fun PathTab(
    chapters: List<ChapterItem>,
    chapIdx: Int,
    activeId: String,
    passedSet: Set<String>,
    quizSet: Set<String>,
    streak: Int,
    learners: List<LearnerPublic>,
    unlockAll: Boolean = false,
    unlockedIds: Set<String> = emptySet(),
    onShiftChapter: (Int) -> Unit,
    onSelectLesson: (String) -> Unit,
    onContinueNext: () -> Unit
) {
    val allLessons = chapters.flatMap { it.lessons }
    val doneTotal = allLessons.count { passedSet.contains(it.id) && quizSet.contains(it.id) }
    val xp = passedSet.size * 100 + quizSet.size * 50
    val pct = if (allLessons.isNotEmpty()) (doneTotal * 100) / allLessons.size else 0
    val rank = when {
        xp >= 2800 -> "AI Engineer 2027"
        xp >= 2000 -> "Agent Architect"
        xp >= 1200 -> "RAG Builder"
        xp >= 400 -> "Python Explorer"
        else -> "Novice"
    }
    var selectedLearner by remember { mutableStateOf<LearnerPublic?>(null) }
    val curChap = chapters.getOrNull(chapIdx)

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 14.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.hero_ai_engineer),
                            contentDescription = "AI Engineer",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(60.dp, 46.dp).clip(RoundedCornerShape(10.dp))
                        )
                        Column {
                            Text("AI Engineer Practical Track", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                            Text("₹6–50 LPA • 2 Hrs/Day • ${allLessons.size} Quests", fontSize = 11.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("YOUR PROGRESS • ${rank.uppercase()}", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                        Text("🔥 $streak Day Streak", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = EmeraldOk)
                    }
                    Text("$doneTotal/${allLessons.size} Quests Completed ($pct%)", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    LinearProgressIndicator(progress = { pct / 100f }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape), color = EmeraldOk)
                    Button(
                        onClick = onContinueNext,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                    ) { Text("Continue Next Quest →", fontWeight = FontWeight.Bold) }
                }
            }
        }

        if (learners.isNotEmpty()) {
            item {
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("ACTIVE LEARNERS (TAP PHOTO)", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            itemsIndexed(learners) { _, l ->
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .border(2.dp, if (selectedLearner?.uid == l.uid) IndigoAccent else MaterialTheme.colorScheme.outlineVariant, CircleShape)
                                        .clickable { selectedLearner = l },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (l.photoURL.isNotEmpty()) {
                                        AsyncImage(model = l.photoURL, contentDescription = l.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                                    } else {
                                        Box(modifier = Modifier.fillMaxSize().background(IndigoAccent), contentAlignment = Alignment.Center) {
                                            Text(l.name.take(1).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                        selectedLearner?.let { s ->
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)) {
                                Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                                    Text("${s.name} • ${s.rank}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("XP: ${s.xp} • Quests: ${s.doneCount}/${allLessons.size} • 🔥 ${s.streak}D", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        if (curChap != null) {
            item {
                Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("CHAPTER ${chapIdx + 1}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                            Text(curChap.title, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                            Text(curChap.subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Row {
                            IconButton(onClick = { onShiftChapter(-1) }) { Icon(Icons.Default.ChevronLeft, "Prev") }
                            IconButton(onClick = { onShiftChapter(1) }) { Icon(Icons.Default.ChevronRight, "Next") }
                        }
                    }
                }
            }

            items(curChap.lessons) { lesson ->
                val isDone = passedSet.contains(lesson.id) && quizSet.contains(lesson.id)
                val idx = allLessons.indexOfFirst { it.id == lesson.id }
                val unlocked = unlockAll || unlockedIds.contains(lesson.id) || idx <= 0 || (passedSet.contains(allLessons[idx - 1].id) && quizSet.contains(allLessons[idx - 1].id))
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (lesson.id == activeId) IndigoAccent.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, if (isDone) EmeraldOk else MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                        .clickable(enabled = unlocked) { onSelectLesson(lesson.id) }
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(
                            modifier = Modifier.size(36.dp).clip(RoundedCornerShape(8.dp)).background(if (isDone) EmeraldOk else if (unlocked) IndigoAccent else Color.Gray),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(if (isDone) "✓" else if (unlocked) lesson.id else "🔒", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(lesson.title, fontWeight = FontWeight.Bold, fontSize = 14.5.sp)
                            Text(lesson.phase, fontSize = 11.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (lesson.explain.isNotEmpty()) {
                                Text("🎯 ${lesson.explain}", fontSize = 11.5.sp, color = IndigoAccent, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PracticeTab(
    lesson: LessonItem,
    isCodePassed: Boolean,
    isQuizPassed: Boolean,
    onCodePass: (String) -> Unit,
    onQuizPass: (String) -> Unit,
    onNextQuest: () -> Unit
) {
    val ctx = LocalContext.current
    var userInput by remember(lesson.id) { mutableStateOf(lesson.defaultInput) }
    var codeText by remember(lesson.id) { mutableStateOf(lesson.starterCode.replace("{INPUT}", lesson.defaultInput)) }
    var outputMsg by remember(lesson.id) { mutableStateOf("") }
    var quizMsg by remember(lesson.id) { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(lesson.phase, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                Text(lesson.title, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                val imgRes = when (lesson.id) {
                    "01" -> R.drawable.lesson_01_variables
                    "02" -> R.drawable.lesson_02_math
                    "03" -> R.drawable.lesson_03_strings
                    "04" -> R.drawable.lesson_04_ifelse
                    else -> null
                }
                if (imgRes != null) {
                    Image(
                        painter = painterResource(id = imgRes),
                        contentDescription = lesson.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(175.dp).clip(RoundedCornerShape(12.dp))
                    )
                }
                Text("🎯 WHAT YOU WILL LEARN", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = EmeraldOk)
                Text(lesson.explain, fontSize = 14.5.sp, lineHeight = 22.sp)
                if (lesson.video.isNotEmpty()) {
                    TextButton(onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(lesson.video))) }) {
                        Text("Open Reference Guide →", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("INTERACTIVE PYTHON LAB", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                OutlinedTextField(
                    value = userInput,
                    onValueChange = {
                        userInput = it
                        codeText = lesson.starterCode.replace("{INPUT}", it)
                    },
                    label = { Text("Step 1 • ${lesson.inputLabel}") }, singleLine = true, modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = codeText, onValueChange = { codeText = it },
                    label = { Text("Python Logic (Live)") },
                    textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace, fontSize = 12.5.sp),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 110.dp)
                )
                Card(colors = CardDefaults.cardColors(containerColor = IndigoAccent.copy(alpha = 0.08f)), shape = RoundedCornerShape(10.dp)) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("📖 Line-by-Line Code Meaning", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = IndigoAccent)
                        codeText.lines().map { it.trim() }.filter { it.isNotEmpty() }.forEachIndexed { idx, ln ->
                            val desc = when {
                                ln.startsWith("print(") -> "Displays the result on screen."
                                ln.startsWith("if ") -> "Checks a condition (runs if True)."
                                ln.startsWith("else:") -> "Runs if the 'if' condition was False."
                                ln.startsWith("for ") -> "Repeats code in a loop."
                                ln.startsWith("def ") -> "Defines a reusable function."
                                ln.contains("=") -> "Stores '${ln.substringBefore("=").trim()}' in a variable."
                                else -> "Runs this AI/Python step."
                            }
                            Text("Line ${idx + 1}: $desc", fontSize = 11.5.sp)
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            if (userInput.trim().length >= 2) {
                                val out = lesson.expectedOut.replace("{INPUT}", userInput.trim())
                                outputMsg = "Output: $out\n✓ Quest ${lesson.id} Lab Passed! +100 XP"
                                onCodePass(lesson.id)
                            } else {
                                outputMsg = "Please enter a valid value first."
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldOk)
                    ) { Text(if (isCodePassed) "✓ Passed (+100 XP)" else "▶ Run Code & Check") }
                    OutlinedButton(onClick = { onNextQuest() }) { Text("Next →") }
                }
                if (outputMsg.isNotEmpty()) {
                    Text(outputMsg, fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = EmeraldOk)
                }
            }
        }

        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("QUICK CONCEPT CHECK (+50 XP)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                Text(lesson.quiz.prompt, fontWeight = FontWeight.Bold, fontSize = 14.5.sp)
                lesson.quiz.options.forEachIndexed { idx, opt ->
                    OutlinedButton(
                        onClick = {
                            if (idx == lesson.quiz.answerIndex) {
                                quizMsg = "✓ Correct! +50 XP Earned"
                                onQuizPass(lesson.id)
                            } else {
                                quizMsg = "Try again — check the lesson explanation above."
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(opt, modifier = Modifier.fillMaxWidth()) }
                }
                if (quizMsg.isNotEmpty()) {
                    Text(quizMsg, fontWeight = FontWeight.Bold, color = if (quizMsg.startsWith("✓")) EmeraldOk else Color(0xFFDC2626))
                }
                if (isQuizPassed) Text("✓ Quiz Completed", color = EmeraldOk, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun RoadmapTab(chapters: List<ChapterItem>, passedSet: Set<String>, quizSet: Set<String>) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("Complete AI Engineer 2027 Track", fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
        }
        chapters.forEach { ch ->
            item { Text(ch.title, fontWeight = FontWeight.Bold, color = IndigoAccent, fontSize = 14.sp) }
            items(ch.lessons) { l ->
                val done = passedSet.contains(l.id) && quizSet.contains(l.id)
                Card(colors = CardDefaults.cardColors(containerColor = if (done) EmeraldOk.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface)) {
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(l.title, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                        Text(if (done) "DONE ✓" else "UPCOMING", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = if (done) EmeraldOk else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardTab(
    name: String,
    email: String,
    photoUrl: String,
    xp: Int,
    doneCount: Int,
    totalCount: Int,
    draft: OnboardingDraft,
    onOpenOnboarding: () -> Unit,
    onSignOut: () -> Unit
) {
    val ctx = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AsyncImage(
                        model = photoUrl.ifEmpty { R.drawable.app_logo },
                        contentDescription = "Profile",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(54.dp).clip(CircleShape)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp)
                        Text(email, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("XP: $xp • Quests: $doneCount/$totalCount", fontWeight = FontWeight.Bold, color = IndigoAccent, fontSize = 13.sp)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://ai.nextsem.online/resume/"))) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldOk)
                    ) { Text("Resume Studio") }
                    OutlinedButton(onClick = onSignOut) { Text("Sign Out") }
                }
            }
        }

        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("CAREER CONNECTIONS", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = IndigoAccent)
                    Text("Edit →", color = IndigoAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.clickable { onOpenOnboarding() })
                }
                ConnRow("GitHub", if (draft.ghOk) "@${draft.gh}" else "Pending", draft.ghOk)
                ConnRow("LinkedIn", if (draft.liOk) "Connected" else "Pending", draft.liOk)
                ConnRow("Naukri.com", if (draft.nkOk) "Saved" else "Pending", draft.nkOk)
                ConnRow("AI Resume", if (draft.cvOk) "Ready & Uploaded" else "Pending", draft.cvOk)
            }
        }
    }
}

@Composable
private fun ConnRow(label: String, status: String, ok: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontWeight = FontWeight.Bold)
        Text(if (ok) "✓ $status" else status, color = if (ok) EmeraldOk else MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}

@Composable
fun AdminTab(
    students: List<AdminStudent>,
    totalLessons: Int,
    onRefresh: () -> Unit,
    onToggleUnlockAll: (AdminStudent) -> Unit,
    onSetUnlockedIds: (AdminStudent, List<String>) -> Unit = { _, _ -> },
    onDeleteUser: (AdminStudent) -> Unit
) {
    var confirmDelete by remember { mutableStateOf<AdminStudent?>(null) }
    var specificTarget by remember { mutableStateOf<AdminStudent?>(null) }
    var specificInput by remember { mutableStateOf("") }

    specificTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { specificTarget = null },
            title = { Text("Unlock Specific Lessons") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Enter lesson IDs for ${target.name} (comma-separated, e.g. 05, 12, 20):", fontSize = 13.sp)
                    OutlinedTextField(value = specificInput, onValueChange = { specificInput = it }, singleLine = true, label = { Text("05, 12, 20") })
                }
            },
            confirmButton = {
                Button(onClick = {
                    val ids = specificInput.split(",").map { it.trim() }.filter { it.isNotEmpty() }.map { it.padStart(2, '0') }
                    onSetUnlockedIds(target, ids)
                    specificTarget = null
                }) { Text("Save") }
            },
            dismissButton = { OutlinedButton(onClick = { specificTarget = null }) { Text("Cancel") } }
        )
    }
    confirmDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { confirmDelete = null },
            title = { Text("Delete User?") },
            text = { Text("Delete ${target.name} (${target.email}) from Firestore?") },
            confirmButton = {
                Button(
                    onClick = { onDeleteUser(target); confirmDelete = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                ) { Text("Delete", color = Color.White) }
            },
            dismissButton = { OutlinedButton(onClick = { confirmDelete = null }) { Text("Cancel") } }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Admin Panel", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    Text("${students.size} Logged-in Users", fontSize = 12.sp, color = IndigoAccent)
                }
                OutlinedButton(onClick = onRefresh) { Text("↻ Refresh") }
            }
        }
        items(students) { s ->
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AsyncImage(
                            model = s.photoURL.ifEmpty { R.drawable.app_logo },
                            contentDescription = s.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(42.dp).clip(CircleShape)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(s.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(s.email, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                "XP: ${s.xp} • ${s.doneCount}/$totalLessons Quests • ${if (s.unlockedAll) "🔓 All Unlocked" else if (s.unlockedIds.isNotEmpty()) "🎯 ${s.unlockedIds.joinToString(",")}" else "Normal"}",
                                fontSize = 11.5.sp,
                                color = if (s.unlockedAll || s.unlockedIds.isNotEmpty()) EmeraldOk else IndigoAccent,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = { onToggleUnlockAll(s) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = if (s.unlockedAll) Color(0xFF475569) else IndigoAccent)
                        ) { Text(if (s.unlockedAll) "🔒 Lock" else "🔓 All", fontSize = 11.5.sp) }
                        OutlinedButton(
                            onClick = { specificTarget = s; specificInput = s.unlockedIds.joinToString(", ") }
                        ) { Text("🎯 Specific", fontSize = 11.5.sp) }
                        Button(
                            onClick = { confirmDelete = s },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                        ) { Text("🗑️", fontSize = 11.5.sp, color = Color.White) }
                    }
                }
            }
        }
    }
}
