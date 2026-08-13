package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddGoalDialog(
  onDismiss: () -> Unit,
  onAddGoal: (title: String, category: String, target: Float, unit: String, deadline: String) -> Unit
) {
  var title by remember { mutableStateOf("") }
  var category by remember { mutableStateOf("Study") }
  var targetValueText by remember { mutableStateOf("20") }
  var unit by remember { mutableStateOf("hours") }
  var deadline by remember { mutableStateOf("This Month") }

  val categories = listOf("Study", "Reading", "Coding", "Fitness", "Habit")

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(24.dp),
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text("Create Milestone Goal", style = MaterialTheme.typography.titleLarge)
        IconButton(onClick = onDismiss, modifier = Modifier.testTag("add_goal_close")) {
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
          label = { Text("Goal Title") },
          placeholder = { Text("e.g. Study 20 hours this month") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("goal_title_input")
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          OutlinedTextField(
            value = targetValueText,
            onValueChange = { targetValueText = it },
            label = { Text("Target") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.weight(1f).testTag("goal_target_input")
          )
          OutlinedTextField(
            value = unit,
            onValueChange = { unit = it },
            label = { Text("Unit") },
            placeholder = { Text("e.g. hours/books") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.weight(1f).testTag("goal_unit_input")
          )
        }

        OutlinedTextField(
          value = deadline,
          onValueChange = { deadline = it },
          label = { Text("Timeframe / Deadline") },
          placeholder = { Text("e.g. Aug 31 or Weekly") },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("goal_deadline_input")
        )

        Text("Category", style = MaterialTheme.typography.labelLarge)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          categories.forEach { cat ->
            FilterChip(
              selected = category == cat,
              onClick = { category = cat },
              label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
              modifier = Modifier.testTag("goal_category_$cat")
            )
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = {
          val target = targetValueText.toFloatOrNull() ?: 10f
          if (title.isNotBlank()) {
            onAddGoal(title.trim(), category, target, unit.trim(), deadline.trim())
          }
        },
        enabled = title.isNotBlank() && targetValueText.isNotBlank(),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.testTag("save_goal_button")
      ) {
        Icon(Icons.Default.Add, contentDescription = null)
        Spacer(modifier = Modifier.padding(start = 4.dp))
        Text("Save Goal")
      }
    },
    dismissButton = {
      OutlinedButton(onClick = onDismiss, shape = RoundedCornerShape(12.dp)) {
        Text("Cancel")
      }
    }
  )
}
