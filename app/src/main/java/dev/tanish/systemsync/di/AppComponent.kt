package dev.tanish.systemsync.di

import dagger.Component
import dev.tanish.systemsync.ui.MainActivity
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {
    fun inject(activity: MainActivity)
}
