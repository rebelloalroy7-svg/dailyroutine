package com.example.model

enum class ScreenTab(val title: String) {
  HOME("Home"),
  CALENDAR("Calendar"),
  PROGRESS("Progress"),
  PROFILE("Profile")
}

enum class ProfileSubScreen(val title: String) {
  OVERVIEW("Profile"),
  ROUTINES("Routines"),
  GOALS("Goals"),
  AI_ASSISTANT("AI Assistant"),
  SETTINGS("Settings")
}

enum class TaskStatus {
  PENDING,
  COMPLETED,
  SKIPPED
}

val TASK_CATEGORIES = listOf(
  "College",
  "Study",
  "Fitness",
  "Reading",
  "Coding",
  "Personal",
  "Other"
)

data class TaskItem(
  val id: String,
  val title: String,
  val description: String = "",
  val category: String = "Other",
  val timeSlot: String? = null,
  val status: TaskStatus = TaskStatus.PENDING
) {
  val isCompleted: Boolean get() = status == TaskStatus.COMPLETED
  val isSkipped: Boolean get() = status == TaskStatus.SKIPPED
}

data class ScheduleEvent(
  val id: String,
  val timeRange: String,
  val title: String,
  val subtitle: String = "",
  val tag: String = "Schedule",
  val isCurrent: Boolean = false
)

data class DayHistory(
  val dayOfMonth: Int,
  val dayOfWeekShort: String,
  val fullDateString: String,
  val completionPercentage: Int,
  val tasksCompleted: List<String>,
  val tasksMissed: List<String>,
  val waterLiters: Float,
  val targetWaterLiters: Float = 2.0f,
  val habitsCompleted: List<String>,
  val isToday: Boolean = false,
  val isFuture: Boolean = false
)

data class SleepSession(
  val isSleeping: Boolean = false,
  val sleepStartTime: String? = null,
  val targetSleepHours: Float = 7.5f,
  val sleepCycleCount: Int = 5,
  val calculatedWakeUpTime: String? = null,
  val lastSleepSummary: String? = null
)

data class MorningRoutineStep(
  val id: String,
  val title: String,
  val description: String,
  val isCompleted: Boolean = false
)

data class RoutineItem(
  val id: String,
  val title: String,
  val timeSlot: String,
  val days: List<String>, // e.g. ["Mon", "Wed", "Fri"]
  val isEnabled: Boolean = true,
  val category: String = "Productivity"
)

data class GoalItem(
  val id: String,
  val title: String,
  val category: String,
  val currentProgress: Float,
  val targetValue: Float,
  val unit: String,
  val deadline: String = "Monthly",
  val description: String = ""
)

data class ChatMessage(
  val id: String,
  val message: String,
  val isFromUser: Boolean,
  val timestamp: String,
  val suggestedActions: List<String> = emptyList()
)

data class ConsistencyMetric(
  val title: String,
  val percentage: Int,
  val category: String,
  val streakDays: Int
)

data class DailyQuote(
  val id: String,
  val text: String,
  val author: String,
  val tag: String = "Consistency"
)

val DAILY_QUOTES = listOf(
  DailyQuote("q1", "We are what we repeatedly do. Excellence, then, is not an act, but a habit.", "Will Durant", "Habit"),
  DailyQuote("q2", "You do not rise to the level of your goals. You fall to the level of your systems.", "James Clear", "Systems"),
  DailyQuote("q3", "The secret of getting ahead is getting started. Break complex tasks into small bite-sized pieces.", "Mark Twain", "Action"),
  DailyQuote("q4", "Small disciplines repeated with consistency every single day lead to massive achievements over time.", "John C. Maxwell", "Consistency"),
  DailyQuote("q5", "Deep focus is the superpower of the 21st century. Guard your study hours fiercely.", "Cal Newport", "Deep Work"),
  DailyQuote("q6", "Continuous improvement every day is better than delayed perfection.", "Mark Twain", "Growth"),
  DailyQuote("q7", "It is not that we have a short time to live, but that we waste a lot of it.", "Seneca", "Mindset"),
  DailyQuote("q8", "Long-term consistency always trumps short-term intensity.", "Bruce Lee", "Discipline"),
  DailyQuote("q9", "Every small action you take today is a vote for the person you want to become tomorrow.", "James Clear", "Identity"),
  DailyQuote("q10", "Success isn't always about greatness. It's about consistency. Consistent hard work leads to success.", "Dwayne Johnson", "Focus")
)

data class UserSettings(
  val name: String = "Alex Morgan",
  val email: String = "alex.morgan@university.edu",
  val bio: String = "Computer Science Student & Daily Builder",
  val selectedTheme: String = "System", // "System", "Light", "Dark"
  val dailyTaskTarget: Int = 5,
  val focusHoursTarget: Float = 4.0f,
  val dailyWaterTargetLiters: Float = 2.0f,
  val defaultCollegeSchedule: String = "09:00 - 17:00 (Mon-Fri)",
  val morningBriefingEnabled: Boolean = true,
  val bedtimeReviewEnabled: Boolean = true,
  val hydrationRemindersEnabled: Boolean = true
)
