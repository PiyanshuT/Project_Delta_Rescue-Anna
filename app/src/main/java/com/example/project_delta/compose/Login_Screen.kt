package com.example.project_delta.compose

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.project_delta.R
import com.example.project_delta.viewmodel.LoginViewModel


@Composable
fun LoginScreen(navController: NavHostController, viewModel: LoginViewModel = viewModel()) {

    val context = LocalContext.current

    val brandOrange = Color(0xFFFF7043)
    val buttonGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFFF8A50), Color(0xFFFF5722))
    )
    val bgColor = Color(0xFFFAF7F2)

    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()

    // ✅ Local state to toggle password visibility
    val passwordVisible = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 25.dp)
            .background(bgColor)
            .padding(horizontal = 32.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        // Logo
        Image(
            painter = painterResource(id = R.drawable.logo_icon),
            contentDescription = "Rescue Anna Logo",
            modifier = Modifier.width(300.dp).height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Header
        Text(
            text = "Sign in to your account",
            color = brandOrange,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Box(
            modifier = Modifier
                .padding(top = 8.dp)
                .width(70.dp)
                .height(1.dp)
                .background(Color.LightGray.copy(alpha = 0.5f))
        )

        Spacer(modifier = Modifier.height(50.dp))

        val textFieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFFFF7043),
            unfocusedBorderColor = Color.LightGray.copy(alpha = 0.6f),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            cursorColor = Color(0xFFFF7043)
        )

        // Email
        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.updateEmail(it) },
            placeholder = {
                Text(
                    "Enter email address",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ Password (hidden by default + eye icon to toggle)
        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.updatePassword(it) },
            placeholder = {
                Text(
                    "Enter password",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors,
            singleLine = true,
            visualTransformation = if (passwordVisible.value) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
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

        Spacer(modifier = Modifier.height(40.dp))

        // Login Button with EMPTY CHECK
        Button(
            onClick = {
                // -------- SIMPLE FIX: prevents crash --------
                if (email.isBlank() && password.isBlank()) {
                    Toast.makeText(context, "Email & Password are required", Toast.LENGTH_SHORT).show()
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
                // ------------------------------------------------

                viewModel.login { success ->
                    if (success) {
                        Toast.makeText(context, "Login Success", Toast.LENGTH_LONG).show()
                        navController.navigate("dashboard")
                    } else {
                        Toast.makeText(context, "Invalid Credentials", Toast.LENGTH_LONG).show()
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
                Text("Login", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Don't have an account? ", color = Color.Gray, fontSize = 14.sp)
            Text(
                modifier = Modifier.clickable {
                    navController.navigate("registrationscreen")
                },
                text = "Sign Up",
                color = Color(0xFF7A8655),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}