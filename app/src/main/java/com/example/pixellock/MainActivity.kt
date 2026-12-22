
package com.example.pixellock

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pixellock.admin.LockAdminReceiver
import com.example.pixellock.services.DeviceLockManager
import com.example.pixellock.ui.screens.HomeScreen
import com.example.pixellock.ui.theme.PixelLockTheme
import android.provider.Settings

class MainActivity : ComponentActivity() {

    private lateinit var lockManager: DeviceLockManager

    private var isAccessibilityEnabled by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        lockManager = DeviceLockManager(this)

        isAccessibilityEnabled = lockManager.isReady()

        setContent {

            PixelLockTheme {

                HomeScreen(
                    isAdminActive = isAccessibilityEnabled,

                    onLockClick = {
                        if (!lockManager.lockDevice()) {
                            Toast.makeText(
                                this,
                                "PixelLock service is not ready.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },

                    onActivateClick = {
                        startActivity(
                            Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                        )
                    }
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()

        if (::lockManager.isInitialized) {
            isAccessibilityEnabled = lockManager.isReady()
        }
    }

    private fun requestDeviceAdmin() {

        val component = ComponentName(
            this,
            LockAdminReceiver::class.java
        )

        val intent = Intent(
            DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN
        ).apply {

            putExtra(
                DevicePolicyManager.EXTRA_DEVICE_ADMIN,
                component
            )

            putExtra(
                DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                "Pixel Lock needs permission to lock your device."
            )
        }

        startActivity(intent)
    }
}
