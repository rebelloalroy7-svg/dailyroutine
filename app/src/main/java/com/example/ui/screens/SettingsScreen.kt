package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import com.example.model.UserSettings
import com.example.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
  uiState: UiState,
  onBack: () -> Unit,
  onUpdateSettings: (UserSettings) -> Unit,
  modifier: Modifier = Modifier
) {
  var showExportDialog by remember { mutableStateOf(false) }
  var showResetDialog by remember { mutableStateOf(false) }
  var editProfileDialog by remember { mutableStateOf(false) }

  var tempName by remember { mutableStateOf(uiState.userSettings.name) }
  var tempBio by remember { mutableStateOf(uiState.userSettings.bio) }
  var tempEmail by remember { mutableStateOf(uiState.userSettings.email) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "Settings & Preferences",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_button")) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.surface
        )
      )
    },
    modifier = modifier
  ) { padding ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(padding)
        .testTag("settings_screen_content"),
      contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 60.dp),
      verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
      // 1. PROFILE SECTION
      item {
        SettingsSectionHeader(title = "Profile")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth().clickable { editProfileDialog = true }
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(text = uiState.userSettings.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
              Text(text = uiState.userSettings.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = "Edit Profile", tint = MaterialTheme.colorScheme.onSurfaceVariant)
          }
        }
      }

      // 2. APPEARANCE (THEME)
      item {
        SettingsSectionHeader(title = "Appearance")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.Palette, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
              Spacer(modifier = Modifier.width(12.dp))
              Text(text = "App Theme Mode", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
              listOf("System", "Light", "Dark").forEach { themeMode ->
                FilterChip(
                  selected = uiState.userSettings.selectedTheme == themeMode,
                  onClick = { onUpdateSettings(uiState.userSettings.copy(selectedTheme = themeMode)) },
                  label = { Text(themeMode) },
                  modifier = Modifier.testTag("theme_chip_$themeMode")
                )
              }
            }
          }
        }
      }

      // 3. DAILY TARGETS
      item {
        SettingsSectionHeader(title = "Daily Targets")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SettingRowWithSubtext(
              title = "Daily Task Target",
              subtitle = "${uiState.userSettings.dailyTaskTarget} core tasks per day",
              trailing = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                  listOf(4, 5, 6, 8).forEach { count ->
                    FilterChip(
                      selected = uiState.userSettings.dailyTaskTarget == count,
                      onClick = { onUpdateSettings(uiState.userSettings.copy(dailyTaskTarget = count)) },
                      label = { Text("$count") }
                    )
                  }
                }
              }
            )

            SettingRowWithSubtext(
              title = "Focus Hours Goal",
              subtitle = "${uiState.userSettings.focusHoursTarget} hours / day",
              trailing = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                  listOf(2.0f, 3.0f, 4.0f, 6.0f).forEach { hours ->
                    FilterChip(
                      selected = uiState.userSettings.focusHoursTarget == hours,
                      onClick = { onUpdateSettings(uiState.userSettings.copy(focusHoursTarget = hours)) },
                      label = { Text("${hours.toInt()}h") }
                    )
                  }
                }
              }
            )
          }
        }
      }

      // 4. WATER TARGET
      item {
        SettingsSectionHeader(title = "Water Target")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.LocalDrink, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text(text = "Daily Hydration Goal", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
                Text(text = "Recommended 2.0L to 3.0L per day", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
              listOf(1.5f, 2.0f, 2.5f, 3.0f).forEach { liters ->
                FilterChip(
                  selected = uiState.userSettings.dailyWaterTargetLiters == liters,
                  onClick = { onUpdateSettings(uiState.userSettings.copy(dailyWaterTargetLiters = liters)) },
                  label = { Text("${liters}L") }
                )
              }
            }
          }
        }
      }

      // 5. DEFAULT COLLEGE SCHEDULE
      item {
        SettingsSectionHeader(title = "Default College Schedule")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(text = "Academic Hours", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
              Text(text = uiState.userSettings.defaultCollegeSchedule, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = MaterialTheme.colorScheme.primaryContainer
            ) {
              Text(
                text = "Active",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }
      }

      // 6. NOTIFICATIONS
      item {
        SettingsSectionHeader(title = "Notifications & Reminders")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SettingSwitchRow(
              title = "Daily Morning Briefing",
              subtitle = "07:30 AM summary of schedule & habits",
              checked = uiState.userSettings.morningBriefingEnabled,
              onCheckedChange = { onUpdateSettings(uiState.userSettings.copy(morningBriefingEnabled = it)) }
            )
            SettingSwitchRow(
              title = "Evening Bedtime Review",
              subtitle = "21:30 PM review of completed tasks",
              checked = uiState.userSettings.bedtimeReviewEnabled,
              onCheckedChange = { onUpdateSettings(uiState.userSettings.copy(bedtimeReviewEnabled = it)) }
            )
            SettingSwitchRow(
              title = "Hydration Reminders",
              subtitle = "Gentle nudge every 2 hours",
              checked = uiState.userSettings.hydrationRemindersEnabled,
              onCheckedChange = { onUpdateSettings(uiState.userSettings.copy(hydrationRemindersEnabled = it)) }
            )
          }
        }
      }

      // 7. DATA MANAGEMENT
      item {
        SettingsSectionHeader(title = "Data Management")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth().clickable { showExportDialog = true },
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(Icons.Default.Download, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Export Productivity Backup", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium))
                Text(text = "Download your routines & logs in JSON", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }

            HorizontalDivider(
              modifier = Modifier.padding(vertical = 4.dp),
              color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
            )

            Row(
              modifier = Modifier.fillMaxWidth().clickable { showResetDialog = true },
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(Icons.Default.DeleteOutline, contentDescription = null, tint = MaterialTheme.colorScheme.error)
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Reset Demo Data", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium), color = MaterialTheme.colorScheme.error)
                Text(text = "Restore initial template activities", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }
          }
        }
      }

      // 8. ABOUT
      item {
        SettingsSectionHeader(title = "About")
      }
      item {
        OutlinedCard(
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
              Spacer(modifier = Modifier.width(12.dp))
              Text(text = "Routinely v1.0.0", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            }
            Text(
              text = "Designed for calm focus, consistent routines, and intentional daily momentum.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      }
    }
  }

  // Dialogs
  if (showExportDialog) {
    AlertDialog(
      onDismissRequest = { showExportDialog = false },
      title = { Text("Export Data") },
      text = { Text("Your schedule, habits, and streak history have been prepared in standard format.") },
      confirmButton = {
        TextButton(onClick = { showExportDialog = false }) { Text("Done") }
      }
    )
  }

  if (showResetDialog) {
    AlertDialog(
      onDismissRequest = { showResetDialog = false },
      title = { Text("Reset Data") },
      text = { Text("Are you sure you want to reset demo activities to original defaults?") },
      confirmButton = {
        TextButton(onClick = { showResetDialog = false }) { Text("Reset", color = MaterialTheme.colorScheme.error) }
      },
      dismissButton = {
        TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
      }
    )
  }

  if (editProfileDialog) {
    AlertDialog(
      onDismissRequest = { editProfileDialog = false },
      title = { Text("Edit Profile") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = tempName,
            onValueChange = { tempName = it },
            label = { Text("Full Name") },
            singleLine = true
          )
          OutlinedTextField(
            value = tempBio,
            onValueChange = { tempBio = it },
            label = { Text("Bio / Subtitle") },
            singleLine = true
          )
          OutlinedTextField(
            value = tempEmail,
            onValueChange = { tempEmail = it },
            label = { Text("Email") },
            singleLine = true
          )
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            onUpdateSettings(
              uiState.userSettings.copy(
                name = tempName.trim(),
                bio = tempBio.trim(),
                email = tempEmail.trim()
              )
            )
            editProfileDialog = false
          }
        ) {
          Text("Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { editProfileDialog = false }) { Text("Cancel") }
      }
    )
  }
}

@Composable
private fun SettingsSectionHeader(title: String) {
  Text(
    text = title,
    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
    color = MaterialTheme.colorScheme.primary,
    modifier = Modifier.padding(top = 4.dp)
  )
}

@Composable
private fun SettingRowWithSubtext(
  title: String,
  subtitle: String,
  trailing: @Composable () -> Unit
) {
  Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
    Text(text = title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium))
    Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    trailing()
  }
}

@Composable
private fun SettingSwitchRow(
  title: String,
  subtitle: String,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium))
      Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Switch(
      checked = checked,
      onCheckedChange = onCheckedChange
    )
  }
}
