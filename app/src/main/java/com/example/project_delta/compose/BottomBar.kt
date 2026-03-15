package com.example.project_delta.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController


@Composable
fun bottom_bar(navController: NavHostController){
    var selectedItem by remember { mutableIntStateOf(0) }
    val icons = listOf(Icons.Default.Home, Icons.Default.Menu, Icons.Default.DateRange, Icons.Default.AccountCircle)

    Box(modifier = Modifier.fillMaxWidth()) {

        // Bottom Navigation Bar placed at the bottom
        NavigationBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            containerColor = Color(0xFFFF7043),
            tonalElevation = 0.dp
        ) {
            icons.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = selectedItem == index,
                    onClick = {
                        selectedItem = index
                        if (selectedItem == 0) {
                            navController.navigate("dashboard")
                        }
                        if (selectedItem == 1) {
                            navController.navigate("itemscreen")
                        }
                        if (selectedItem == 2) {
                            navController.navigate("historyscreen")
                        }
                        if (selectedItem == 3) {
                            navController.navigate("profilescreen")
                        }
                    },
                    icon = { Icon(icons[index], contentDescription = "") }
                )
            }
        }
    }
}



