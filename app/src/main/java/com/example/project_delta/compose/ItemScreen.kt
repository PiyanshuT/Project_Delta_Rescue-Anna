package com.example.project_delta.compose

import android.graphics.BitmapFactory
import android.util.Base64
import com.example.project_delta.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.project_delta.model.Food
import com.example.project_delta.services.NotificationService
import com.example.project_delta.ui.theme.CardButter
import com.example.project_delta.ui.theme.LightBackground
import com.example.project_delta.ui.theme.PrimaryOrange
import com.example.project_delta.ui.theme.SecondaryGreen
import com.example.project_delta.viewmodel.DonorViewModel

/**
 * Decodes a Base64 string back to a Bitmap for display.
 * Returns null if the string is blank or decoding fails.
 */
fun base64ToBitmap(base64: String?): androidx.compose.ui.graphics.ImageBitmap? {
    if (base64.isNullOrBlank()) return null
    return try {
        val bytes = Base64.decode(base64, Base64.DEFAULT)
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
    } catch (e: Exception) {
        null
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun itemScreen(navController: NavHostController, viewModel: DonorViewModel = viewModel()) {

    val foods by viewModel.foods.collectAsState()
    var text by remember { mutableStateOf("") }

    val context = LocalContext.current
    val notificationService = remember { NotificationService(context) }

    LaunchedEffect(Unit) {
        viewModel.getCurrentUserPhone()
        viewModel.loadFoods()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Rescue Anna", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(painter = painterResource(R.drawable.backarrow), contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = PrimaryOrange)
            )
        },
        bottomBar = { bottom_bar(navController) },
        containerColor = LightBackground
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                value = text,
                onValueChange = { text = it },
                label = { Text("Search by City") },
                shape = RoundedCornerShape(20.dp),
                singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            val filteredFoods = foods.filter { it.city?.contains(text, ignoreCase = true) == true }

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredFoods) { food ->
                    foodCard(navController, food, notificationService)
                }
            }
        }
    }
}

@Composable
fun foodCard(navController: NavHostController, food: Food, notificationService: NotificationService) {
    Card(
        modifier = Modifier.fillMaxWidth().border(2.dp, Color.White, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardButter)
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Decode Base64 → Bitmap. Fall back to sample image if no photo was posted.
            val bitmap = remember(food.imageBase64) { base64ToBitmap(food.imageBase64) }

            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = null,
                    modifier = Modifier.size(65.dp).clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    painter = painterResource(R.drawable.sample_food_image),
                    contentDescription = null,
                    modifier = Modifier.size(65.dp).clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = food.foodItemName ?: "No name", fontSize = 16.sp, fontWeight = FontWeight.Bold)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painter = painterResource(R.drawable.tickicon), contentDescription = null, tint = SecondaryGreen, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Capacity: ${food.capacity ?: "-"}", fontSize = 13.sp)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = PrimaryOrange, modifier = Modifier.size(15.dp))
                    Text(text = food.city ?: "Unknown", fontSize = 13.sp)
                }
            }

            Button(
                onClick = {
                    navController.currentBackStackEntry?.savedStateHandle?.set("viewdetailsfood", food)
                    navController.navigate("viewdetailscreen")
                },
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryGreen),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Details", fontSize = 12.sp, color = Color.White)
            }
        }
    }
}
