
package com.example.pixellock.services

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class PixelLockAccessibilityService : AccessibilityService() {

    companion object {
        private const val TAG = "PixelLockAccessibility"

        @Volatile
        private var serviceInstance: PixelLockAccessibilityService? = null

        fun isConnected(): Boolean {
            return serviceInstance != null
        }

        fun lockScreen(): Boolean {
            val service = serviceInstance ?: return false

            return try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    service.performGlobalAction(
                        GLOBAL_ACTION_LOCK_SCREEN
                    )
                } else {
                    false
                }
            } catch (exception: Exception) {
                Log.e(TAG, "Unable to lock screen", exception)
                false
            }
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()

        serviceInstance = this

        Log.d(TAG, "PixelLock Accessibility Service connected")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // PixelLock does not need to monitor accessibility events.
    }

    override fun onInterrupt() {
        Log.d(TAG, "Accessibility service interrupted")
    }

    override fun onUnbind(intent: Intent?): Boolean {
        if (serviceInstance === this) {
            serviceInstance = null
        }

        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        if (serviceInstance === this) {
            serviceInstance = null
        }

        super.onDestroy()
    }
}
