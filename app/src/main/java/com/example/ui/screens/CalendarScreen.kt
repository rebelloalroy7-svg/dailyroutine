package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DayHistory
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.WaterBlue
import com.example.viewmodel.UiState

@Composable
fun CalendarScreen(
  uiState: UiState,
  onSelectDay: (DayHistory) -> Unit,
  modifier: Modifier = Modifier
) {
  var currentMonthName by remember { mutableStateOf("August 2026") }
  val selectedDay = uiState.selectedCalendarDay

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .testTag("calendar_screen_content"),
    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 100.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    // Title Header
    item {
      Column(modifier = Modifier.padding(top = 8.dp)) {
        Text(
          text = "Monthly Review",
          style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground
        )
        Text(
          text = "Track your daily consistency and completed habits",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }

    // Month Navigation Card + Calendar Grid
    item {
      Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("calendar_card")
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          // Month navigation bar
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            IconButton(
              onClick = { /* Previous month */ },
              modifier = Modifier.testTag("prev_month_button")
            ) {
              Icon(Icons.Default.ChevronLeft, contentDescription = "Previous month")
            }

            Text(
              text = currentMonthName,
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onSurface
            )

            IconButton(
              onClick = { /* Next month */ },
              modifier = Modifier.testTag("next_month_button")
            ) {
              Icon(Icons.Default.ChevronRight, contentDescription = "Next month")
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          // Day of week headers (Mon, Tue, Wed, Thu, Fri, Sat, Sun)
          val weekdays = listOf("M", "T", "W", "T", "F", "S", "S")
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            weekdays.forEach { day ->
              Text(
                text = day,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
              )
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // August 2026 starts on Saturday (5 empty slots for Mon-Fri)
          val emptyOffset = 5
          val totalCells = emptyOffset + uiState.calendarDays.size
          val gridRows = (totalCells + 6) / 7

          Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            for (row in 0 until gridRows) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                for (col in 0 until 7) {
                  val cellIndex = row * 7 + col
                  val dayIndex = cellIndex - emptyOffset
                  if (dayIndex in uiState.calendarDays.indices) {
                    val day = uiState.calendarDays[dayIndex]
                    val isSelected = selectedDay?.dayOfMonth == day.dayOfMonth

                    Box(
                      modifier = Modifier
                        .weight(1f)
                        .padding(2.dp)
                    ) {
                      CalendarDayCell(
                        day = day,
                        isSelected = isSelected,
                        onSelect = { onSelectDay(day) }
                      )
                    }
                  } else {
                    Spacer(modifier = Modifier.weight(1f))
                  }
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Calendar Legend
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
          ) {
            LegendItem(color = EmeraldSuccess, label = "Completed (≥80%)")
            LegendItem(color = MaterialTheme.colorScheme.tertiary, label = "Partial (50-79%)")
            LegendItem(color = MaterialTheme.colorScheme.outlineVariant, label = "Upcoming")
          }
        }
      }
    }

    // Selected Day Details Section
    if (selectedDay != null) {
      item {
        SelectedDayDetailCard(day = selectedDay)
      }
    }
  }
}

@Composable
private fun CalendarDayCell(
  day: DayHistory,
  isSelected: Boolean,
  onSelect: () -> Unit
) {
  val borderColor = when {
    isSelected -> MaterialTheme.colorScheme.primary
    else -> Color.Transparent
  }

  val containerColor = when {
    isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
    day.isToday -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    else -> Color.Transparent
  }

  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .aspectRatio(1f)
      .clip(RoundedCornerShape(12.dp))
      .background(containerColor)
      .border(
        width = if (isSelected) 2.dp else if (day.isToday) 1.dp else 0.dp,
        color = if (isSelected) MaterialTheme.colorScheme.primary else if (day.isToday) MaterialTheme.colorScheme.outline else Color.Transparent,
        shape = RoundedCornerShape(12.dp)
      )
      .clickable { onSelect() }
      .testTag("calendar_day_${day.dayOfMonth}")
  ) {
    if (!day.isFuture) {
      val progress = day.completionPercentage / 100f
      val progressColor = when {
        day.completionPercentage >= 80 -> EmeraldSuccess
        day.completionPercentage >= 40 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.outline
      }

      CircularProgressIndicator(
        progress = { progress },
        modifier = Modifier
          .size(32.dp)
          .padding(2.dp),
        color = progressColor,
        trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        strokeWidth = 3.dp,
        strokeCap = StrokeCap.Round
      )
    }

    Text(
      text = "${day.dayOfMonth}",
      style = MaterialTheme.typography.bodySmall.copy(
        fontWeight = if (day.isToday || isSelected) FontWeight.Bold else FontWeight.Normal,
        fontSize = 12.sp
      ),
      color = when {
        day.isFuture -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
        day.isToday -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurface
      }
    )
  }
}

@Composable
private fun LegendItem(color: Color, label: String) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Box(
      modifier = Modifier
        .size(8.dp)
        .clip(CircleShape)
        .background(color)
    )
    Spacer(modifier = Modifier.width(4.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
      color = MaterialTheme.colorScheme.onSurfaceVariant
    )
  }
}

@Composable
private fun SelectedDayDetailCard(day: DayHistory) {
  Card(
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surface
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("selected_day_detail_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      // Header with Date and Completion %
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = day.fullDateString,
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onSurface
            )
            if (day.isToday) {
              Spacer(modifier = Modifier.width(8.dp))
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer
              ) {
                Text(
                  text = "TODAY",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }
          }
          Text(
            text = if (day.isFuture) "Upcoming Day" else "${day.tasksCompleted.size} completed · ${day.tasksMissed.size} missed",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }

        Surface(
          shape = RoundedCornerShape(16.dp),
          color = when {
            day.isFuture -> MaterialTheme.colorScheme.surfaceVariant
            day.completionPercentage >= 80 -> EmeraldSuccess.copy(alpha = 0.15f)
            else -> MaterialTheme.colorScheme.tertiaryContainer
          }
        ) {
          Text(
            text = if (day.isFuture) "--%" else "${day.completionPercentage}%",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = when {
              day.isFuture -> MaterialTheme.colorScheme.onSurfaceVariant
              day.completionPercentage >= 80 -> EmeraldSuccess
              else -> MaterialTheme.colorScheme.onTertiaryContainer
            },
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
          )
        }
      }

      // Tasks Completed & Tasks Missed
      if (!day.isFuture) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Tasks & Activities",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
          )

          if (day.tasksCompleted.isNotEmpty()) {
            day.tasksCompleted.forEach { taskTitle ->
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
              ) {
                Icon(
                  imageVector = Icons.Default.CheckCircle,
                  contentDescription = null,
                  tint = EmeraldSuccess,
                  modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = taskTitle,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurface
                )
              }
            }
          }

          if (day.tasksMissed.isNotEmpty()) {
            day.tasksMissed.forEach { taskTitle ->
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
              ) {
                Icon(
                  imageVector = Icons.Default.Cancel,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                  modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "$taskTitle (Missed)",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }
        }

        // Hydration Breakdown
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.LocalDrink,
                contentDescription = null,
                tint = WaterBlue,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Water Progress",
                style = MaterialTheme.typography.labelLarge
              )
            }
            Text(
              text = "${day.waterLiters}L / ${day.targetWaterLiters}L",
              style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
              color = WaterBlue
            )
          }

          LinearProgressIndicator(
            progress = { (day.waterLiters / day.targetWaterLiters).coerceIn(0f, 1f) },
            modifier = Modifier
              .fillMaxWidth()
              .height(8.dp)
              .clip(RoundedCornerShape(4.dp)),
            color = WaterBlue,
            trackColor = WaterBlue.copy(alpha = 0.15f)
          )
        }

        // Habits Completed
        if (day.habitsCompleted.isNotEmpty()) {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "Habits Completed",
              style = MaterialTheme.typography.labelLarge
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              day.habitsCompleted.forEach { habit ->
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Icon(
                      imageVector = Icons.Default.TaskAlt,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.secondary,
                      modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = habit,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                  }
                }
              }
            }
          }
        }
      } else {
        Text(
          text = "This day is in the future. Your scheduled routines will activate on this date.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }
  }
}
