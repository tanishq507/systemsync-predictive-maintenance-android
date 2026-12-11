package dev.tanish.systemsync.ui

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import dev.tanish.systemsync.SystemSyncApp
import dev.tanish.systemsync.data.ReadingDao
import dev.tanish.systemsync.databinding.ActivityMainBinding
import dev.tanish.systemsync.worker.HealthWorker
import javax.inject.Inject

class MainActivity : AppCompatActivity() {
    @Inject lateinit var dao: ReadingDao
    private val model: MainViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T = MainViewModel(dao) as T
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as SystemSyncApp).component.inject(this)
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        binding.lifecycleOwner = this
        binding.vm = model
        setContentView(binding.root)
        binding.addReading.setOnClickListener { model.addSample() }
        binding.checkNow.setOnClickListener {
            WorkManager.getInstance(this).enqueue(OneTimeWorkRequestBuilder<HealthWorker>().build())
        }
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }
    }
}
