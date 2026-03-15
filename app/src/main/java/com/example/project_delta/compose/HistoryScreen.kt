package com.example.project_delta.compose

import android.util.Log
import com.example.project_delta.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.project_delta.model.Food
import com.example.project_delta.ui.theme.CardButter
import com.example.project_delta.ui.theme.LightBackground
import com.example.project_delta.ui.theme.PrimaryOrange
import com.example.project_delta.ui.theme.SecondaryGreen
import com.example.project_delta.viewmodel.HistoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun historyScreen(navController: NavHostController, historyViewModel: HistoryViewModel) {
    val selectedTab by historyViewModel.selectedTab.collectAsState()
    val curlist by historyViewModel.donorid.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "My History",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = PrimaryOrange
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(R.drawable.backarrow),
                            contentDescription = "Back",
                            tint=Color.White,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }
            )
        },
        bottomBar = {
            bottom_bar(navController)
        },
        containerColor = LightBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { historyViewModel.updatedSelectedTab(0) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTab == 0) PrimaryOrange else Color.White,
                        contentColor = if (selectedTab == 0) Color.White else PrimaryOrange
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text(text = "Donor History", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }

                Button(
                    onClick = { historyViewModel.updatedSelectedTab(1) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTab == 1) SecondaryGreen else Color.White,
                        contentColor = if (selectedTab == 1) Color.White else SecondaryGreen
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text(text = "Receiver History", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            // List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(curlist) { item ->
                    Log.d("History", "Rendering: ${item.foodItemName}")
                    historyCard(item)
                }
            }
        }
    }
}

@Composable
fun historyCard(item: Food) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 2.dp,
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardButter)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .height(100.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Decode Base64 image if available; fall back to sample image
            val bitmap = remember(item.imageBase64) { base64ToBitmap(item.imageBase64) }
            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = null,
                    modifier = Modifier
                        .size(65.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    painter = painterResource(R.drawable.sample_food_image),
                    contentDescription = null,
                    modifier = Modifier
                        .size(65.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.foodItemName.orEmpty(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.tickicon),
                        contentDescription = "",
                        tint = SecondaryGreen,
                        modifier = Modifier
                            .padding(1.dp)
                            .size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    val servingsLabel = item.capacity?.toIntOrNull()?.let { "$it Servings" } ?: ""
                    Text(text = servingsLabel, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = PrimaryOrange,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(text = item.address.orEmpty(), fontSize = 13.sp)
                    }

                    val totalCap = item.capacity?.toIntOrNull() ?: 0
                    if (totalCap <= 0) {
                        statusBadge(DonationStatus.COMPLETED)
                    } else {
                        statusBadge(DonationStatus.AVAILABLE)
                    }
                }
            }
        }
    }
}

@Composable
fun statusBadge(status: DonationStatus) {
    val (bgColor, label) = when (status) {
        DonationStatus.AVAILABLE -> Pair(PrimaryOrange, "Available")
        DonationStatus.REQUESTED -> Pair(Color(0xFFFF9800), "Requested")
        DonationStatus.COMPLETED -> Pair(SecondaryGreen, "Completed")
    }

    Box(
        modifier = Modifier
            .background(color = bgColor, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

enum class DonationStatus { AVAILABLE, REQUESTED, COMPLETED }