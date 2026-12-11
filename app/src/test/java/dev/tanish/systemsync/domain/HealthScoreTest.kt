package dev.tanish.systemsync.domain

import dev.tanish.systemsync.data.Reading
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HealthScoreTest {
    @Test fun lowSensorValuesAreHealthy() {
        val reading = Reading(timestamp = 1, temperatureC = 55.0, vibrationMmS = 1.0, currentA = 7.0)
        assertEquals(0, HealthScore.risk(reading))
        assertEquals("Healthy", HealthScore.label(reading))
    }

    @Test fun severeReadingsProduceHighRisk() {
        val reading = Reading(timestamp = 1, temperatureC = 100.0, vibrationMmS = 10.0, currentA = 20.0)
        assertTrue(HealthScore.risk(reading) >= 70)
        assertEquals("High risk", HealthScore.label(reading))
    }
}
