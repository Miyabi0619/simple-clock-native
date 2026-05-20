package com.example.simpleclock.ui.main

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.simpleclock.theme.AccentAmber
import com.example.simpleclock.theme.BackgroundStart
import com.example.simpleclock.theme.PrimaryCyan
import com.example.simpleclock.theme.PrimaryCyanDark
import com.example.simpleclock.theme.TextSecondary
import java.time.LocalDateTime
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AnalogClock(
    currentTime: LocalDateTime,
    millis: Int,
    modifier: Modifier = Modifier
) {
    val seconds = currentTime.second
    val minutes = currentTime.minute
    val hours = currentTime.hour

    val sweepSeconds = seconds + millis / 1000f
    val sweepMinutes = minutes + sweepSeconds / 60f
    val sweepHours = (hours % 12) + sweepMinutes / 60f

    Canvas(modifier = modifier.size(300.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.width / 2f - 20f

        // Outer Glow/Background Circle
        drawCircle(
            color = PrimaryCyanDark.copy(alpha = 0.05f),
            radius = radius + 15f,
            center = center
        )

        // Outer Ring
        drawCircle(
            color = PrimaryCyanDark.copy(alpha = 0.2f),
            radius = radius,
            center = center,
            style = Stroke(width = 4f)
        )

        // Dial Ticks
        for (i in 0 until 60) {
            val angle = i * 6 * PI / 180f
            val isMajor = i % 5 == 0
            val tickLength = if (isMajor) 20f else 8f
            val tickColor = if (isMajor) PrimaryCyan else TextSecondary.copy(alpha = 0.4f)
            val strokeWidth = if (isMajor) 3f else 1.5f

            val startX = center.x + (radius - tickLength) * cos(angle).toFloat()
            val startY = center.y + (radius - tickLength) * sin(angle).toFloat()
            val endX = center.x + radius * cos(angle).toFloat()
            val endY = center.y + radius * sin(angle).toFloat()

            drawLine(
                color = tickColor,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = strokeWidth
            )
        }

        // Hour Hand
        val hourAngle = (sweepHours * 30 - 90) * PI / 180f
        val hourHandLength = radius * 0.5f
        val hourX = center.x + hourHandLength * cos(hourAngle).toFloat()
        val hourY = center.y + hourHandLength * sin(hourAngle).toFloat()
        drawLine(
            color = Color.White,
            start = center,
            end = Offset(hourX, hourY),
            strokeWidth = 7f,
            cap = StrokeCap.Round
        )

        // Minute Hand
        val minuteAngle = (sweepMinutes * 6 - 90) * PI / 180f
        val minuteHandLength = radius * 0.72f
        val minuteX = center.x + minuteHandLength * cos(minuteAngle).toFloat()
        val minuteY = center.y + minuteHandLength * sin(minuteAngle).toFloat()
        drawLine(
            color = Color.White.copy(alpha = 0.8f),
            start = center,
            end = Offset(minuteX, minuteY),
            strokeWidth = 4.5f,
            cap = StrokeCap.Round
        )

        // Second Hand (Sweep motion, colored in Amber/Gold for contrast)
        val secondAngle = (sweepSeconds * 6 - 90) * PI / 180f
        val secondHandLength = radius * 0.85f
        val secondX = center.x + secondHandLength * cos(secondAngle).toFloat()
        val secondY = center.y + secondHandLength * sin(secondAngle).toFloat()
        // Tail of second hand
        val tailX = center.x - (radius * 0.15f) * cos(secondAngle).toFloat()
        val tailY = center.y - (radius * 0.15f) * sin(secondAngle).toFloat()

        drawLine(
            color = AccentAmber,
            start = Offset(tailX, tailY),
            end = Offset(secondX, secondY),
            strokeWidth = 2f,
            cap = StrokeCap.Round
        )

        // Center Pin
        drawCircle(
            color = AccentAmber,
            radius = 6f,
            center = center
        )
        drawCircle(
            color = BackgroundStart,
            radius = 2.5f,
            center = center
        )
    }
}
