package dev.tanish.systemsync.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ReadingDao {
    @Insert suspend fun insert(reading: Reading)
    @Query("SELECT * FROM readings ORDER BY timestamp DESC, id DESC LIMIT 20")
    fun recent(): LiveData<List<Reading>>
    @Query("SELECT * FROM readings ORDER BY timestamp DESC, id DESC LIMIT 1")
    suspend fun latest(): Reading?
}
