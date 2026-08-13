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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.ProfileSubScreen
import com.example.ui.theme.PurpleAccent
import com.example.viewmodel.UiState

@Composable
fun ProfileScreen(
  uiState: UiState,
  onNavigateSubScreen: (ProfileSubScreen) -> Unit,
  modifier: Modifier = Modifier
) {
  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .testTag("profile_screen_content"),
    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 100.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // 1. USER PROFILE HEADER
    item {
      Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("profile_header_card")
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(64.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile Avatar",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(36.dp)
              )
            }
          }

          Spacer(modifier = Modifier.width(16.dp))

          Column {
            Text(
              text = uiState.userSettings.name,
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = uiState.userSettings.bio,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
            ) {
              Text(
                text = "🔥 ${uiState.currentStreak} Day Active Streak",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
              )
            }
          }
        }
      }
    }

    // 2. DAILY TARGET SUMMARY ROW
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        SummaryPill(
          label = "Daily Tasks",
          value = "${uiState.userSettings.dailyTaskTarget} Target",
          modifier = Modifier.weight(1f)
        )
        SummaryPill(
          label = "Focus Hours",
          value = "${uiState.userSettings.focusHoursTarget}h Target",
          modifier = Modifier.weight(1f)
        )
        SummaryPill(
          label = "Water Goal",
          value = "${uiState.userSettings.dailyWaterTargetLiters}L / day",
          modifier = Modifier.weight(1f)
        )
      }
    }

    // 3. SECTION HEADER
    item {
      Text(
        text = "Productivity Hub",
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(top = 8.dp)
      )
    }

    // 4. SUB-SCREEN NAVIGATION TILES
    item {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Routines
        NavigationMenuCard(
          title = "Routines",
          subtitle = "Recurring weekly schedule & daily routine templates",
          badge = "${uiState.routines.size} Active",
          icon = Icons.Default.Loop,
          iconTint = MaterialTheme.colorScheme.primary,
          iconBg = MaterialTheme.colorScheme.primaryContainer,
          onClick = { onNavigateSubScreen(ProfileSubScreen.ROUTINES) },
          testTag = "menu_routines"
        )

        // Goals
        NavigationMenuCard(
          title = "Goals",
          subtitle = "Monthly targets, study hours, book tracking & fitness",
          badge = "${uiState.goals.size} In Progress",
          icon = Icons.Default.Flag,
          iconTint = MaterialTheme.colorScheme.tertiary,
          iconBg = MaterialTheme.colorScheme.tertiaryContainer,
          onClick = { onNavigateSubScreen(ProfileSubScreen.GOALS) },
          testTag = "menu_goals"
        )

        // AI Assistant
        NavigationMenuCard(
          title = "AI Assistant",
          subtitle = "Gemini-powered schedule planner & habit advisor",
          badge = "Gemini",
          icon = Icons.Default.AutoAwesome,
          iconTint = PurpleAccent,
          iconBg = PurpleAccent.copy(alpha = 0.15f),
          onClick = { onNavigateSubScreen(ProfileSubScreen.AI_ASSISTANT) },
          testTag = "menu_ai_assistant"
        )

        // Settings
        NavigationMenuCard(
          title = "Settings",
          subtitle = "Daily targets, default college hours, theme & alerts",
          badge = null,
          icon = Icons.Default.Settings,
          iconTint = MaterialTheme.colorScheme.onSurfaceVariant,
          iconBg = MaterialTheme.colorScheme.surfaceVariant,
          onClick = { onNavigateSubScreen(ProfileSubScreen.SETTINGS) },
          testTag = "menu_settings"
        )
      }
    }
  }
}

@Composable
private fun SummaryPill(
  label: String,
  value: String,
  modifier: Modifier = Modifier
) {
  OutlinedCard(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = modifier
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = value,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface
      )
    }
  }
}

@Composable
private fun NavigationMenuCard(
  title: String,
  subtitle: String,
  badge: String?,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  iconTint: Color,
  iconBg: Color,
  onClick: () -> Unit,
  testTag: String
) {
  OutlinedCard(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onClick() }
      .testTag(testTag)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = iconBg,
        modifier = Modifier.size(46.dp)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(14.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
          )
          if (badge != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = iconBg
            ) {
              Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = iconTint,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      Icon(
        imageVector = Icons.Default.ChevronRight,
        contentDescription = "Navigate to $title",
        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
        modifier = Modifier.size(22.dp)
      )
    }
  }
}
