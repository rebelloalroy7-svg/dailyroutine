package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.ChatMessage
import com.example.model.ConsistencyMetric
import com.example.model.DAILY_QUOTES
import com.example.model.DailyQuote
import com.example.model.DayHistory
import com.example.model.GoalItem
import com.example.model.MorningRoutineStep
import com.example.model.ProfileSubScreen
import com.example.model.RoutineItem
import com.example.model.ScheduleEvent
import com.example.model.ScreenTab
import com.example.model.SleepSession
import com.example.model.TASK_CATEGORIES
import com.example.model.TaskItem
import com.example.model.TaskStatus
import com.example.model.UserSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.util.UUID

data class UiState(
  val currentTab: ScreenTab = ScreenTab.HOME,
  val profileSubScreen: ProfileSubScreen = ProfileSubScreen.OVERVIEW,
  val userSettings: UserSettings = UserSettings(),
  val tasks: List<TaskItem> = emptyList(),
  val editingTask: TaskItem? = null,
  val scheduleEvents: List<ScheduleEvent> = emptyList(),
  val waterLiters: Float = 1.5f,
  val waterTargetLiters: Float = 2.0f,
  val currentStreak: Int = 7,
  val bestStreak: Int = 24,
  val calendarDays: List<DayHistory> = emptyList(),
  val selectedCalendarDay: DayHistory? = null,
  val routines: List<RoutineItem> = emptyList(),
  val selectedRoutineDay: String = "Mon",
  val goals: List<GoalItem> = emptyList(),
  val chatMessages: List<ChatMessage> = emptyList(),
  val isAiTyping: Boolean = false,
  val isQuickAddOpen: Boolean = false,
  val isAddRoutineOpen: Boolean = false,
  val isAddGoalOpen: Boolean = false,
  val sleepSession: SleepSession = SleepSession(),
  val morningSteps: List<MorningRoutineStep> = emptyList(),
  val dailyQuote: DailyQuote = DAILY_QUOTES[0]
)

class AppViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(UiState())
  val uiState: StateFlow<UiState> = _uiState.asStateFlow()

  init {
    loadInitialData()
  }

  private fun loadInitialData() {
    val initialTasks = listOf(
      TaskItem(
        id = "1",
        title = "College Lectures & Labs",
        description = "Attend Computer Science Hall lectures and submit lab worksheet",
        category = "College",
        timeSlot = "09:00 - 17:00",
        status = TaskStatus.COMPLETED
      ),
      TaskItem(
        id = "2",
        title = "Gym Workout & Cardio",
        description = "Upper body strength training and 20 mins cardio session",
        category = "Fitness",
        timeSlot = "17:30 - 18:30",
        status = TaskStatus.COMPLETED
      ),
      TaskItem(
        id = "3",
        title = "Data Structures Study",
        description = "Review graph algorithms and dynamic programming problem sets",
        category = "Study",
        timeSlot = "19:00 - 20:00",
        status = TaskStatus.COMPLETED
      ),
      TaskItem(
        id = "4",
        title = "Atomic Habits Reading",
        description = "Read chapter 4 and take key bullet notes",
        category = "Reading",
        timeSlot = "20:30 - 21:00",
        status = TaskStatus.COMPLETED
      ),
      TaskItem(
        id = "5",
        title = "Kotlin Compose Project",
        description = "Build clean task management system with edit and skip workflows",
        category = "Coding",
        timeSlot = "21:15 - 22:15",
        status = TaskStatus.PENDING
      )
    )

    val initialSchedule = listOf(
      ScheduleEvent(id = "s1", timeRange = "09:00 - 17:00", title = "College Lectures & Labs", subtitle = "Computer Science Hall", tag = "College"),
      ScheduleEvent(id = "s2", timeRange = "17:30 - 18:30", title = "Strength & Cardio Workout", subtitle = "Campus Fitness Center", tag = "Fitness"),
      ScheduleEvent(id = "s3", timeRange = "19:00 - 20:00", title = "Deep Focus Study Session", subtitle = "Algorithms & Systems", tag = "Study", isCurrent = true),
      ScheduleEvent(id = "s4", timeRange = "20:30 - 21:00", title = "Evening Book Reading", subtitle = "Chapter 4 - Atomic Habits", tag = "Reading")
    )

    val initialRoutines = listOf(
      // Morning Routine
      RoutineItem(id = "r_m1", title = "Morning Hydration (500ml)", timeSlot = "07:00 - 07:15", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"), isEnabled = true, category = "Personal"),
      RoutineItem(id = "r_m2", title = "Sunlight & Light Stretch", timeSlot = "07:15 - 07:30", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"), isEnabled = true, category = "Personal"),
      RoutineItem(id = "r_m3", title = "Review Daily Priorities", timeSlot = "07:45 - 08:00", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"), isEnabled = true, category = "Personal"),
      // Academics & College
      RoutineItem(id = "r1", title = "College Lectures & Labs", timeSlot = "09:00 - 17:00", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri"), isEnabled = true, category = "College"),
      // Fitness & Study
      RoutineItem(id = "r2", title = "Gym Workout & Cardio", timeSlot = "17:30 - 18:30", days = listOf("Mon", "Wed", "Fri"), isEnabled = true, category = "Fitness"),
      RoutineItem(id = "r3", title = "Deep Focus Study Session", timeSlot = "19:00 - 20:00", days = listOf("Mon", "Tue", "Thu", "Sat"), isEnabled = true, category = "Study"),
      RoutineItem(id = "r4", title = "Coding Practice & Projects", timeSlot = "20:00 - 21:00", days = listOf("Tue", "Thu", "Sat", "Sun"), isEnabled = true, category = "Coding"),
      // Bedtime & Sleep Routine
      RoutineItem(id = "r5", title = "Wind-down & Reading", timeSlot = "21:30 - 22:00", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"), isEnabled = true, category = "Reading"),
      RoutineItem(id = "r_s2", title = "Smart Sleep Mode", timeSlot = "22:30 - 06:30", days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"), isEnabled = true, category = "Personal")
    )

    val initialMorningSteps = listOf(
      MorningRoutineStep(id = "ms1", title = "Drink 500ml of Water", description = "Rehydrate your body and kickstart metabolism", isCompleted = true),
      MorningRoutineStep(id = "ms2", title = "5-Min Stretch & Natural Sunlight", description = "Sets your circadian rhythm and boosts alertness", isCompleted = true),
      MorningRoutineStep(id = "ms3", title = "Plan Top 3 Priorities for Today", description = "Focus on the most important academic or coding goals", isCompleted = false),
      MorningRoutineStep(id = "ms4", title = "Nutritious Breakfast & Prep", description = "Fuel energy for college lectures and study blocks", isCompleted = false)
    )

    val initialGoals = listOf(
      GoalItem(
        id = "g1",
        title = "Study 20 hours this month",
        category = "Study",
        currentProgress = 14.5f,
        targetValue = 20.0f,
        unit = "hours",
        deadline = "Aug 31",
        description = "Focused deep work on core algorithms"
      ),
      GoalItem(
        id = "g2",
        title = "Read 10 books",
        category = "Reading",
        currentProgress = 6.0f,
        targetValue = 10.0f,
        unit = "books",
        deadline = "Yearly Target",
        description = "Non-fiction, psychology, and technical literature"
      ),
      GoalItem(
        id = "g3",
        title = "Complete 15 coding sessions",
        category = "Coding",
        currentProgress = 11.0f,
        targetValue = 15.0f,
        unit = "sessions",
        deadline = "Aug 31",
        description = "Building clean Compose applications"
      ),
      GoalItem(
        id = "g4",
        title = "Exercise 4 times per week",
        category = "Fitness",
        currentProgress = 3.0f,
        targetValue = 4.0f,
        unit = "sessions",
        deadline = "This Week",
        description = "Strength training & endurance cardio"
      )
    )

    val initialChat = listOf(
      ChatMessage(
        id = "m1",
        message = "Hi Alex! 👋 I'm your productivity assistant. How can I assist you with your schedule or habits today?",
        isFromUser = false,
        timestamp = "08:30 AM",
        suggestedActions = listOf(
          "Create a balanced daily schedule",
          "Suggest an evening routine",
          "Analyze this week's progress",
          "Organize tomorrow's priorities"
        )
      ),
      ChatMessage(
        id = "m2",
        message = "Can you help optimize my evening schedule between college and bedtime?",
        isFromUser = true,
        timestamp = "08:32 AM"
      ),
      ChatMessage(
        id = "m3",
        message = "Certainly! Based on your 17:00 college finish, here is a calm, highly productive evening flow:\n\n• 17:30 - 18:30: Gym Workout (Decompress & recharge)\n• 19:00 - 20:00: Deep Focus Study (Algorithms)\n• 20:00 - 20:30: Dinner & Hydration check\n• 20:30 - 21:00: Mindful Reading (Atomic Habits)\n• 21:15 - 22:15: Passion Coding Project\n\nThis gives you clear breaks between cognitive tasks while keeping your streak alive! 🌟",
        isFromUser = false,
        timestamp = "08:32 AM"
      )
    )

    // Build realistic August 2026 Calendar (Aug 1 - Aug 31)
    val augustDays = (1..31).map { day ->
      val isToday = (day == 13)
      val isFuture = (day > 13)
      val (pct, completed, missed, water, habits) = when {
        isFuture -> {
          Tuple5(0, emptyList(), emptyList(), 0f, emptyList())
        }
        day == 13 -> {
          Tuple5(
            80,
            listOf("College Lectures & Labs", "Gym Workout & Cardio", "Data Structures Study", "Atomic Habits Reading"),
            listOf("Kotlin Compose Project"),
            1.5f,
            listOf("Morning Workout", "Hydration 1.5L", "30m Reading")
          )
        }
        day in listOf(1, 2, 4, 6, 8, 9, 11, 12) -> {
          Tuple5(
            100,
            listOf("College", "Gym", "Study Session", "Reading", "Coding"),
            emptyList(),
            2.0f,
            listOf("Morning Routine", "2L Water Target", "Daily Workout", "Reading")
          )
        }
        day in listOf(3, 7, 10) -> {
          Tuple5(
            60,
            listOf("College", "Study Session", "Hydration"),
            listOf("Gym Workout", "Coding"),
            1.5f,
            listOf("2L Water Target", "Study")
          )
        }
        else -> {
          Tuple5(
            85,
            listOf("College", "Gym", "Study Session", "Reading"),
            listOf("Coding"),
            1.75f,
            listOf("Daily Workout", "Reading", "Hydration")
          )
        }
      }

      val weekdays = listOf("Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri")
      val dayOfWeek = weekdays[(day - 1) % 7]

      DayHistory(
        dayOfMonth = day,
        dayOfWeekShort = dayOfWeek,
        fullDateString = "August $day, 2026",
        completionPercentage = pct,
        tasksCompleted = completed,
        tasksMissed = missed,
        waterLiters = water,
        targetWaterLiters = 2.0f,
        habitsCompleted = habits,
        isToday = isToday,
        isFuture = isFuture
      )
    }

    _uiState.update { current ->
      current.copy(
        tasks = initialTasks,
        scheduleEvents = initialSchedule,
        routines = initialRoutines,
        morningSteps = initialMorningSteps,
        goals = initialGoals,
        chatMessages = initialChat,
        calendarDays = augustDays,
        selectedCalendarDay = augustDays.firstOrNull { it.isToday } ?: augustDays.firstOrNull()
      )
    }
  }

  fun setTab(tab: ScreenTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun navigateProfileSubScreen(subScreen: ProfileSubScreen) {
    _uiState.update { it.copy(profileSubScreen = subScreen) }
  }

  // --- TASK MANAGEMENT SYSTEM ---

  /**
   * 1. Create a task with title, optional description, category, optional timeSlot, and status
   */
  fun addNewTask(
    title: String,
    description: String = "",
    category: String = "Other",
    timeSlot: String? = null,
    status: TaskStatus = TaskStatus.PENDING
  ) {
    val cleanCategory = if (category in TASK_CATEGORIES) category else "Other"
    val newTask = TaskItem(
      id = UUID.randomUUID().toString(),
      title = title.trim(),
      description = description.trim(),
      category = cleanCategory,
      timeSlot = timeSlot?.trim()?.ifBlank { null },
      status = status
    )
    _uiState.update { current ->
      val updatedTasks = current.tasks + newTask
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay,
        isQuickAddOpen = false,
        editingTask = null
      )
    }
  }

  /**
   * 2. Edit an existing task
   */
  fun updateTask(updated: TaskItem) {
    _uiState.update { current ->
      val cleanCategory = if (updated.category in TASK_CATEGORIES) updated.category else "Other"
      val sanitized = updated.copy(
        title = updated.title.trim(),
        description = updated.description.trim(),
        category = cleanCategory,
        timeSlot = updated.timeSlot?.trim()?.ifBlank { null }
      )
      val updatedTasks = current.tasks.map { if (it.id == sanitized.id) sanitized else it }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay,
        isQuickAddOpen = false,
        editingTask = null
      )
    }
  }

  /**
   * 3. Delete a task
   */
  fun deleteTask(taskId: String) {
    _uiState.update { current ->
      val updatedTasks = current.tasks.filter { it.id != taskId }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay,
        isQuickAddOpen = if (current.editingTask?.id == taskId) false else current.isQuickAddOpen,
        editingTask = if (current.editingTask?.id == taskId) null else current.editingTask
      )
    }
  }

  /**
   * 4. Mark a task as completed
   */
  fun markTaskCompleted(taskId: String) {
    _uiState.update { current ->
      val updatedTasks = current.tasks.map {
        if (it.id == taskId) it.copy(status = TaskStatus.COMPLETED) else it
      }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay
      )
    }
  }

  /**
   * 5. Mark a task as skipped
   */
  fun markTaskSkipped(taskId: String) {
    _uiState.update { current ->
      val updatedTasks = current.tasks.map {
        if (it.id == taskId) it.copy(status = TaskStatus.SKIPPED) else it
      }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay
      )
    }
  }

  /**
   * Mark a task as pending (reset)
   */
  fun markTaskPending(taskId: String) {
    _uiState.update { current ->
      val updatedTasks = current.tasks.map {
        if (it.id == taskId) it.copy(status = TaskStatus.PENDING) else it
      }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay
      )
    }
  }

  /**
   * Quick toggle task status: If completed -> pending, otherwise -> completed
   */
  fun toggleTask(taskId: String) {
    _uiState.update { current ->
      val updatedTasks = current.tasks.map { task ->
        if (task.id == taskId) {
          val nextStatus = if (task.status == TaskStatus.COMPLETED) TaskStatus.PENDING else TaskStatus.COMPLETED
          task.copy(status = nextStatus)
        } else task
      }
      val updatedDays = syncTodayCalendar(current.calendarDays, updatedTasks, current.waterLiters)
      current.copy(
        tasks = updatedTasks,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay
      )
    }
  }

  fun openCreateTaskDialog() {
    _uiState.update { it.copy(editingTask = null, isQuickAddOpen = true) }
  }

  fun openEditTaskDialog(task: TaskItem) {
    _uiState.update { it.copy(editingTask = task, isQuickAddOpen = true) }
  }

  fun closeTaskDialog() {
    _uiState.update { it.copy(editingTask = null, isQuickAddOpen = false) }
  }

  private fun syncTodayCalendar(
    days: List<DayHistory>,
    tasks: List<TaskItem>,
    water: Float
  ): List<DayHistory> {
    val applicable = tasks.filter { !it.isSkipped }
    val pct = if (applicable.isEmpty()) {
      if (tasks.isNotEmpty() && tasks.all { it.isSkipped }) 100 else 0
    } else {
      ((applicable.count { it.isCompleted }.toFloat() / applicable.size.toFloat()) * 100).toInt()
    }

    val completedTitles = tasks.filter { it.isCompleted }.map { it.title }
    val missedTitles = tasks.filter { it.status == TaskStatus.PENDING }.map { it.title }

    return days.map { day ->
      if (day.isToday) {
        day.copy(
          completionPercentage = pct,
          tasksCompleted = completedTitles,
          tasksMissed = missedTitles,
          waterLiters = water
        )
      } else day
    }
  }

  fun toggleMorningStep(stepId: String) {
    _uiState.update { current ->
      val updated = current.morningSteps.map {
        if (it.id == stepId) it.copy(isCompleted = !it.isCompleted) else it
      }
      current.copy(morningSteps = updated)
    }
  }

  fun calculateWakeUpPreview(cycles: Int = 5): String {
    val now = LocalTime.now()
    // 15 mins to fall asleep + 90 mins per cycle
    val totalMinutes = 15L + (cycles * 90L)
    val wakeTime = now.plusMinutes(totalMinutes)
    val hour = wakeTime.hour
    val minute = wakeTime.minute
    val period = if (hour < 12) "AM" else "PM"
    val displayHour = when {
      hour == 0 -> 12
      hour > 12 -> hour - 12
      else -> hour
    }
    return String.format("%02d:%02d %s", displayHour, minute, period)
  }

  fun startSleepMode(cycles: Int = 5) {
    val now = LocalTime.now()
    val startHour = now.hour
    val startMin = now.minute
    val startPeriod = if (startHour < 12) "AM" else "PM"
    val startDisplayHour = when {
      startHour == 0 -> 12
      startHour > 12 -> startHour - 12
      else -> startHour
    }
    val startTimeStr = String.format("%02d:%02d %s", startDisplayHour, startMin, startPeriod)
    val wakeTimeStr = calculateWakeUpPreview(cycles)
    val targetHours = (cycles * 1.5f)

    _uiState.update { current ->
      current.copy(
        sleepSession = SleepSession(
          isSleeping = true,
          sleepStartTime = startTimeStr,
          targetSleepHours = targetHours,
          sleepCycleCount = cycles,
          calculatedWakeUpTime = wakeTimeStr,
          lastSleepSummary = null
        )
      )
    }
  }

  fun setSleepCycles(cycles: Int) {
    _uiState.update { current ->
      val wakeTimeStr = calculateWakeUpPreview(cycles)
      val targetHours = (cycles * 1.5f)
      current.copy(
        sleepSession = current.sleepSession.copy(
          sleepCycleCount = cycles,
          targetSleepHours = targetHours,
          calculatedWakeUpTime = wakeTimeStr
        )
      )
    }
  }

  fun wakeUpAndEndSleep() {
    _uiState.update { current ->
      val summary = if (current.sleepSession.sleepStartTime != null) {
        "Rest complete (Went to sleep at ${current.sleepSession.sleepStartTime} • Optimal ${current.sleepSession.sleepCycleCount} cycles)"
      } else "Refreshed and ready for a productive day!"

      current.copy(
        sleepSession = current.sleepSession.copy(
          isSleeping = false,
          lastSleepSummary = summary
        )
      )
    }
  }

  fun addWater(amountLiters: Float) {
    _uiState.update { current ->
      val newAmount = (current.waterLiters + amountLiters).coerceIn(0f, 4.0f)
      val rounded = Math.round(newAmount * 100f) / 100f
      val updatedDays = syncTodayCalendar(current.calendarDays, current.tasks, rounded)
      current.copy(
        waterLiters = rounded,
        calendarDays = updatedDays,
        selectedCalendarDay = updatedDays.firstOrNull { it.isToday } ?: current.selectedCalendarDay
      )
    }
  }

  fun selectCalendarDay(day: DayHistory) {
    _uiState.update { it.copy(selectedCalendarDay = day) }
  }

  fun selectRoutineDay(dayOfWeek: String) {
    _uiState.update { it.copy(selectedRoutineDay = dayOfWeek) }
  }

  fun toggleRoutine(routineId: String) {
    _uiState.update { current ->
      val updated = current.routines.map {
        if (it.id == routineId) it.copy(isEnabled = !it.isEnabled) else it
      }
      current.copy(routines = updated)
    }
  }

  fun addNewRoutine(title: String, timeSlot: String, days: List<String>, category: String) {
    val newRoutine = RoutineItem(
      id = UUID.randomUUID().toString(),
      title = title,
      timeSlot = timeSlot.ifBlank { "Flexible" },
      days = if (days.isEmpty()) listOf("Mon", "Tue", "Wed", "Thu", "Fri") else days,
      isEnabled = true,
      category = category.ifBlank { "Routine" }
    )
    _uiState.update { current ->
      current.copy(
        routines = current.routines + newRoutine,
        isAddRoutineOpen = false
      )
    }
  }

  fun addNewGoal(title: String, category: String, target: Float, unit: String, deadline: String) {
    val newGoal = GoalItem(
      id = UUID.randomUUID().toString(),
      title = title,
      category = category.ifBlank { "Personal" },
      currentProgress = 0f,
      targetValue = if (target > 0) target else 10f,
      unit = unit.ifBlank { "times" },
      deadline = deadline.ifBlank { "End of Month" }
    )
    _uiState.update { current ->
      current.copy(
        goals = current.goals + newGoal,
        isAddGoalOpen = false
      )
    }
  }

  fun updateGoalProgress(goalId: String, delta: Float) {
    _uiState.update { current ->
      val updatedGoals = current.goals.map { goal ->
        if (goal.id == goalId) {
          val newProgress = (goal.currentProgress + delta).coerceIn(0f, goal.targetValue * 2f)
          goal.copy(currentProgress = Math.round(newProgress * 10f) / 10f)
        } else goal
      }
      current.copy(goals = updatedGoals)
    }
  }

  fun sendChatMessage(text: String) {
    if (text.isBlank()) return
    val userMsg = ChatMessage(
      id = UUID.randomUUID().toString(),
      message = text.trim(),
      isFromUser = true,
      timestamp = "Just now"
    )

    _uiState.update { current ->
      current.copy(
        chatMessages = current.chatMessages + userMsg,
        isAiTyping = true
      )
    }

    viewModelScope.launch {
      kotlinx.coroutines.delay(1000)
      val reply = generateAiReply(text)
      _uiState.update { current ->
        current.copy(
          chatMessages = current.chatMessages + reply,
          isAiTyping = false
        )
      }
    }
  }

  private fun generateAiReply(prompt: String): ChatMessage {
    val lower = prompt.lowercase()
    val replyText = when {
      lower.contains("schedule") -> {
        "Here is a recommended balanced daily flow tailored for you:\n\n• 07:30 - Morning Hydration & Light Stretching\n• 09:00 - 17:00 - College Lectures & Labs\n• 17:30 - 18:30 - Fitness Workout Session\n• 19:00 - 20:00 - Deep Focus Study Block\n• 20:30 - 21:00 - Relaxing Reading Session\n\nWould you like me to add these directly to your routines?"
      }
      lower.contains("progress") || lower.contains("analyze") -> {
        "📊 Progress Analysis for August:\n\n• Overall Consistency: 88% (Excellent!)\n• Current Streak: 7 Days 🔥\n• Top Strength: Study sessions completed 92% of scheduled days.\n• Growth Opportunity: Weekend hydration consistency dips slightly to 1.4L.\n\nKeep going, Alex! You're on track to hit your 20h monthly study goal."
      }
      lower.contains("routine") || lower.contains("evening") -> {
        "🌙 Restful Evening Routine Suggestion:\n\n1. 20:30 - Digital wind-down (screen dim)\n2. 20:45 - 250ml herbal tea or water\n3. 21:00 - 30 mins book reading\n4. 21:40 - 5 mins tomorrow planning\n5. 22:00 - Lights out for 8 hours sleep"
      }
      lower.contains("task") || lower.contains("priorit") -> {
        "⚡ Recommended Priority Order for Today:\n\n1. Complete Kotlin Compose Project (Highest impact)\n2. Hit 2.0L Hydration target (Currently 1.5L)\n3. Review lecture notes for tomorrow\n\nTake it one step at a time!"
      }
      else -> {
        "That sounds like a great plan! When organizing your day, remember to balance intense focus blocks with genuine decompression moments. Is there a specific routine or goal you'd like to adjust?"
      }
    }

    return ChatMessage(
      id = UUID.randomUUID().toString(),
      message = replyText,
      isFromUser = false,
      timestamp = "Just now"
    )
  }

  fun updateSettings(newSettings: UserSettings) {
    _uiState.update { it.copy(userSettings = newSettings) }
  }

  fun setQuickAddOpen(open: Boolean) {
    _uiState.update { it.copy(isQuickAddOpen = open, editingTask = if (!open) null else it.editingTask) }
  }

  fun setAddRoutineOpen(open: Boolean) {
    _uiState.update { it.copy(isAddRoutineOpen = open) }
  }

  fun setAddGoalOpen(open: Boolean) {
    _uiState.update { it.copy(isAddGoalOpen = open) }
  }

  fun cycleNextQuote() {
    val currentIndex = DAILY_QUOTES.indexOfFirst { it.id == _uiState.value.dailyQuote.id }
    val nextIndex = if (currentIndex >= 0) (currentIndex + 1) % DAILY_QUOTES.size else 0
    _uiState.update { it.copy(dailyQuote = DAILY_QUOTES[nextIndex]) }
  }

  fun getGreeting(): String {
    val hour = LocalTime.now().hour
    return when (hour) {
      in 5..11 -> "Good Morning 👋"
      in 12..16 -> "Good Afternoon ☀️"
      in 17..21 -> "Good Evening 🌙"
      else -> "Good Night 🌌"
    }
  }

  /**
   * Progress calculated dynamically based on completed applicable tasks.
   * Skipped tasks are excluded from applicable tasks.
   */
  val todayOverallCompletion: Int
    get() {
      val t = _uiState.value.tasks
      val applicable = t.filter { !it.isSkipped }
      if (applicable.isEmpty()) {
        return if (t.isNotEmpty() && t.all { it.isSkipped }) 100 else 0
      }
      val completed = applicable.count { it.isCompleted }
      return ((completed.toFloat() / applicable.size.toFloat()) * 100).toInt()
    }

  val todayApplicableCount: Int
    get() = _uiState.value.tasks.count { !it.isSkipped }

  val todayCompletedCount: Int
    get() = _uiState.value.tasks.count { it.isCompleted }

  val todaySkippedCount: Int
    get() = _uiState.value.tasks.count { it.isSkipped }
}

private data class Tuple5<A, B, C, D, E>(
  val first: A,
  val second: B,
  val third: C,
  val fourth: D,
  val fifth: E
)
