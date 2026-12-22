
package com.example.pixellock.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.size
import androidx.glance.appwidget.cornerRadius
import androidx.glance.Image
import androidx.glance.ImageProvider
import com.example.pixellock.R

class LockWidget : GlanceAppWidget() {

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        provideContent {
            LockWidgetContent()
        }
    }
}

@Composable
private fun LockWidgetContent() {

    Box(
        modifier = GlanceModifier
            .size(56.dp)
            .cornerRadius(28.dp)
            .background(androidx.compose.ui.graphics.Color.Black)
            .clickable(
                onClick = actionRunCallback<LockAction>()
            ),
        contentAlignment = Alignment.Center
    ) {

        Image(
            provider = ImageProvider(R.drawable.ic_lock),
            contentDescription = "Lock phone",
            modifier = GlanceModifier.size(28.dp)
        )
    }
}
