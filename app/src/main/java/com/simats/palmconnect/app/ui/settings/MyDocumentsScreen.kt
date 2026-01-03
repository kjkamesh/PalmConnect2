package com.simats.palmconnect.app.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyDocumentsScreen(onBack: () -> Unit, onUploadNew: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Documents") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            UploadNewDocumentButton(onClick = onUploadNew)
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                item {
                    DocumentItem(
                        title = "Land Pattadar Passbook",
                        uploadDate = "Uploaded 12 Oct 2023",
                        fileSize = "2.4 MB"
                    )
                }
                item {
                    DocumentItem(
                        title = "Soil Test Report",
                        uploadDate = "Uploaded 15 Sep 2023",
                        fileSize = "1.1 MB"
                    )
                }
                item {
                    DocumentItem(
                        title = "Aadhar Card",
                        uploadDate = "Uploaded 10 Aug 2023",
                        fileSize = "0.5 MB"
                    )
                }
            }
        }
    }
}

@Composable
fun UploadNewDocumentButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
        elevation = ButtonDefaults.buttonElevation(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Add, contentDescription = "Upload New Document", tint = Color(0xFF38761D))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Upload New Document", color = Color(0xFF38761D))
        }
    }
}

@Composable
fun DocumentItem(title: String, uploadDate: String, fileSize: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_document),
                contentDescription = null,
                tint = Color.Red,
                modifier = Modifier.padding(end = 16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text("$uploadDate • $fileSize", color = Color.Gray, fontSize = 12.sp)
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.Visibility, contentDescription = "View", tint = Color.Gray)
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyDocumentsScreenPreview() {
    MyDocumentsScreen(onBack = {}, onUploadNew = {})
}
