package com.example.project_delta.compose

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.project_delta.R
import com.example.project_delta.model.Food
import com.example.project_delta.viewmodel.ViewDetailViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodDonationDetailsScreen(
    navController: NavHostController,
    viewModel: ViewDetailViewModel = viewModel()
) {

    val context = LocalContext.current

    val orangePrimary = Color(0xFFFF7043)
    val greenSuccess = Color(0xFF4CAF50)
    val lightBg = Color(0xFFF8F9FA)

    val deleteFood by viewModel.deleteFoodItem.collectAsState()

    // 1. SAFE DATA RETRIEVAL (Use safe calls ?. instead of !!)
    val food = remember {
        navController.previousBackStackEntry?.savedStateHandle?.get<Food>("viewdetailsfood")
    }

    // 2. CRASH PREVENTION: If food is null, show a loading state or go back
    if (food == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = orangePrimary)
            LaunchedEffect(Unit) {
                // If data is missing for 3 seconds, go back
                navController.popBackStack()
            }
        }
        return
    }

    val available = if ((food.capacity?.toIntOrNull() ?: 0) > 0) "AVAILABLE" else "NOT AVAILABLE"
    val donorPhone by viewModel.donorPhone.collectAsState()

    LaunchedEffect(food) {
        viewModel.getUserPhoneNumber(food)
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Donation Details", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = orangePrimary)
            )
        },
        bottomBar = {
            bottom_bar(navController)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(lightBg)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // --- 1. Image Card ---
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.fillMaxWidth().height(250.dp)
            ) {
                Box {
                    // Decode Base64 image if available; fall back to sample image
                    val bitmap = remember(food.imageBase64) { base64ToBitmap(food.imageBase64) }
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap,
                            contentDescription = "Food Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Image(
                            painter = painterResource(id = R.drawable.sample_food_image),
                            contentDescription = "Food Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Surface(
                        color = if (available == "AVAILABLE") greenSuccess else Color.Gray,
                        shape = RoundedCornerShape(bottomEnd = 16.dp),
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text(
                            text = available,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 2. Title & Servings ---
            Text(
                text = food.foodItemName ?: "No Name Provided",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2D3436)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = greenSuccess, modifier = Modifier.size(22.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${food.capacity ?: "0"} Servings Available",
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            // --- 3. Description ---
            Text(text = "Description", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = orangePrimary)
            Text(
                text = food.description ?: "No description available for this donation.",
                color = Color.DarkGray,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- 4. Location & Contact ---
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = orangePrimary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(text = food.city ?: "Location Unknown", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(text = food.address ?: "Address not provided", color = Color.Gray, fontSize = 14.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Call, contentDescription = null, tint = Color.Gray)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Phone: ${donorPhone.ifBlank { "Not available" }}",
                            color = Color.DarkGray,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 5. Call Donor Button ---
            Button(
                onClick = {
                    if (donorPhone.isBlank()) {
                        Toast.makeText(context, "Donor phone number not available", Toast.LENGTH_SHORT).show()
                    } else {
                        val callIntent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:$donorPhone")
                        }
                        context.startActivity(callIntent)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = orangePrimary),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
            ) {
                Icon(Icons.Default.Call, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CALL DONOR",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- 6. Accept Donation Button ---
            Button(
                onClick = {
                    navController.currentBackStackEntry?.savedStateHandle?.set("acceptedfood", food.foodItemName)
                    val quantity: String = food.capacity ?: "0"
                    if (quantity.toInt() <= 0) {
                        Toast.makeText(context, "Cannot accept item which is not available", Toast.LENGTH_LONG).show()
                        return@Button
                    }
                    viewModel.deleteFood(food)
                    Toast.makeText(context, "Accepted food item successfully", Toast.LENGTH_SHORT).show()
                    navController.navigate("orderconfirmscreen")
                },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = greenSuccess),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
            ) {
                Icon(Icons.Default.Favorite, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "ACCEPT DONATION",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

