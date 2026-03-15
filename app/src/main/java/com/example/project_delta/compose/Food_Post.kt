package com.example.project_delta.compose

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.util.Base64
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.project_delta.services.NotificationService
import com.example.project_delta.viewmodel.DashBoardViewModel
import com.example.project_delta.viewmodel.DonorViewModel
import java.io.ByteArrayOutputStream

/**
 * Converts a content URI to a Base64-encoded JPEG string.
 * Scales image down to max 600px and compresses at 60% quality
 * to keep the Base64 string within Firebase Realtime DB limits.
 */
fun uriToBase64(context: android.content.Context, uri: Uri): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val originalBitmap = BitmapFactory.decodeStream(inputStream)
        inputStream.close()
        if (originalBitmap == null) return null

        val maxSize = 600
        val width = originalBitmap.width
        val height = originalBitmap.height
        val scaledBitmap: Bitmap = if (width > maxSize || height > maxSize) {
            val scale = maxSize.toFloat() / maxOf(width, height)
            Bitmap.createScaledBitmap(originalBitmap, (width * scale).toInt(), (height * scale).toInt(), true)
        } else {
            originalBitmap
        }

        val outputStream = ByteArrayOutputStream()
        scaledBitmap.compress(Bitmap.CompressFormat.JPEG, 60, outputStream)
        Base64.encodeToString(outputStream.toByteArray(), Base64.DEFAULT)
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodPost(
    navController: NavHostController,
    viewModel: DonorViewModel = viewModel(),
    dashboardviewModel: DashBoardViewModel = viewModel()
) {
    val foodName by viewModel.foodName.collectAsState()
    val servingSize by viewModel.servingsize.collectAsState()
    val description by viewModel.descrption.collectAsState()
    val address by viewModel.address.collectAsState()
    val type by viewModel.type.collectAsState()
    val dashboardtype by dashboardviewModel.btn.collectAsState()
    val city by viewModel.city.collectAsState()
    val phone by viewModel.phone.collectAsState()
    val user by viewModel.userId.collectAsState()

    viewModel.getUserById()

    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var isPosting by remember { mutableStateOf(false) }

    val orangeHeader = Color(0xFFFF8A50)
    val greenButton = Color(0xFF6B8E6B)
    val context = LocalContext.current

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> imageUri = uri }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    val notificationService = remember { NotificationService(context) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Post Food", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = orangeHeader)
            )
        },
        bottomBar = { bottom_bar(navController) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Image picker box
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFF0F0F0))
                    .clickable { imagePickerLauncher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.AddAPhoto, "Add Photo", tint = Color.Gray, modifier = Modifier.size(40.dp))
                        Text("Add Food Photo", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }

            if (imageUri != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text("✓ Photo selected — will be saved with post", fontSize = 11.sp, color = Color(0xFF4CAF50))
            }

            Spacer(modifier = Modifier.height(20.dp))

            val fieldModifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)

            Text("Food Name", fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = foodName, onValueChange = { viewModel.updateFoodName(it) },
                placeholder = { Text("What food is posting?") },
                modifier = fieldModifier, shape = RoundedCornerShape(12.dp)
            )

            Text("Serving Capacity", fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = servingSize, onValueChange = { viewModel.updateServingSize(it) },
                placeholder = { Text("How many people can this serve?") },
                modifier = fieldModifier, shape = RoundedCornerShape(12.dp)
            )

            Text("Description", fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = description, onValueChange = { viewModel.updateDescrption(it) },
                placeholder = { Text("Add any specific details...") },
                modifier = fieldModifier, minLines = 3, shape = RoundedCornerShape(12.dp)
            )

            Text("Address", fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = address, onValueChange = { viewModel.updateAddress(it) },
                trailingIcon = { Icon(Icons.Default.LocationOn, null) },
                placeholder = { Text("Pickup or delivery address") },
                modifier = fieldModifier, shape = RoundedCornerShape(12.dp)
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("City", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = city, onValueChange = { viewModel.updateCity(it) },
                        placeholder = { Text("Enter city") },
                        modifier = Modifier, shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {
                    if (foodName.isNotEmpty() && !isPosting) {
                        isPosting = true
                        // Encode picked image to Base64 — null if no image was picked
                        val base64Image: String? = imageUri?.let { uriToBase64(context, it) }
                        viewModel.updateType(dashboardtype)
                        notificationService.showPostNotification(foodName)
                        // Pass Base64 to ViewModel — stored in Firebase Realtime DB
                        viewModel.saveFood(imageBase64 = base64Image)
                        viewModel.clearUserData()
                        navController.navigate("itemscreen")
                    }
                },
                enabled = !isPosting,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = greenButton),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (isPosting) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Posting...", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                } else {
                    Text("Post Food", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
