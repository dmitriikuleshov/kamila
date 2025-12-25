package com.example.pixeleaters.ui.kit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object ToolbarSpec {
    val Height: Dp = 84.dp
    val HorizontalPad: Dp = 16.dp
    val VerticalPad: Dp = 13.dp
    val Divider: Color = Color(0xFFE6E6E6)
}

@Composable
fun Toolbar(
    modifier: Modifier = Modifier,
    height: Dp = ToolbarSpec.Height,
    background: Color = Color.White,
    divider: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .padding(horizontal = ToolbarSpec.HorizontalPad, vertical = ToolbarSpec.VerticalPad),
            verticalAlignment = Alignment.CenterVertically
        ) {
            content()
        }

        if (divider) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(ToolbarSpec.Divider)
            )
        }
    }
}


