package dev.tanish.systemsync.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.tanish.systemsync.data.Reading
import dev.tanish.systemsync.data.ReadingDao
import dev.tanish.systemsync.domain.HealthScore
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

class MainViewModel(private val dao: ReadingDao) : ViewModel() {
    private val readings = dao.recent()
    val status: LiveData<String> = MediatorLiveData<String>().also { result ->
        result.addSource(readings) { values -> result.value = values.firstOrNull()?.let { "${HealthScore.label(it)} · risk ${HealthScore.risk(it)}%" } ?: "No readings yet" }
    }
    val latestDetails: LiveData<String> = MediatorLiveData<String>().also { result ->
        result.addSource(readings) { values -> result.value = values.firstOrNull()?.let { "Temperature %.1f °C · vibration %.1f mm/s · current %.1f A".format(it.temperatureC, it.vibrationMmS, it.currentA) } ?: "Add a sample to begin." }
    }
    val historyText: LiveData<String> = MediatorLiveData<String>().also { result ->
        result.addSource(readings) { values -> result.value = values.joinToString("\n") {
            "${DateFormat.getDateTimeInstance().format(Date(it.timestamp))}  ·  ${HealthScore.label(it)}  ·  ${HealthScore.risk(it)}%"
        } }
    }

    fun addSample() = viewModelScope.launch {
        val sample = when ((readings.value?.size ?: 0) % 4) {
            0 -> Triple(58.0, 1.7, 7.5)
            1 -> Triple(72.0, 4.2, 10.0)
            2 -> Triple(88.0, 8.1, 16.5)
            else -> Triple(65.0, 3.0, 9.0)
        }
        dao.insert(Reading(timestamp = System.currentTimeMillis(), temperatureC = sample.first,
            vibrationMmS = sample.second, currentA = sample.third))
    }
}
