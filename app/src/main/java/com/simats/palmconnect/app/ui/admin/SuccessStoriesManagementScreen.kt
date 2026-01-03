package com.simats.palmconnect.app.ui.admin

import android.widget.Toast
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.simats.palmconnect.app.data.model.SuccessStory
import com.simats.palmconnect.app.ui.viewmodel.AdminSuccessStoriesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuccessStoriesManagementScreen(
    onBack: () -> Unit,
    viewModel: AdminSuccessStoriesViewModel = viewModel(),
) {
    var tabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Pending", "Approved", "Featured")

    val pendingStories by viewModel.pendingStories.collectAsState()
    val approvedStories by viewModel.approvedStories.collectAsState()
    val featuredStories by viewModel.featuredStories.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val actionCompleted by viewModel.actionCompleted.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(tabIndex) {
        when (tabIndex) {
            0 -> viewModel.getStories("pending")
            1 -> viewModel.getStories("approved")
            2 -> viewModel.getStories("featured")
        }
    }

    LaunchedEffect(error) {
        error?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            viewModel.clearMessages()
        }
    }

    LaunchedEffect(actionCompleted) {
        actionCompleted?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.clearMessages()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Success Stories", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0C1F38),
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF0F2F5)
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            PrimaryTabRow(selectedTabIndex = tabIndex, containerColor = Color(0xFF0C1F38), contentColor = Color.White) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = tabIndex == index,
                        onClick = { tabIndex = index },
                        text = { Text(title) }
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (isLoading) {
                    CircularProgressIndicator()
                } else {
                    when (tabIndex) {
                        0 -> StoriesList(stories = pendingStories, showActions = true, onApprove = { viewModel.approveStory(it) }, onReject = { viewModel.rejectStory(it) })
                        1 -> StoriesList(stories = approvedStories, isApproved = true, onFeature = { id, value -> viewModel.featureStory(id, value) })
                        2 -> StoriesList(stories = featuredStories, isFeatured = true)
                    }
                }
            }
        }
    }
}

@Composable
fun StoriesList(
    stories: List<SuccessStory>,
    showActions: Boolean = false,
    isApproved: Boolean = false,
    isFeatured: Boolean = false,
    onApprove: (Int) -> Unit = {},
    onReject: (Int) -> Unit = {},
    onFeature: (Int, Int) -> Unit = { _, _ -> }
) {
    if (stories.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No stories in this category.", style = MaterialTheme.typography.bodyLarge)
        }
    } else {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(stories) { story ->
                StoryItem(
                    story = story,
                    showActions = showActions,
                    isApproved = isApproved,
                    isFeatured = isFeatured,
                    onApprove = onApprove,
                    onReject = onReject,
                    onFeature = onFeature
                )
            }
        }
    }
}


@Composable
fun StoryItem(
    story: SuccessStory,
    showActions: Boolean = false,
    isApproved: Boolean = false,
    isFeatured: Boolean = false,
    onApprove: (Int) -> Unit = {},
    onReject: (Int) -> Unit = {},
    onFeature: (Int, Int) -> Unit = { _, _ -> }
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            story.imagePath?.let {
                Image(
                    painter = rememberAsyncImagePainter(model = "http://100.115.92.198/kisanpalm_api/$it"),
                    contentDescription = story.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            Text(story.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            story.fullName?.let {
                Text(it, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
            story.state?.let {
                Text(it, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(story.story, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(16.dp))
            if (showActions) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { onApprove(story.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38761D))
                    ) {
                        Text("Approve")
                    }
                    Button(
                        onClick = { onReject(story.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                    ) {
                        Text("Reject")
                    }
                }
            }
             if (isApproved && story.isFeatured == 0) {
                 Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { onFeature(story.id, 1) },
                         colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1C40F), contentColor = Color.Black)
                    ) {
                        Icon(Icons.Default.Star, contentDescription="Feature")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Highlight (Feature)")
                    }
                 }
            }
            if (isFeatured || (isApproved && story.isFeatured == 1)) {
                Text("✓ Featured Story", color = Color(0xFFF1C40F), fontWeight = FontWeight.Bold)
                if (isApproved) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { onFeature(story.id, 0) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                    ) {
                        Text("Un-feature")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuccessStoriesManagementScreenPreview() {
    SuccessStoriesManagementScreen(onBack = {})
}
