package com.example.project_delta.compose

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.project_delta.R
import com.example.project_delta.viewmodel.UserViewModel

@Composable
fun RegistrationScreen(
    navController: NavHostController,
    viewModel: UserViewModel = viewModel()
) {
    val context = LocalContext.current

    val bgColor = Color(0xFFFAF7F2)
    val createAccountTextColor = Color(0xFFFF7043)
    val orangeColor = Color(0xFFFF7043)
    val buttonGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFFF8A50), Color(0xFFFF5722))
    )

    // Read current values from ViewModel (unchanged)
    val name by viewModel.name.collectAsState()
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val phone by viewModel.phone.collectAsState()
    val city by viewModel.city.collectAsState()

    // ✅ Local state to toggle password visibility (added)
    val passwordVisible = remember { mutableStateOf(false) }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = orangeColor,
        unfocusedBorderColor = Color.LightGray.copy(alpha = 0.6f),
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        cursorColor = orangeColor
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 25.dp)
            .background(bgColor)
            .padding(horizontal = 28.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Image(
            painter = painterResource(R.drawable.logo_icon),
            contentDescription = "Logo",
            modifier = Modifier.width(200.dp).height(200.dp)
        )

        Text(
            text = "Create a new account",
            color = createAccountTextColor,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Name
        OutlinedTextField(
            value = name,
            onValueChange = { viewModel.updateName(it) },
            placeholder = {
                Text("Enter full name", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Email
        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.updateEmail(it) },
            placeholder = {
                Text("Enter email address", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        // ✅ Password (hidden by default + eye icon to toggle) — styling unchanged, no keyboardOptions
        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.updatePassword(it) },
            placeholder = {
                Text("Enter new password", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true,
            visualTransformation = if (passwordVisible.value) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible.value = !passwordVisible.value }) {
                    Icon(
                        imageVector = if (passwordVisible.value) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (passwordVisible.value) "Hide password" else "Show password",
                        tint = Color.Gray
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Phone
        OutlinedTextField(
            value = phone,
            onValueChange = { input ->
                // optional safety: keep only digits up to 10
                val sanitized = input.filter { it.isDigit() }.take(10)
                viewModel.updatePhone(sanitized)
            },
            placeholder = {
                Text("Enter phone number", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        // City
        OutlinedTextField(
            value = city,
            onValueChange = { viewModel.updateCity(it) },
            placeholder = {
                Text("Enter city", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.Gray)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Sign Up Button with SIMPLE EMPTY CHECKS (like your LoginScreen) ---
        Button(
            onClick = {
                // Block and toast on empty values (prevents crashes / bad calls)
                if (name.isBlank() && email.isBlank() && password.isBlank() && phone.isBlank() && city.isBlank()) {
                    Toast.makeText(context, "All fields are required", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (name.isBlank()) {
                    Toast.makeText(context, "Name cannot be empty", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (email.isBlank()) {
                    Toast.makeText(context, "Email cannot be empty", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (password.isBlank()) {
                    Toast.makeText(context, "Password cannot be empty", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (phone.isBlank()) {
                    Toast.makeText(context, "Phone cannot be empty", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (city.isBlank()) {
                    Toast.makeText(context, "City cannot be empty", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                // OPTIONAL quick format checks (still Composable-only)
                val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
                if (!emailRegex.matches(email)) {
                    Toast.makeText(context, "Enter a valid email", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (password.length < 6) {
                    Toast.makeText(context, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (phone.filter { it.isDigit() }.length != 10) {
                    Toast.makeText(context, "Enter a 10-digit phone number", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                viewModel.register { success ->
                    if (success) {
                        Toast.makeText(context, "Registration Success", Toast.LENGTH_LONG).show()
                        navController.navigate("loginscreen")
                    } else {
                        Toast.makeText(context, "Registration Failed", Toast.LENGTH_LONG).show()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .shadow(8.dp, RoundedCornerShape(28.dp)),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(buttonGradient),
                contentAlignment = Alignment.Center
            ) {
                Text("Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { navController.navigate("loginscreen") },
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0x14575757))
        ) {
            Text("Already have an account? Login", color = Color.Gray, fontSize = 14.sp)
        }
    }
}