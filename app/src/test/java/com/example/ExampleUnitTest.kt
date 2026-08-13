package com.example

import com.example.model.TaskStatus
import com.example.viewmodel.AppViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun testTaskCreationAndCompletion() {
    val viewModel = AppViewModel()
    val initialTaskCount = viewModel.uiState.value.tasks.size

    // Create task
    viewModel.addNewTask(
      title = "DSA Practice",
      description = "Solve 2 LeetCode Medium problems",
      category = "Coding",
      timeSlot = "19:00 - 20:00",
      status = TaskStatus.PENDING
    )

    val updatedTasks = viewModel.uiState.value.tasks
    assertEquals(initialTaskCount + 1, updatedTasks.size)
    val newTask = updatedTasks.first { it.title == "DSA Practice" }
    assertEquals("Coding", newTask.category)
    assertEquals("Solve 2 LeetCode Medium problems", newTask.description)
    assertEquals(TaskStatus.PENDING, newTask.status)

    // Complete task
    viewModel.markTaskCompleted(newTask.id)
    val completedTask = viewModel.uiState.value.tasks.first { it.id == newTask.id }
    assertEquals(TaskStatus.COMPLETED, completedTask.status)
    assertTrue(completedTask.isCompleted)

    // Edit task
    viewModel.updateTask(completedTask.copy(title = "DSA Practice (Trees & Graphs)"))
    val editedTask = viewModel.uiState.value.tasks.first { it.id == newTask.id }
    assertEquals("DSA Practice (Trees & Graphs)", editedTask.title)

    // Skip task
    viewModel.markTaskSkipped(newTask.id)
    val skippedTask = viewModel.uiState.value.tasks.first { it.id == newTask.id }
    assertEquals(TaskStatus.SKIPPED, skippedTask.status)
    assertTrue(skippedTask.isSkipped)

    // Delete task
    viewModel.deleteTask(newTask.id)
    assertEquals(initialTaskCount, viewModel.uiState.value.tasks.size)
    assertNull(viewModel.uiState.value.tasks.find { it.id == newTask.id })
  }

  @Test
  fun testWaterMilestoneIncrementAndDecrement() {
    val viewModel = AppViewModel()
    val initialWater = viewModel.uiState.value.waterLiters

    viewModel.addWater(0.25f)
    assertEquals(initialWater + 0.25f, viewModel.uiState.value.waterLiters, 0.01f)

    viewModel.addWater(-0.25f)
    assertEquals(initialWater, viewModel.uiState.value.waterLiters, 0.01f)
  }

  @Test
  fun testDailyQuoteCycling() {
    val viewModel = AppViewModel()
    val firstQuote = viewModel.uiState.value.dailyQuote
    assertNotNull(firstQuote)
    assertTrue(firstQuote.text.isNotBlank())
    assertTrue(firstQuote.author.isNotBlank())

    viewModel.cycleNextQuote()
    val secondQuote = viewModel.uiState.value.dailyQuote
    assertNotNull(secondQuote)
  }
}
