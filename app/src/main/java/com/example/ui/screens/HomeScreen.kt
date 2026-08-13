package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DailyQuote
import com.example.model.MorningRoutineStep
import com.example.model.ScheduleEvent
import com.example.model.TaskItem
import com.example.model.TaskStatus
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.PurpleAccent
import com.example.ui.theme.WaterBlue
import com.example.viewmodel.UiState

@Composable
fun HomeScreen(
  uiState: UiState,
  greeting: String,
  overallCompletion: Int,
  wakeUpPreview: String,
  onToggleTask: (String) -> Unit,
  onEditTask: (TaskItem) -> Unit,
  onDeleteTask: (String) -> Unit,
  onSkipTask: (String) -> Unit,
  onAddWater: (Float) -> Unit,
  onOpenQuickAdd: () -> Unit,
  onStartSleep: (Int) -> Unit,
  onWakeUp: () -> Unit,
  onSelectSleepCycles: (Int) -> Unit,
  onToggleMorningStep: (String) -> Unit,
  onNextQuote: () -> Unit,
  modifier: Modifier = Modifier
) {
  val completedTasksCount = uiState.tasks.count { it.isCompleted }
  val applicableTasksCount = uiState.tasks.count { !it.isSkipped }
  val skippedTasksCount = uiState.tasks.count { it.isSkipped }

  Box(modifier = modifier.fillMaxSize()) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .testTag("home_screen_content"),
      contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 100.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
      // 1. GREETING & DATE HEADER (Day 1 Focus)
      item {
        HeaderSection(
          greeting = greeting,
          dateString = "Day 1 • Thursday, 13 August",
          streakDays = uiState.currentStreak
        )
      }

      // 2. DAILY INSPIRATIONAL QUOTE CARD
      item {
        DailyQuoteCard(
          quote = uiState.dailyQuote,
          onNextQuote = onNextQuote
        )
      }

      // 3. TODAY'S PROGRESS OVERVIEW CARD
      item {
        TodayProgressCard(
          completionPercentage = overallCompletion,
          tasksCompleted = completedTasksCount,
          applicableTasks = applicableTasksCount,
          totalTasks = uiState.tasks.size,
          skippedTasks = skippedTasksCount
        )
      }

      // 4. HYDRATION TRACKER (MOVED UP)
      item {
        SectionTitle(
          title = "Hydration Tracker",
          badge = "${((uiState.waterLiters / uiState.waterTargetLiters) * 100).toInt()}% of daily target"
        )
      }

      item {
        WaterProgressCard(
          currentLiters = uiState.waterLiters,
          targetLiters = uiState.waterTargetLiters,
          onAddWater = onAddWater
        )
      }

      // 5. MORNING ROUTINE GUIDE (What to do in the morning)
      item {
        MorningRoutineCard(
          steps = uiState.morningSteps,
          onToggleStep = onToggleMorningStep
        )
      }

      // 6. TODAY'S SCHEDULE & STUDY TIMES
      item {
        SectionTitle(
          title = "Today's Schedule & Timeline",
          badge = "${uiState.scheduleEvents.size} events"
        )
      }

      item {
        ScheduleTimelineCard(events = uiState.scheduleEvents)
      }

      // 7. STUDY ROUTINE FOCUS CARD
      item {
        StudyRoutineCard()
      }

      // 8. TODAY'S TASKS (CHECKLIST)
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text(
              text = "Today's Tasks",
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onBackground
            )
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = MaterialTheme.colorScheme.surfaceVariant
            ) {
              Text(
                text = if (skippedTasksCount > 0) "$completedTasksCount/$applicableTasksCount done • $skippedTasksCount skipped"
                       else "$completedTasksCount/${uiState.tasks.size} done",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }

          FilledTonalButton(
            onClick = onOpenQuickAdd,
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            modifier = Modifier.testTag("add_task_inline_button")
          ) {
            Icon(
              imageVector = Icons.Default.Add,
              contentDescription = null,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Add Task",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            )
          }
        }
      }

      if (uiState.tasks.isEmpty()) {
        item {
          OutlinedCard(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
              )
              Text(
                text = "No tasks yet for today",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
              )
              Text(
                text = "Tap '+ Add Task' or set recurring routines in Profile > Routines to populate your day automatically.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Button(
                onClick = onOpenQuickAdd,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(top = 8.dp)
              ) {
                Text("Create Task")
              }
            }
          }
        }
      } else {
        items(uiState.tasks, key = { it.id }) { task ->
          TaskItemCard(
            task = task,
            onToggle = { onToggleTask(task.id) },
            onEdit = { onEditTask(task) },
            onDelete = { onDeleteTask(task.id) },
            onSkip = {
              if (task.isSkipped) onToggleTask(task.id) else onSkipTask(task.id)
            }
          )
        }
      }

      // 9. SMART SLEEP & WAKE-UP ROUTINE CARD (MOVED DOWN - Evening wind-down)
      item {
        SectionTitle(
          title = "Sleep & Smart Wake-Up",
          badge = if (uiState.sleepSession.isSleeping) "Active Sleep Mode" else "Evening Routine"
        )
      }

      item {
        SleepAndWakeCard(
          isSleeping = uiState.sleepSession.isSleeping,
          sleepStartTime = uiState.sleepSession.sleepStartTime,
          calculatedWakeUpTime = uiState.sleepSession.calculatedWakeUpTime,
          selectedCycles = uiState.sleepSession.sleepCycleCount,
          wakeUpPreview = wakeUpPreview,
          lastSleepSummary = uiState.sleepSession.lastSleepSummary,
          onStartSleep = onStartSleep,
          onWakeUp = onWakeUp,
          onSelectCycles = onSelectSleepCycles
        )
      }
    }

    // Quick Add FAB
    FloatingActionButton(
      onClick = onOpenQuickAdd,
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(end = 20.dp, bottom = 24.dp)
        .testTag("quick_add_fab"),
      containerColor = MaterialTheme.colorScheme.primary,
      contentColor = MaterialTheme.colorScheme.onPrimary,
      shape = RoundedCornerShape(18.dp)
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(Icons.Default.Add, contentDescription = "Add Task")
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Add Task",
          style = MaterialTheme.typography.labelLarge
        )
      }
    }
  }
}

@Composable
private fun SleepAndWakeCard(
  isSleeping: Boolean,
  sleepStartTime: String?,
  calculatedWakeUpTime: String?,
  selectedCycles: Int,
  wakeUpPreview: String,
  lastSleepSummary: String?,
  onStartSleep: (Int) -> Unit,
  onWakeUp: () -> Unit,
  onSelectCycles: (Int) -> Unit
) {
  Card(
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isSleeping) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f)
      else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("sleep_wake_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = CircleShape,
            color = if (isSleeping) PurpleAccent.copy(alpha = 0.2f) else MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f),
            modifier = Modifier.size(40.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = if (isSleeping) Icons.Default.Bedtime else Icons.Default.Alarm,
                contentDescription = null,
                tint = if (isSleeping) PurpleAccent else MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(22.dp)
              )
            }
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = if (isSleeping) "Sleep Mode Active" else "Sleep & Smart Wake-Up",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = if (isSleeping) "Sleep session running • Optimal recovery" else "Going to sleep late? Get ideal wake-up time",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (isSleeping) EmeraldSuccess.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant
        ) {
          Text(
            text = if (isSleeping) "RESTING" else "90m CYCLES",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (isSleeping) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }

      if (isSleeping) {
        // Active Sleep Mode View
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "Went to sleep:",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Text(
                text = sleepStartTime ?: "Just now",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Recommended Wake-Up:",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
              )
              Text(
                text = calculatedWakeUpTime ?: "08:30 AM",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
              )
            }

            Text(
              text = "💡 Waking up at the end of a 90-minute sleep cycle avoids grogginess even after a late night.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        Button(
          onClick = onWakeUp,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("wake_up_button"),
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
          )
        ) {
          Icon(Icons.Default.WbSunny, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("I'm Awake! Start Morning Routine", style = MaterialTheme.typography.labelLarge)
        }
      } else {
        // Sleep Cycle Selector & Start Mode
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = "Select Target Sleep Duration:",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            listOf(4 to "6.0h (4 cycles)", 5 to "7.5h (5 cycles)", 6 to "9.0h (6 cycles)").forEach { (cycles, label) ->
              val isSelected = selectedCycles == cycles
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surface,
                modifier = Modifier
                  .weight(1f)
                  .clickable { onSelectCycles(cycles) }
                  .testTag("sleep_cycle_chip_$cycles")
              ) {
                Column(
                  modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Text(
                    text = "${cycles * 1.5}h",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = if (isSelected) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurface
                  )
                  Text(
                    text = "$cycles cycles",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = if (isSelected) MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                  )
                }
              }
            }
          }

          // Live wake-up preview
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(
                  text = "If you sleep now:",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                  text = "Wake up at $wakeUpPreview",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = MaterialTheme.colorScheme.primary
                )
              }

              Button(
                onClick = { onStartSleep(selectedCycles) },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("start_sleep_button"),
                colors = ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.secondary
                )
              ) {
                Icon(Icons.Default.Bedtime, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Going to Sleep", style = MaterialTheme.typography.labelMedium)
              }
            }
          }

          if (lastSleepSummary != null) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = EmeraldSuccess.copy(alpha = 0.12f)
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.CheckCircle,
                  contentDescription = null,
                  tint = EmeraldSuccess,
                  modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = lastSleepSummary,
                  style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                  color = EmeraldSuccess
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MorningRoutineCard(
  steps: List<MorningRoutineStep>,
  onToggleStep: (String) -> Unit
) {
  val completedCount = steps.count { it.isCompleted }

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("morning_routine_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            modifier = Modifier.size(36.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.WbSunny,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
              )
            }
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = "Morning Kickstart Routine",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = "What to do in the morning",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        Surface(
          shape = RoundedCornerShape(8.dp),
          color = MaterialTheme.colorScheme.surfaceVariant
        ) {
          Text(
            text = "$completedCount/${steps.size} done",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (completedCount == steps.size) EmeraldSuccess else MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }

      steps.forEach { step ->
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onToggleStep(step.id) }
            .padding(vertical = 6.dp, horizontal = 4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(
            onClick = { onToggleStep(step.id) },
            modifier = Modifier.size(32.dp)
          ) {
            Icon(
              imageVector = if (step.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
              contentDescription = if (step.isCompleted) "Completed" else "Incomplete",
              tint = if (step.isCompleted) EmeraldSuccess else MaterialTheme.colorScheme.outline,
              modifier = Modifier.size(20.dp)
            )
          }

          Spacer(modifier = Modifier.width(8.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = step.title,
              style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (step.isCompleted) FontWeight.Normal else FontWeight.Medium,
                textDecoration = if (step.isCompleted) TextDecoration.LineThrough else TextDecoration.None
              ),
              color = if (step.isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = step.description,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun StudyRoutineCard() {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("study_routine_card")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
        modifier = Modifier.size(44.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Default.Timer,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(14.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Study Block: 19:00 - 20:00",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onPrimaryContainer
          )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = "Deep Focus: Data Structures & Algorithms (Scheduled right after evening workout)",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
        )
      }
    }
  }
}

@Composable
private fun HeaderSection(
  greeting: String,
  dateString: String,
  streakDays: Int
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = 8.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Column {
      Text(
        text = greeting,
        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = dateString,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    // Streak badge
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = MaterialTheme.colorScheme.tertiaryContainer,
      modifier = Modifier.testTag("streak_badge")
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Default.Whatshot,
          contentDescription = "Streak",
          tint = MaterialTheme.colorScheme.onTertiaryContainer,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "$streakDays Days",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onTertiaryContainer
        )
      }
    }
  }
}

@Composable
private fun DailyQuoteCard(
  quote: DailyQuote,
  onNextQuote: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("daily_quote_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = null,
            tint = PurpleAccent,
            modifier = Modifier.size(18.dp)
          )
          Text(
            text = "Daily Inspiration",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
          )
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = PurpleAccent.copy(alpha = 0.15f)
          ) {
            Text(
              text = quote.tag,
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
              color = PurpleAccent,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }

        IconButton(
          onClick = onNextQuote,
          modifier = Modifier
            .size(30.dp)
            .testTag("refresh_quote_button")
        ) {
          Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "Shuffle/Next Quote",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp)
          )
        }
      }

      Text(
        text = "\"${quote.text}\"",
        style = MaterialTheme.typography.bodyMedium.copy(
          fontStyle = FontStyle.Italic,
          lineHeight = 22.sp
        ),
        color = MaterialTheme.colorScheme.onSurface
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
      ) {
        Text(
          text = "— ${quote.author}",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.primary
        )
      }
    }
  }
}

@Composable
private fun TodayProgressCard(
  completionPercentage: Int,
  tasksCompleted: Int,
  applicableTasks: Int,
  totalTasks: Int,
  skippedTasks: Int
) {
  val animatedProgress by animateFloatAsState(
    targetValue = completionPercentage / 100f,
    label = "progress_anim"
  )

  Card(
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("today_progress_card")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = "Today's Progress",
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
          color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = if (skippedTasks > 0) "$tasksCompleted of $applicableTasks applicable tasks finished ($skippedTasks skipped)"
                 else "$tasksCompleted of $totalTasks tasks finished",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
        ) {
          Text(
            text = if (completionPercentage >= 80) "✨ Fantastic momentum!" else "🌱 Keep going, one step at a time",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
          )
        }
      }

      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(80.dp)
      ) {
        CircularProgressIndicator(
          progress = { 1f },
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.surfaceVariant,
          strokeWidth = 8.dp,
          strokeCap = StrokeCap.Round
        )
        CircularProgressIndicator(
          progress = { animatedProgress },
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.primary,
          strokeWidth = 8.dp,
          strokeCap = StrokeCap.Round
        )
        Text(
          text = "$completionPercentage%",
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onPrimaryContainer
        )
      }
    }
  }
}

@Composable
private fun SectionTitle(
  title: String,
  badge: String? = null
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
      color = MaterialTheme.colorScheme.onBackground
    )
    if (badge != null) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
      ) {
        Text(
          text = badge,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
      }
    }
  }
}

@Composable
private fun ScheduleTimelineCard(events: List<ScheduleEvent>) {
  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surface
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("schedule_timeline_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      events.forEachIndexed { index, event ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Left Time Column
          Column(
            modifier = Modifier.width(100.dp)
          ) {
            Text(
              text = event.timeRange.substringBefore(" - "),
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              color = if (event.isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = event.timeRange.substringAfter(" - "),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          // Indicator Node
          Box(
            modifier = Modifier
              .size(10.dp)
              .clip(CircleShape)
              .background(
                if (event.isCurrent) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outlineVariant
              )
          )

          Spacer(modifier = Modifier.width(12.dp))

          // Event Details
          Column(
            modifier = Modifier.weight(1f)
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = event.title,
                style = MaterialTheme.typography.bodyMedium.copy(
                  fontWeight = if (event.isCurrent) FontWeight.SemiBold else FontWeight.Normal
                ),
                color = MaterialTheme.colorScheme.onSurface
              )
              if (event.isCurrent) {
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = MaterialTheme.colorScheme.primaryContainer
                ) {
                  Text(
                    text = "NOW",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                  )
                }
              }
            }
            if (event.subtitle.isNotBlank()) {
              Text(
                text = event.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }

          // Category icon
          val icon = when (event.tag) {
            "Academics" -> Icons.Default.School
            "Fitness" -> Icons.Default.FitnessCenter
            "Study" -> Icons.Default.Timer
            "Habit" -> Icons.Default.MenuBook
            else -> Icons.Default.AutoAwesome
          }
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            modifier = Modifier.size(18.dp)
          )
        }

        if (index < events.size - 1) {
          Box(
            modifier = Modifier
              .padding(start = 104.dp)
              .height(1.dp)
              .fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceVariant)
          )
        }
      }
    }
  }
}

@Composable
private fun getCategoryColors(category: String): Pair<Color, Color> {
  return when (category) {
    "College" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
    "Study" -> Color(0xFFE0E7FF) to Color(0xFF3730A3)
    "Fitness" -> Color(0xFFFFEDD5) to Color(0xFF9A3412)
    "Reading" -> Color(0xFFCCFBF1) to Color(0xFF115E59)
    "Coding" -> Color(0xFFF3E8FF) to Color(0xFF6B21A8)
    "Personal" -> Color(0xFFFCE7F3) to Color(0xFF9D174D)
    else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
  }
}

@Composable
private fun TaskItemCard(
  task: TaskItem,
  onToggle: () -> Unit,
  onEdit: () -> Unit,
  onDelete: () -> Unit,
  onSkip: () -> Unit
) {
  val cardBg by animateColorAsState(
    targetValue = when (task.status) {
      TaskStatus.COMPLETED -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
      TaskStatus.SKIPPED -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f)
      TaskStatus.PENDING -> MaterialTheme.colorScheme.surface
    },
    label = "task_card_bg"
  )

  val (catBg, catText) = getCategoryColors(task.category)

  OutlinedCard(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.outlinedCardColors(containerColor = cardBg),
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onEdit() }
      .testTag("task_item_${task.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
      ) {
        // Checkbox button
        IconButton(
          onClick = onToggle,
          modifier = Modifier
            .size(36.dp)
            .testTag("task_checkbox_${task.id}")
        ) {
          Icon(
            imageVector = when (task.status) {
              TaskStatus.COMPLETED -> Icons.Default.CheckCircle
              TaskStatus.SKIPPED -> Icons.Default.RemoveCircleOutline
              TaskStatus.PENDING -> Icons.Default.RadioButtonUnchecked
            },
            contentDescription = when (task.status) {
              TaskStatus.COMPLETED -> "Mark Incomplete"
              TaskStatus.SKIPPED -> "Mark Completed"
              TaskStatus.PENDING -> "Mark Completed"
            },
            tint = when (task.status) {
              TaskStatus.COMPLETED -> EmeraldSuccess
              TaskStatus.SKIPPED -> MaterialTheme.colorScheme.outline
              TaskStatus.PENDING -> MaterialTheme.colorScheme.outline
            }
          )
        }

        Spacer(modifier = Modifier.width(6.dp))

        // Title and Description
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = task.title,
            style = MaterialTheme.typography.bodyLarge.copy(
              textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
              fontWeight = if (task.isCompleted) FontWeight.Normal else FontWeight.SemiBold
            ),
            color = when (task.status) {
              TaskStatus.COMPLETED -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
              TaskStatus.SKIPPED -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
              TaskStatus.PENDING -> MaterialTheme.colorScheme.onSurface
            }
          )

          if (task.description.isNotBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = task.description,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis
            )
          }
        }

        // Action Buttons (Skip, Edit, Delete)
        Row(
          horizontalArrangement = Arrangement.spacedBy(0.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Skip / Resume button
          IconButton(
            onClick = onSkip,
            modifier = Modifier
              .size(32.dp)
              .testTag("task_skip_button_${task.id}")
          ) {
            Icon(
              imageVector = if (task.isSkipped) Icons.Default.Check else Icons.Default.SkipNext,
              contentDescription = if (task.isSkipped) "Resume task" else "Skip task",
              tint = if (task.isSkipped) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp)
            )
          }

          // Edit button
          IconButton(
            onClick = onEdit,
            modifier = Modifier
              .size(32.dp)
              .testTag("task_edit_button_${task.id}")
          ) {
            Icon(
              imageVector = Icons.Default.Edit,
              contentDescription = "Edit task",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp)
            )
          }

          // Delete button
          IconButton(
            onClick = onDelete,
            modifier = Modifier
              .size(32.dp)
              .testTag("task_delete_button_${task.id}")
          ) {
            Icon(
              imageVector = Icons.Default.DeleteOutline,
              contentDescription = "Delete task",
              tint = MaterialTheme.colorScheme.error.copy(alpha = 0.8f),
              modifier = Modifier.size(18.dp)
            )
          }
        }
      }

      // Metadata Row (Category, Time, Status)
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 42.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Category Badge
        Surface(
          shape = RoundedCornerShape(6.dp),
          color = catBg
        ) {
          Text(
            text = task.category,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
            color = catText,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
          )
        }

        // Time Badge
        if (task.timeSlot != null) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(12.dp)
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = task.timeSlot,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        // Status Badge
        if (task.isSkipped) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
          ) {
            Text(
              text = "SKIPPED",
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        } else if (task.isCompleted) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = EmeraldSuccess.copy(alpha = 0.15f)
          ) {
            Text(
              text = "DONE",
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
              color = EmeraldSuccess,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun WaterProgressCard(
  currentLiters: Float,
  targetLiters: Float,
  onAddWater: (Float) -> Unit
) {
  val progress = (currentLiters / targetLiters).coerceIn(0f, 1f)
  val animatedProgress by animateFloatAsState(targetValue = progress, label = "water_progress")

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surface
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("water_progress_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Surface(
            shape = CircleShape,
            color = WaterBlue.copy(alpha = 0.15f),
            modifier = Modifier.size(40.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.LocalDrink,
                contentDescription = "Water Hydration",
                tint = WaterBlue,
                modifier = Modifier.size(22.dp)
              )
            }
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = "Daily Hydration",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = "$currentLiters L of $targetLiters L goal",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        // Quick +250ml & -250ml actions
        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
              .clickable { onAddWater(-0.25f) }
              .testTag("water_minus_button")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(Icons.Default.Remove, contentDescription = "Decrease water", modifier = Modifier.size(16.dp))
            }
          }

          Surface(
            shape = RoundedCornerShape(12.dp),
            color = WaterBlue.copy(alpha = 0.15f),
            modifier = Modifier
              .clickable { onAddWater(0.25f) }
              .testTag("water_add_button")
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(Icons.Default.Add, contentDescription = "Add water", tint = WaterBlue, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(2.dp))
              Text(
                text = "+250ml",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = WaterBlue
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      LinearProgressIndicator(
        progress = { animatedProgress },
        modifier = Modifier
          .fillMaxWidth()
          .height(10.dp)
          .clip(RoundedCornerShape(5.dp)),
        color = WaterBlue,
        trackColor = WaterBlue.copy(alpha = 0.15f),
        strokeCap = StrokeCap.Round
      )
    }
  }
}
