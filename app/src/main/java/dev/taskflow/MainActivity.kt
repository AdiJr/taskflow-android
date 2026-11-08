package dev.taskflow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dev.taskflow.feature.debug.LifecycleDebugScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TaskflowApp.TAG, "Activity.onCreate savedState=${savedInstanceState != null}")
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Week 3 replaces this with the task list; keep the debug screen reachable.
                    LifecycleDebugScreen(restoredFromSavedState = savedInstanceState != null)
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.i(TaskflowApp.TAG, "Activity.onStart") }
    override fun onResume() { super.onResume(); Log.i(TaskflowApp.TAG, "Activity.onResume") }
    override fun onPause() { super.onPause(); Log.i(TaskflowApp.TAG, "Activity.onPause") }
    override fun onStop() { super.onStop(); Log.i(TaskflowApp.TAG, "Activity.onStop") }
    override fun onDestroy() {
        super.onDestroy()
        Log.i(TaskflowApp.TAG, "Activity.onDestroy isChangingConfigurations=$isChangingConfigurations")
    }
}
