package com.simats.palmconnect.app.ui.stories

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.ui.common.BottomNavItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryDetailScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Story") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = Color.White) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    BottomNavItem(icon = R.drawable.ic_home, label = "Home")
                    BottomNavItem(icon = R.drawable.ic_advisory, label = "Advisory")
                    BottomNavItem(icon = R.drawable.ic_planner, label = "Planner")
                    BottomNavItem(icon = R.drawable.ic_stories, label = "Stories", selected = true)
                    BottomNavItem(icon = R.drawable.ic_settings, label = "Settings")
                }
            }
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            item {
                StoryDetailContent()
            }
            item {
                CommentsSection()
            }
        }
    }
}

@Composable
fun StoryDetailContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEBEBEB)),
                contentAlignment = Alignment.Center
            ) {
                Text("R", fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text("Ravi Kumar", fontWeight = FontWeight.Bold)
                Text("West Godavari • 2 hours ago", color = Color.Gray, fontSize = 12.sp)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Record yield this season!", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "By following the recommended fertilizer schedule, I achieved 25 tonnes/ha yield this year. Very happy with the results. The advisory module really helped me understand the nutrient requirements better.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = "Record yield this season!",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Likes",
                tint = Color.Red
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("124 likes")
        }
    }
}

@Composable
fun CommentsSection() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("Comments (18)", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Comment(
            author = "Suresh",
            time = "1h ago",
            text = "Great achievement!! Which fertilizer brand did you use?",
            initial = "S"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Comment(
            author = "Mahesh",
            time = "30m ago",
            text = "Congratulations Ravi garu.",
            initial = "M"
        )
    }
}

@Composable
fun Comment(author: String, time: String, text: String, initial: String) {
    Row {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color(0xFFEBEBEB)),
            contentAlignment = Alignment.Center
        ) {
            Text(initial, fontWeight = FontWeight.Bold, color = Color.Gray)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(author, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Text(time, color = Color.Gray, fontSize = 12.sp)
            }
            Text(text)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun StoryDetailScreenPreview() {
    StoryDetailScreen(onBack = {})
}
