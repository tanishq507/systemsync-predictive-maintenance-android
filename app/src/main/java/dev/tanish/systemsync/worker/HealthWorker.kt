package dev.tanish.systemsync.worker

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.room.Room
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dev.tanish.systemsync.data.AppDatabase
import dev.tanish.systemsync.domain.HealthScore

class HealthWorker(context: Context, parameters: WorkerParameters) : CoroutineWorker(context, parameters) {
    override suspend fun doWork(): Result {
        val database = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "systemsync.db").build()
        return try {
            val latest = database.readings().latest() ?: return Result.success()
            if (HealthScore.risk(latest) >= 70) notifyOwner(latest.id.toInt(), HealthScore.risk(latest))
            Result.success()
        } finally {
            database.close()
        }
    }

    private fun notifyOwner(id: Int, risk: Int) {
        if (Build.VERSION.SDK_INT >= 33 && applicationContext.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(NotificationChannel("machine-alerts", "Machine alerts", NotificationManager.IMPORTANCE_DEFAULT))
        val notification = NotificationCompat.Builder(applicationContext, "machine-alerts")
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("Machine needs attention")
            .setContentText("Demo health risk is $risk%. Check the latest reading.")
            .setAutoCancel(true)
            .build()
        manager.notify(id, notification)
    }
}
