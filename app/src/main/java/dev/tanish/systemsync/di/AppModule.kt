package dev.tanish.systemsync.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dev.tanish.systemsync.data.AppDatabase
import dev.tanish.systemsync.data.ReadingDao
import javax.inject.Singleton

@Module
class AppModule(private val context: Context) {
    @Provides @Singleton fun database(): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "systemsync.db").build()
    @Provides fun dao(database: AppDatabase): ReadingDao = database.readings()
}
