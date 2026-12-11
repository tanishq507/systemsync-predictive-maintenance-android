package dev.tanish.systemsync

import android.app.Application
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import dev.tanish.systemsync.di.AppComponent
import dev.tanish.systemsync.di.AppModule
import dev.tanish.systemsync.di.DaggerAppComponent
import dev.tanish.systemsync.worker.HealthWorker
import java.util.concurrent.TimeUnit

class SystemSyncApp : Application() {
    lateinit var component: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()
        component = DaggerAppComponent.builder().appModule(AppModule(this)).build()
        val request = PeriodicWorkRequestBuilder<HealthWorker>(15, TimeUnit.MINUTES).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork("health-check", ExistingPeriodicWorkPolicy.KEEP, request)
    }
}
