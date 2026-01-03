package com.simats.palmconnect.app.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp

@Composable
fun BottomNavItem(icon: Int, label: String, selected: Boolean = false, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(painterResource(id = icon), contentDescription = label, tint = if (selected) Color(0xFF38761D) else Color.Gray)
        Text(label, color = if (selected) Color(0xFF38761D) else Color.Gray, fontSize = 12.sp)
    }
}
