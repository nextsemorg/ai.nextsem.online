package online.nextsem.ai

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class SetupReminderWorker(
    private val appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val prefs = appContext.getSharedPreferences("nextsem_native", Context.MODE_PRIVATE)
        val pendingText = prefs.getString("pending_setup_items", "") ?: ""
        if (pendingText.isEmpty()) return Result.success()

        val channelId = "nextsem_updates"
        val mgr = appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(
                channelId,
                "App Updates & AI Lessons",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for app updates, new AI lessons, and setup reminders"
            }
            mgr.createNotificationChannel(ch)
        }

        val intent = Intent(appContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pending = PendingIntent.getActivity(
            appContext,
            9003,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(appContext, channelId)
            .setSmallIcon(R.drawable.app_logo)
            .setContentTitle("Complete Your Career Setup 🔔")
            .setContentText("Pending: $pendingText — Tap to connect anytime!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        mgr.notify(9003, notif)
        return Result.success()
    }
}
