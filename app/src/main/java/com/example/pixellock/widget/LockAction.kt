
package com.example.pixellock.widget

import android.content.Context
import android.widget.Toast
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.example.pixellock.services.DeviceLockManager

class LockAction : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        val lockManager = DeviceLockManager(context)

        if (!lockManager.isAccessibilityEnabled()) {

            Toast.makeText(
                context,
                "Please enable PixelLock Accessibility Service first.",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        if (!lockManager.isReady()) {

            Toast.makeText(
                context,
                "PixelLock service is starting. Please try again.",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val success = lockManager.lockDevice()

        if (!success) {
            Toast.makeText(
                context,
                "Unable to lock the screen. Please try again.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
