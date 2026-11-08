package dev.taskflow.feature.debug

import android.os.Process
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * WEEK 1 playground. Shows what survives rotation vs process death:
 *  - plain `remember`   -> lost on rotation
 *  - `rememberSaveable` -> survives rotation + process death (via saved state)
 *  - process-level val  -> survives rotation, lost on process death
 * Experiments are listed in docs/weeks/week-01.md.
 */
@Composable
fun LifecycleDebugScreen(restoredFromSavedState: Boolean) {
    var rememberCount by remember { mutableIntStateOf(0) }
    var saveableCount by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Lifecycle lab", style = MaterialTheme.typography.headlineSmall)
        Text("PID: ${Process.myPid()}")
        Text("Process start (elapsed ms): ${ProcessStartInfo.uptimeMs()}")
        Text("Restored from saved state: $restoredFromSavedState")
        Text("remember: $rememberCount")
        Text("rememberSaveable: $saveableCount")
        Text("process-level counter: ${ProcessStartInfo.processCounter}")

        Button(onClick = {
            rememberCount++
            saveableCount++
            ProcessStartInfo.processCounter++
        }) { Text("Increment all") }
    }
}

object ProcessStartInfo {
    var processCounter = 0
    fun uptimeMs(): Long = android.os.SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime()
}
