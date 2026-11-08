package dev.taskflow

import android.app.Application
import android.os.Build
import android.os.StrictMode
import android.util.Log
import dev.taskflow.core.dispatchers.DefaultDispatcherProvider
import dev.taskflow.core.dispatchers.DispatcherProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

/**
 * Manual DI container. Intentionally no Hilt/Koin yet: you feel the wiring cost,
 * then decide in week 10 (modularization) what to adopt and write an ADR.
 */
class AppContainer {
    val dispatchers: DispatcherProvider = DefaultDispatcherProvider
    val appScope = CoroutineScope(SupervisorJob() + dispatchers.default)
}

class TaskflowApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        Log.i(TAG, "Application.onCreate pid=${android.os.Process.myPid()} (new process = cold start or process death)")
        container = AppContainer()
        if (BuildConfigDebug.isDebuggable(this)) enableStrictMode()
    }

    private fun enableStrictMode() {
        StrictMode.setThreadPolicy(
            StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build()
        )
        StrictMode.setVmPolicy(
            StrictMode.VmPolicy.Builder().detectAll().penaltyLog().build()
        )
    }

    companion object {
        const val TAG = "Taskflow"
    }
}

private object BuildConfigDebug {
    fun isDebuggable(app: Application): Boolean =
        app.applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE != 0
}
