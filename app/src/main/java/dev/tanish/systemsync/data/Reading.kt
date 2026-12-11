package dev.tanish.systemsync.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "readings")
data class Reading(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long,
    val temperatureC: Double,
    val vibrationMmS: Double,
    val currentA: Double,
)
