package com.simats.palmconnect.app.ui.common

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.R

@Composable
fun AppBottomNavigationBar(
    currentRoute: String?,
    onHome: () -> Unit,
    onAdvisory: () -> Unit,
    onPlanner: () -> Unit,
    onStories: () -> Unit,
    onSettings: () -> Unit
) {
    val items = listOf(
        BottomNavItem(stringResource(id = R.string.dashboard_home), Icons.Filled.Home, Icons.Outlined.Home),
        BottomNavItem(stringResource(id = R.string.dashboard_advisory), Icons.Outlined.Spa, Icons.Outlined.Spa),
        BottomNavItem(stringResource(id = R.string.dashboard_planner), Icons.Outlined.EditCalendar, Icons.Outlined.EditCalendar),
        BottomNavItem(stringResource(id = R.string.dashboard_stories), Icons.Outlined.People, Icons.Outlined.People),
        BottomNavItem(stringResource(id = R.string.dashboard_settings), Icons.Filled.Settings, Icons.Outlined.Settings)
    )
    val onClickActions = listOf(onHome, onAdvisory, onPlanner, onStories, onSettings)

    NavigationBar(containerColor = Color.White) {
        items.forEachIndexed { index, item ->
            val isSelected = currentRoute == item.title.lowercase()
            NavigationBarItem(
                icon = {
                    val icon = if (isSelected) item.selectedIcon else item.unselectedIcon
                    when (icon) {
                        is ImageVector -> Icon(icon, contentDescription = item.title)
                        is Painter -> Icon(icon, contentDescription = item.title, modifier = Modifier.size(24.dp))
                    }
                },
                label = { Text(item.title, fontSize = 12.sp) },
                selected = isSelected,
                onClick = onClickActions[index],
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFFE8F5E9),
                    selectedIconColor = Color(0xFF38761D),
                    unselectedIconColor = Color.Gray,
                    selectedTextColor = Color(0xFF38761D),
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}