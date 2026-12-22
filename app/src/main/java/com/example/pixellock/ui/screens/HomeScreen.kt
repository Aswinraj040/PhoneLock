
package com.example.pixellock.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF10131B)
private val SurfaceDark = Color(0xFF1C2230)
private val Accent = Color(0xFFB8C7FF)
private val TextSecondary = Color(0xFFABB3C5)

@Composable
fun HomeScreen(
    isAdminActive: Boolean,
    onLockClick: () -> Unit,
    onActivateClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF202A40),
                        Background,
                        Color(0xFF10131B)
                    )
                )
            )
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(35.dp))

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "PIXEL LOCK",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Your phone. One tap away.",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Security",
                tint = Accent,
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Main Lock Button
        Box(
            modifier = Modifier
                .size(220.dp)
                .background(
                    color = Color(0xFF252F44),
                    shape = CircleShape
                )
                .border(
                    width = 2.dp,
                    color = Accent.copy(alpha = 0.5f),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            Surface(
                modifier = Modifier.size(175.dp),
                shape = CircleShape,
                color = Color(0xFF35445F),
                onClick = onLockClick,
                enabled = isAdminActive
            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Lock phone",
                        tint = Color.White,
                        modifier = Modifier.size(75.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Lock Device",
            color = Color.White,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tap the lock button to instantly secure your Pixel.",
            color = TextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(38.dp))

        // Administrator Status Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceDark
        ) {

            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = if (isAdminActive)
                        Icons.Default.Lock
                    else
                        Icons.Default.Lock,
                    contentDescription = null,
                    tint = if (isAdminActive)
                        Color(0xFF78D6A6)
                    else
                        Color(0xFFFFC46B),
                    modifier = Modifier.size(30.dp)
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Device Protection",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (isAdminActive)
                            "Administrator activated"
                        else
                            "Activation required",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }

                Text(
                    text = if (isAdminActive) "ACTIVE" else "SETUP",
                    color = if (isAdminActive)
                        Color(0xFF78D6A6)
                    else
                        Color(0xFFFFC46B),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (!isAdminActive) {

            Button(
                onClick = onActivateClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent,
                    contentColor = Color(0xFF172039)
                )
            ) {
                Text(
                    text = "Activate Device Administrator",
                    fontWeight = FontWeight.Bold
                )
            }

        } else {

            Text(
                text = "Your device is ready to lock.",
                color = Color(0xFF78D6A6),
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "PIXEL LOCK  •  VERSION 1.0",
            color = Color(0xFF747E91),
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(25.dp))
    }
}
