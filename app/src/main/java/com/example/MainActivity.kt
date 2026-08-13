package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.model.ProfileSubScreen
import com.example.model.ScreenTab
import com.example.ui.components.AddGoalDialog
import com.example.ui.components.AddRoutineDialog
import com.example.ui.components.AppBottomNavBar
import com.example.ui.components.TaskFormDialog
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.CalendarScreen
import com.example.ui.screens.GoalsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.RoutinesScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
  private val viewModel: AppViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val uiState by viewModel.uiState.collectAsState()

      val isDark = when (uiState.userSettings.selectedTheme) {
        "Dark" -> true
        "Light" -> false
        else -> isSystemInDarkTheme()
      }

      MyApplicationTheme(darkTheme = isDark) {
        MainAppContent(
          viewModel = viewModel
        )
      }
    }
  }
}

@Composable
fun MainAppContent(
  viewModel: AppViewModel
) {
  val uiState by viewModel.uiState.collectAsState()

  // Handle system back button smoothly
  BackHandler(enabled = true) {
    if (uiState.currentTab == ScreenTab.PROFILE && uiState.profileSubScreen != ProfileSubScreen.OVERVIEW) {
      viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW)
    } else if (uiState.currentTab != ScreenTab.HOME) {
      viewModel.setTab(ScreenTab.HOME)
    }
  }

  val isRootScreen = uiState.currentTab != ScreenTab.PROFILE || uiState.profileSubScreen == ProfileSubScreen.OVERVIEW

  Scaffold(
    bottomBar = {
      if (isRootScreen) {
        AppBottomNavBar(
          currentTab = uiState.currentTab,
          onTabSelected = { tab ->
            if (tab == ScreenTab.PROFILE) {
              viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW)
            }
            viewModel.setTab(tab)
          }
        )
      }
    },
    modifier = Modifier.fillMaxSize()
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      AnimatedContent(
        targetState = Pair(uiState.currentTab, uiState.profileSubScreen),
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "screen_transition"
      ) { (tab, subScreen) ->
        when (tab) {
          ScreenTab.HOME -> {
            HomeScreen(
              uiState = uiState,
              greeting = viewModel.getGreeting(),
              overallCompletion = viewModel.todayOverallCompletion,
              wakeUpPreview = viewModel.calculateWakeUpPreview(uiState.sleepSession.sleepCycleCount),
              onToggleTask = { viewModel.toggleTask(it) },
              onEditTask = { viewModel.openEditTaskDialog(it) },
              onDeleteTask = { viewModel.deleteTask(it) },
              onSkipTask = { viewModel.markTaskSkipped(it) },
              onAddWater = { viewModel.addWater(it) },
              onOpenQuickAdd = { viewModel.setQuickAddOpen(true) },
              onStartSleep = { viewModel.startSleepMode(it) },
              onWakeUp = { viewModel.wakeUpAndEndSleep() },
              onSelectSleepCycles = { viewModel.setSleepCycles(it) },
              onToggleMorningStep = { viewModel.toggleMorningStep(it) },
              onNextQuote = { viewModel.cycleNextQuote() }
            )
          }
          ScreenTab.CALENDAR -> {
            CalendarScreen(
              uiState = uiState,
              onSelectDay = { viewModel.selectCalendarDay(it) }
            )
          }
          ScreenTab.PROGRESS -> {
            ProgressScreen(
              uiState = uiState
            )
          }
          ScreenTab.PROFILE -> {
            when (subScreen) {
              ProfileSubScreen.OVERVIEW -> {
                ProfileScreen(
                  uiState = uiState,
                  onNavigateSubScreen = { viewModel.navigateProfileSubScreen(it) }
                )
              }
              ProfileSubScreen.ROUTINES -> {
                RoutinesScreen(
                  uiState = uiState,
                  onBack = { viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW) },
                  onSelectDay = { viewModel.selectRoutineDay(it) },
                  onToggleRoutine = { viewModel.toggleRoutine(it) },
                  onOpenAddRoutine = { viewModel.setAddRoutineOpen(true) }
                )
              }
              ProfileSubScreen.GOALS -> {
                GoalsScreen(
                  uiState = uiState,
                  onBack = { viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW) },
                  onUpdateGoalProgress = { id, delta -> viewModel.updateGoalProgress(id, delta) },
                  onOpenAddGoal = { viewModel.setAddGoalOpen(true) }
                )
              }
              ProfileSubScreen.AI_ASSISTANT -> {
                AiAssistantScreen(
                  uiState = uiState,
                  onBack = { viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW) },
                  onSendMessage = { viewModel.sendChatMessage(it) }
                )
              }
              ProfileSubScreen.SETTINGS -> {
                SettingsScreen(
                  uiState = uiState,
                  onBack = { viewModel.navigateProfileSubScreen(ProfileSubScreen.OVERVIEW) },
                  onUpdateSettings = { viewModel.updateSettings(it) }
                )
              }
            }
          }
        }
      }
    }
  }

  // Modals / Dialogs
  if (uiState.isQuickAddOpen) {
    TaskFormDialog(
      initialTask = uiState.editingTask,
      onDismiss = { viewModel.closeTaskDialog() },
      onSaveTask = { title, description, category, timeSlot, status ->
        val currentEdit = uiState.editingTask
        if (currentEdit != null) {
          viewModel.updateTask(
            currentEdit.copy(
              title = title,
              description = description,
              category = category,
              timeSlot = timeSlot,
              status = status
            )
          )
        } else {
          viewModel.addNewTask(
            title = title,
            description = description,
            category = category,
            timeSlot = timeSlot,
            status = status
          )
        }
      },
      onDeleteTask = { taskId ->
        viewModel.deleteTask(taskId)
      }
    )
  }

  if (uiState.isAddRoutineOpen) {
    AddRoutineDialog(
      onDismiss = { viewModel.setAddRoutineOpen(false) },
      onAddRoutine = { title, timeSlot, days, category ->
        viewModel.addNewRoutine(title, timeSlot, days, category)
      }
    )
  }

  if (uiState.isAddGoalOpen) {
    AddGoalDialog(
      onDismiss = { viewModel.setAddGoalOpen(false) },
      onAddGoal = { title, category, target, unit, deadline ->
        viewModel.addNewGoal(title, category, target, unit, deadline)
      }
    )
  }
}
