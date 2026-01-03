package com.simats.palmconnect.app.ui.stories

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.simats.palmconnect.app.ui.common.AppBottomNavigationBar
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel
import java.io.File
import java.io.IOException
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddStoryScreen(
    authViewModel: AuthViewModel = viewModel(),
    userId: Int,
    currentRoute: String?,
    onBack: () -> Unit,
    onSubmit: () -> Unit,
    onHome: () -> Unit,
    onAdvisory: () -> Unit,
    onPlanner: () -> Unit,
    onStories: () -> Unit,
    onSettings: () -> Unit,
) {
    var title by remember { mutableStateOf(TextFieldValue("")) }
    var story by remember { mutableStateOf(TextFieldValue("")) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val submitStoryResult by authViewModel.submitStoryState.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    val isFormValid by remember(title.text, story.text, imageUri) {
        mutableStateOf(title.text.isNotBlank() && story.text.isNotBlank() && imageUri != null)
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent())
    { uri: Uri? ->
        imageUri = uri
    }

    LaunchedEffect(submitStoryResult) {
        submitStoryResult?.let {
            if (it.isSuccess) {
                onSubmit()
                authViewModel.resetSubmitStoryState() // Reset the state
            } else {
                snackbarHostState.showSnackbar(it.exceptionOrNull()?.message ?: "An unknown error occurred")
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Story") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            AppBottomNavigationBar(
                currentRoute = currentRoute,
                onHome = onHome,
                onAdvisory = onAdvisory,
                onPlanner = onPlanner,
                onStories = onStories,
                onSettings = onSettings
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                item { TitleTextField(value = title, onValueChange = { title = it }) }
                item { Spacer(modifier = Modifier.height(16.dp)) }
                item { StoryTextField(value = story, onValueChange = { story = it }) }
                item { Spacer(modifier = Modifier.height(16.dp)) }
                item { AddPhotoBox(imageUri = imageUri, onClick = { imagePickerLauncher.launch("image/*") }) }
            }
            Button(
                onClick = {
                    if (userId == -1) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Please log in to submit a story.")
                        }
                        return@Button
                    }

                    val file = imageUri?.let {
                        try {
                            context.contentResolver.openInputStream(it)?.use { inputStream ->
                                val tempFile = File.createTempFile("story", ".jpg", context.cacheDir)
                                tempFile.outputStream().use { outputStream ->
                                    inputStream.copyTo(outputStream)
                                }
                                tempFile
                            }
                        } catch (e: IOException) {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Failed to read image file.")
                            }
                            null
                        }
                    }

                    authViewModel.submitStory(userId, title.text, story.text, file)
                },
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38761D))
            ) {
                Text("Submit for Verification", color = Color.White)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun TitleTextField(value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit) {
    Column {
        Text("Title", style = MaterialTheme.typography.titleMedium)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .background(Color.White, RoundedCornerShape(8.dp))
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(16.dp),
            decorationBox = {
                if (value.text.isEmpty()) {
                    Text("Give your story a catchy title", color = Color.Gray)
                }
                it()
            }
        )
    }
}

@Composable
fun StoryTextField(value: TextFieldValue, onValueChange: (TextFieldValue) -> Unit) {
    Column {
        Text("Your Story", style = MaterialTheme.typography.titleMedium)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .padding(top = 8.dp)
                .background(Color.White, RoundedCornerShape(8.dp))
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(16.dp),
            decorationBox = {
                if (value.text.isEmpty()) {
                    Text("Share your experience, tips, or success...", color = Color.Gray)
                }
                it()
            }
        )
    }
}

@Composable
fun AddPhotoBox(imageUri: Uri?, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color(0xFFF0EAE6), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFFD2C4B8), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (imageUri != null) {
            AsyncImage(model = imageUri, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.AddAPhoto,
                    contentDescription = "Add Photo",
                    tint = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("Add Photo", color = Color.Gray)
                Text("Show us your farm!", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddStoryScreenPreview() {
    AddStoryScreen(userId = -1, onBack = {}, onSubmit = {}, currentRoute = "stories", onHome = {}, onAdvisory = {}, onPlanner = {}, onStories = {}, onSettings = {})
}
