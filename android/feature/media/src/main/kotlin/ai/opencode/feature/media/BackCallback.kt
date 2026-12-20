package ai.opencode.feature.media

import android.os.Build
import android.window.OnBackInvokedCallback
import androidx.activity.OnBackPressedCallback
import androidx.activity.OnBackPressedDispatcherOwner
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState

object BackCallbackPriority {
    const val Default = 0
    const val AboveDefault = 1
    const val Overlay = 1_000_000
}

/** Registers a back callback on the host activity while [enabled]. */
@Composable
fun ActivityBackCallback(
    enabled: Boolean,
    priority: Int = BackCallbackPriority.Default,
    onBack: () -> Unit,
) {
    val activity = LocalActivity.current ?: return
    val currentOnBack by rememberUpdatedState(onBack)
    DisposableEffect(activity, enabled, priority) {
        if (!enabled) return@DisposableEffect onDispose { }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val callback = OnBackInvokedCallback { currentOnBack() }
            val dispatcher = activity.onBackInvokedDispatcher
            dispatcher.registerOnBackInvokedCallback(priority, callback)
            onDispose { dispatcher.unregisterOnBackInvokedCallback(callback) }
        } else {
            val dispatcher = (activity as? OnBackPressedDispatcherOwner)?.onBackPressedDispatcher
                ?: return@DisposableEffect onDispose { }
            val callback = object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    currentOnBack()
                }
            }
            dispatcher.addCallback(callback)
            onDispose { callback.remove() }
        }
    }
}
