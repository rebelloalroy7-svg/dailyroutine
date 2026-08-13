package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun AddRoutineDialog(
  onDismiss: () -> Unit,
  onAddRoutine: (title: String, timeSlot: String, days: List<String>, category: String) -> Unit
) {
  var title by remember { mutableStateOf("") }
  var timeSlot by remember { mutableStateOf("") }
  var category by remember { mutableStateOf("Study") }
  var repeatWeekly by remember { mutableStateOf(true) }

  val allDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
  val selectedDays = remember { mutableStateListOf("Mon", "Tue", "Wed", "Thu", "Fri") }

  val categories = listOf("College", "Fitness", "Study", "Coding", "Reading", "Health")

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text("Create Recurring Routine", style = MaterialTheme.typography.titleLarge)
        IconButton(onClick = onDismiss, modifier = Modifier.testTag("add_routine_close")) {
          Icon(Icons.Default.Close, contentDescription = "Close")
        }
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        OutlinedTextField(
          value = title,
          onValueChange = { title = it },
          label = { Text("Routine Name") },
          placeholder = { Text("e.g. Morning Workout or Coding Practice") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("routine_title_input")
        )

        OutlinedTextField(
          value = timeSlot,
          onValueChange = { timeSlot = it },
          label = { Text("Time Window") },
          placeholder = { Text("e.g. 07:30 - 08:30 or 19:00 - 20:00") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("routine_timeslot_input")
        )

        Text("Repeating Days", style = MaterialTheme.typography.labelLarge)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          allDays.forEach { day ->
            val isSelected = selectedDays.contains(day)
            FilterChip(
              selected = isSelected,
              onClick = {
                if (isSelected) selectedDays.remove(day) else selectedDays.add(day)
              },
              label = { Text(day, style = MaterialTheme.typography.labelSmall) },
              modifier = Modifier.testTag("routine_day_$day")
            )
          }
        }

        Text("Category", style = MaterialTheme.typography.labelLarge)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          categories.take(3).forEach { cat ->
            FilterChip(
              selected = category == cat,
              onClick = { category = cat },
              label = { Text(cat) },
              modifier = Modifier.testTag("routine_category_$cat")
            )
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text("Repeat Every Week", style = MaterialTheme.typography.bodyMedium)
          Switch(
            checked = repeatWeekly,
            onCheckedChange = { repeatWeekly = it },
            modifier = Modifier.testTag("repeat_weekly_switch")
          )
        }
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (title.isNotBlank()) {
            onAddRoutine(title.trim(), timeSlot.trim(), selectedDays.toList(), category)
          }
        },
        enabled = title.isNotBlank() && selectedDays.isNotEmpty(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.testTag("save_routine_button")
      ) {
        Icon(Icons.Default.Add, contentDescription = null)
        Spacer(modifier = Modifier.padding(start = 4.dp))
        Text("Save Routine")
      }
    },
    dismissButton = {
      OutlinedButton(onClick = onDismiss, shape = RoundedCornerShape(12.dp)) {
        Text("Cancel")
      }
    }
  )
}
