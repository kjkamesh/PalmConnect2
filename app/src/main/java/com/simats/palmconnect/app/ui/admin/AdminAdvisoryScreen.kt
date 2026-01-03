package com.simats.palmconnect.app.ui.admin

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.simats.palmconnect.app.data.model.Advisory
import com.simats.palmconnect.app.ui.viewmodel.AdminAdvisoryViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAdvisoryScreen(
    onBack: () -> Unit,
    viewModel: AdminAdvisoryViewModel = viewModel()
) {
    val advisories by viewModel.advisories.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val actionCompleted by viewModel.actionCompleted.collectAsState()
    val context = LocalContext.current

    var showCreateDialog by remember { mutableStateOf(false) }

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
                title = { Text("Manage Advisories", fontWeight = FontWeight.Bold) },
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
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreateDialog = true },
                containerColor = Color(0xFF0C1F38)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Create Advisory", tint = Color.White)
            }
        },
        containerColor = Color(0xFFF0F2F5)
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
            if (isLoading) {
                CircularProgressIndicator()
            } else if (advisories.isEmpty()) {
                Text("No advisories found. Create one to get started.")
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(advisories) { advisory ->
                        AdvisoryAdminItem(advisory, viewModel)
                    }
                }
            }
        }

        if (showCreateDialog) {
            CreateAdvisoryDialog(
                onDismiss = { showCreateDialog = false },
                onSubmit = { title, content, image ->
                    viewModel.createAdvisory(title, content, image)
                    showCreateDialog = false
                }
            )
        }
    }
}

@Composable
fun AdvisoryAdminItem(advisory: Advisory, viewModel: AdminAdvisoryViewModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            advisory.imagePath?.let {
                Image(
                    painter = rememberAsyncImagePainter(model = "http://100.115.92.198/kisanpalm_api/$it"),
                    contentDescription = advisory.title,
                    modifier = Modifier.fillMaxWidth().height(180.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            Text(advisory.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(advisory.content, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = advisory.status.uppercase(),
                    color = if (advisory.status == "published") Color(0xFF38761D) else Color.Gray,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = advisory.createdAt,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { 
                        val newStatus = if (advisory.status == "published") "draft" else "published"
                        viewModel.publishAdvisory(advisory.id, newStatus == "published")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = if (advisory.status == "published") Color.Gray else Color(0xFF0C1F38))
                ) {
                    Text(if (advisory.status == "published") "Unpublish" else "Publish")
                }
                Button(
                    onClick = { viewModel.deleteAdvisory(advisory.id) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAdvisoryDialog(
    onDismiss: () -> Unit,
    onSubmit: (String, String, File?) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    // In a real app, you'd use a photo picker to get the image file
    val image: File? = null 

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create New Advisory") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Content") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 5
                )
                // Add an image picker button here in a real implementation
            }
        },
        confirmButton = {
            Button(onClick = { onSubmit(title, content, image) }) {
                Text("Create")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
