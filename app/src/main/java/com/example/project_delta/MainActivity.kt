package com.example.project_delta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.project_delta.compose.*
import com.example.project_delta.ui.theme.Project_DeltaTheme
import com.example.project_delta.viewmodel.*
import com.google.firebase.auth.FirebaseAuth
import com.example.project_delta.viewmodel.DashBoardViewModel
import com.example.project_delta.viewmodel.DonorViewModel
import com.example.project_delta.viewmodel.HistoryViewModel
import com.example.project_delta.viewmodel.LoginViewModel
import com.example.project_delta.viewmodel.ProfileViewModel
import com.example.project_delta.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project_DeltaTheme {
                // We remove the Scaffold here so Splash screen can be truly full screen
                AppNavigation()
            }
        }
    }
}
@Composable
fun AppNavigation() {
    val userviewModel: UserViewModel = viewModel()
    val loginviewmodel: LoginViewModel = viewModel()
    val donationviewModel: DonorViewModel = viewModel()
    val profileViewModel: ProfileViewModel = viewModel()
    var historyviewModel: HistoryViewModel=viewModel()
    var dashboardviewModel: DashBoardViewModel=viewModel()
    val viewdetailviewModel: ViewDetailViewModel = viewModel()
    val navController = rememberNavController()

    // --- INSTANT CHECK ---
    // This happens BEFORE the NavHost starts
    val currentUser = remember { FirebaseAuth.getInstance().currentUser }

    // Choose the start destination immediately
    val startRoute = if (currentUser != null) "dashboard" else "loginscreen"

    NavHost(
        navController = navController,
        startDestination = "SplashScreen" // No more "splash_screen"
    ) {
        composable("SplashScreen") {
            SplashScreen(navController)
        }

        composable("loginscreen") {
            LoginScreen(navController, loginviewmodel)
        }
        composable("registrationscreen") {
            RegistrationScreen(navController, userviewModel)
        }
        composable("dashboard") {
            DashBoard(navController,dashboardviewModel)
        }
        composable("itemscreen") {
            itemScreen(navController, donationviewModel)
        }
        composable("viewdetailscreen") {
            FoodDonationDetailsScreen(navController, viewdetailviewModel)
        }
        composable("profilescreen") {
            ProfileScreen(navController, profileViewModel)
        }
        composable("historyscreen") {
            historyScreen(navController,historyviewModel)
        }
        composable("adddonationscreen") {
            FoodPost(navController, donationviewModel,dashboardviewModel)
        }
        composable("orderconfirmscreen") {
            AcceptedScreen(navController)
        }
    }
}