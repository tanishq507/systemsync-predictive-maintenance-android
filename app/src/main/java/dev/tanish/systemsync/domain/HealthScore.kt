package dev.tanish.systemsync.domain

import dev.tanish.systemsync.data.Reading
import kotlin.math.roundToInt

/** Explainable demo score; thresholds are illustrative, not trained. */
object HealthScore {
    fun risk(reading: Reading): Int {
        require(reading.temperatureC.isFinite() && reading.vibrationMmS.isFinite() && reading.currentA.isFinite())
        val temperature = ((reading.temperatureC - 60.0) / 40.0).coerceIn(0.0, 1.0)
        val vibration = ((reading.vibrationMmS - 2.0) / 8.0).coerceIn(0.0, 1.0)
        val current = ((reading.currentA - 8.0) / 12.0).coerceIn(0.0, 1.0)
        return ((temperature * .35 + vibration * .45 + current * .20) * 100).roundToInt()
    }

    fun label(reading: Reading): String = when {
        risk(reading) >= 70 -> "High risk"
        risk(reading) >= 35 -> "Monitor"
        else -> "Healthy"
    }
}
