package online.nextsem.ai

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class NextSemMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val title = message.notification?.title ?: message.data["title"] ?: "NextSem AI Engineer"
        val body = message.notification?.body ?: message.data["body"] ?: "New update & AI lessons available!"
        val playUrl = message.data["playUrl"] ?: ""
        showNotification(title, body, playUrl)
    }

    private fun showNotification(title: String, body: String, playUrl: String) {
        val channelId = "nextsem_updates"
        val mgr = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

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

        val tapIntent = if (playUrl.isNotEmpty()) {
            Intent(Intent.ACTION_VIEW, Uri.parse(playUrl))
        } else {
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
        }

        val pending = PendingIntent.getActivity(
            this,
            System.currentTimeMillis().toInt(),
            tapIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.app_logo)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()

        mgr.notify(System.currentTimeMillis().toInt(), notif)
    }
}
