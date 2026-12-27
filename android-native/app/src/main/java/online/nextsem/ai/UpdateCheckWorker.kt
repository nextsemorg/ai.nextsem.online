package online.nextsem.ai

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.pm.PackageInfoCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class UpdateCheckWorker(
    private val appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val conn = URL("https://ai.nextsem.online/version.json?t=${System.currentTimeMillis()}").openConnection() as HttpURLConnection
            conn.connectTimeout = 8000
            conn.readTimeout = 8000
            if (conn.responseCode != 200) return@withContext Result.retry()

            val body = conn.inputStream.bufferedReader().use { it.readText() }
            val json = JSONObject(body)
            val remoteVc = json.optLong("versionCode", 0L)
            val remoteVn = json.optString("versionName", json.optString("version", ""))
            val pkgInfo = appContext.packageManager.getPackageInfo(appContext.packageName, 0)
            val localVc = PackageInfoCompat.getLongVersionCode(pkgInfo)

            if (remoteVc > localVc) {
                val prefs = appContext.getSharedPreferences("nextsem_native", Context.MODE_PRIVATE)
                val lastNotified = prefs.getLong("notified_vc", 0L)
                if (remoteVc > lastNotified) {
                    showUpdateNotification(remoteVn)
                    prefs.edit().putLong("notified_vc", remoteVc).apply()
                }
            }
            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }

    private fun showUpdateNotification(versionName: String) {
        val channelId = "nextsem_updates"
        val mgr = appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(
                channelId,
                "App Updates & AI Lessons",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for app updates, new AI lessons, and streak reminders"
            }
            mgr.createNotificationChannel(ch)
        }

        val playIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://play.google.com/store/apps/details?id=${appContext.packageName}")
        )
        val pending = PendingIntent.getActivity(
            appContext,
            9002,
            playIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = if (versionName.isNotEmpty()) "Update Available (v$versionName)" else "New App Update Available!"
        val notif = NotificationCompat.Builder(appContext, channelId)
            .setSmallIcon(R.drawable.app_logo)
            .setContentTitle(title)
            .setContentText("New AI lessons & improvements are live. Tap to update on Play Store!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        mgr.notify(9002, notif)
    }
}
