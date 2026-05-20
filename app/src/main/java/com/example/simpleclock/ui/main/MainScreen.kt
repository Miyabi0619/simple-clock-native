package com.example.simpleclock.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simpleclock.theme.*
import java.time.LocalDateTime
import java.util.Calendar

@Composable
fun MainScreen(
  modifier: Modifier = Modifier,
) {
  var isAnalog by remember { mutableStateOf(true) }
  var currentTime by remember { mutableStateOf(LocalDateTime.now()) }
  var millis by remember { mutableStateOf(0) }

  LaunchedEffect(Unit) {
    while (true) {
      withFrameMillis {
        currentTime = LocalDateTime.now()
        millis = Calendar.getInstance().get(Calendar.MILLISECOND)
      }
    }
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(BackgroundStart, BackgroundEnd)
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween,
      modifier = Modifier
        .fillMaxSize()
        .padding(top = 48.dp, bottom = 48.dp, start = 32.dp, end = 32.dp)
    ) {
      // Header / Title
      Text(
        text = "SIMPLE CLOCK",
        color = TextSecondary,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 4.sp,
        modifier = Modifier.padding(top = 16.dp)
      )

      // Clock Display Area
      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth(),
        contentAlignment = Alignment.Center
      ) {
        if (isAnalog) {
          AnalogClock(currentTime = currentTime, millis = millis)
        } else {
          DigitalClock(currentTime = currentTime)
        }
      }

      // Elegant Toggle Switch
      Row(
        modifier = Modifier
          .clip(RoundedCornerShape(24.dp))
          .background(SurfaceDark)
          .border(1.dp, TextSecondary.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
          .padding(4.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
      ) {
        val optionModifier = @Composable { active: Boolean ->
          Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (active) PrimaryCyan else Color.Transparent)
            .padding(horizontal = 24.dp, vertical = 8.dp)
        }

        Box(
          modifier = optionModifier(isAnalog)
            .clickable { isAnalog = true },
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "ANALOG",
            color = if (isAnalog) BackgroundEnd else TextSecondary,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
          )
        }

        Box(
          modifier = optionModifier(!isAnalog)
            .clickable { isAnalog = false },
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "DIGITAL",
            color = if (!isAnalog) BackgroundEnd else TextSecondary,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
          )
        }
      }
    }
  }
}

