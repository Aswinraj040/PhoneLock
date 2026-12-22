
package com.example.pixellock.services

import android.content.ComponentName
import android.content.Context
import android.provider.Settings
import android.text.TextUtils

class DeviceLockManager(context: Context) {

    private val appContext = context.applicationContext

    /**
     * Checks whether PixelLock Accessibility Service
     * has been enabled in Android Settings.
     */
    fun isAccessibilityEnabled(): Boolean {

        val expectedComponent = ComponentName(
            appContext,
            PixelLockAccessibilityService::class.java
        )

        val enabledServices = Settings.Secure.getString(
            appContext.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false

        val serviceList = TextUtils.SimpleStringSplitter(':')
        serviceList.setString(enabledServices)

        return serviceList.any { enabledService ->
            ComponentName.unflattenFromString(enabledService) == expectedComponent
        }
    }

    /**
     * Checks whether the accessibility service is
     * enabled and currently connected.
     */
    fun isReady(): Boolean {
        return isAccessibilityEnabled() &&
                PixelLockAccessibilityService.isConnected()
    }

    /**
     * Requests Android to lock the screen using
     * the Accessibility Global Action.
     */
    fun lockDevice(): Boolean {

        if (!isAccessibilityEnabled()) {
            return false
        }

        if (!PixelLockAccessibilityService.isConnected()) {
            return false
        }

        return PixelLockAccessibilityService.lockScreen()
    }
}
