package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.ScreenTab

@Composable
fun AppBottomNavBar(
  currentTab: ScreenTab,
  onTabSelected: (ScreenTab) -> Unit,
  modifier: Modifier = Modifier
) {
  NavigationBar(
    modifier = modifier.testTag("bottom_nav_bar"),
    containerColor = MaterialTheme.colorScheme.surface,
    tonalElevation = 6.dp
  ) {
    ScreenTab.values().forEach { tab ->
      val isSelected = currentTab == tab
      val (selectedIcon, unselectedIcon) = when (tab) {
        ScreenTab.HOME -> Icons.Filled.Home to Icons.Outlined.Home
        ScreenTab.CALENDAR -> Icons.Filled.CalendarMonth to Icons.Outlined.CalendarMonth
        ScreenTab.PROGRESS -> Icons.Filled.Insights to Icons.Outlined.Insights
        ScreenTab.PROFILE -> Icons.Filled.Person to Icons.Outlined.Person
      }

      NavigationBarItem(
        modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}"),
        selected = isSelected,
        onClick = { onTabSelected(tab) },
        icon = {
          Icon(
            imageVector = if (isSelected) selectedIcon else unselectedIcon,
            contentDescription = tab.title
          )
        },
        label = {
          Text(
            text = tab.title,
            style = MaterialTheme.typography.labelMedium
          )
        },
        colors = NavigationBarItemDefaults.colors(
          selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
          indicatorColor = MaterialTheme.colorScheme.primaryContainer,
          selectedTextColor = MaterialTheme.colorScheme.primary,
          unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
          unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
      )
    }
  }
}
