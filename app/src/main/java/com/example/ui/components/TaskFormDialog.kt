package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TASK_CATEGORIES
import com.example.model.TaskItem
import com.example.model.TaskStatus

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TaskFormDialog(
  initialTask: TaskItem? = null,
  onDismiss: () -> Unit,
  onSaveTask: (title: String, description: String, category: String, timeSlot: String?, status: TaskStatus) -> Unit,
  onDeleteTask: ((String) -> Unit)? = null
) {
  val isEditing = initialTask != null

  var taskTitle by remember { mutableStateOf(initialTask?.title ?: "") }
  var taskDescription by remember { mutableStateOf(initialTask?.description ?: "") }
  var timeSlot by remember { mutableStateOf(initialTask?.timeSlot ?: "") }
  var selectedCategory by remember { mutableStateOf(initialTask?.category ?: "College") }
  var selectedStatus by remember { mutableStateOf(initialTask?.status ?: TaskStatus.PENDING) }

  val scrollState = rememberScrollState()

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = if (isEditing) "Edit Task" else "Create Task",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
          )
          Text(
            text = if (isEditing) "Update details, time, or status" else "Add task to today's schedule",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.testTag("quick_add_close")
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close dialog"
          )
        }
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(scrollState)
          .padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        // Task Title (Required)
        OutlinedTextField(
          value = taskTitle,
          onValueChange = { taskTitle = it },
          label = { Text("Task Title *") },
          placeholder = { Text("e.g. Algorithms assignment") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("task_title_input")
        )

        // Description (Optional)
        OutlinedTextField(
          value = taskDescription,
          onValueChange = { taskDescription = it },
          label = { Text("Description (optional)") },
          placeholder = { Text("Add key steps, room numbers, or notes...") },
          maxLines = 3,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("task_description_input")
        )

        // Task Time (Optional)
        OutlinedTextField(
          value = timeSlot,
          onValueChange = { timeSlot = it },
          label = { Text("Time or Time Slot (optional)") },
          placeholder = { Text("e.g. 14:00 - 15:30 or 08:30 AM") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("task_timeslot_input")
        )

        // Quick time suggestions
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          listOf("09:00 - 17:00", "17:30 - 18:30", "19:00 - 20:00", "20:30 - 21:00").forEach { preset ->
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = if (timeSlot == preset) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
              modifier = Modifier.weight(1f)
            ) {
              TextButton(
                onClick = { timeSlot = preset },
                contentPadding = androidx.compose.foundation.layout.PaddingValues(2.dp),
                modifier = Modifier.fillMaxWidth()
              ) {
                Text(
                  text = preset.substringBefore(" - "),
                  style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                  color = if (timeSlot == preset) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }
        }

        // Category Selection
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "Category",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
          )

          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            TASK_CATEGORIES.forEach { cat ->
              FilterChip(
                selected = selectedCategory == cat,
                onClick = { selectedCategory = cat },
                label = { Text(cat) },
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                modifier = Modifier.testTag("category_chip_$cat")
              )
            }
          }
        }

        // Status Selection (Only if editing or explicitly set)
        if (isEditing) {
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
              text = "Status",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              TaskStatus.entries.forEach { status ->
                val isSelected = selectedStatus == status
                FilterChip(
                  selected = isSelected,
                  onClick = { selectedStatus = status },
                  label = {
                    Text(
                      when (status) {
                        TaskStatus.PENDING -> "Pending"
                        TaskStatus.COMPLETED -> "Completed"
                        TaskStatus.SKIPPED -> "Skipped"
                      }
                    )
                  },
                  modifier = Modifier
                    .weight(1f)
                    .testTag("status_chip_${status.name.lowercase()}")
                )
              }
            }
          }
        }
      }
    },
    confirmButton = {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (isEditing && onDeleteTask != null && initialTask != null) {
          TextButton(
            onClick = {
              onDeleteTask(initialTask.id)
              onDismiss()
            },
            colors = ButtonDefaults.textButtonColors(
              contentColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.testTag("task_delete_button")
          ) {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Delete Task", modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("Delete")
          }
        }

        Button(
          onClick = {
            if (taskTitle.isNotBlank()) {
              onSaveTask(
                taskTitle.trim(),
                taskDescription.trim(),
                selectedCategory,
                timeSlot.trim().ifBlank { null },
                selectedStatus
              )
            }
          },
          enabled = taskTitle.isNotBlank(),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.testTag("task_submit_button")
        ) {
          Icon(if (isEditing) Icons.Default.Save else Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(if (isEditing) "Save Changes" else "Add Task")
        }
      }
    },
    dismissButton = {
      OutlinedButton(
        onClick = onDismiss,
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("Cancel")
      }
    }
  )
}

// Backward compatibility alias
@Composable
fun QuickAddDialog(
  onDismiss: () -> Unit,
  onAddTask: (title: String, category: String, timeSlot: String?) -> Unit
) {
  TaskFormDialog(
    initialTask = null,
    onDismiss = onDismiss,
    onSaveTask = { title, desc, cat, time, status ->
      onAddTask(title, cat, time)
    }
  )
}
