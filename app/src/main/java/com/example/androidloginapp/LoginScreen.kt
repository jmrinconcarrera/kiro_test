package com.example.androidloginapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidloginapp.ui.theme.AppColors
import com.example.androidloginapp.ui.theme.FacebookStyleElements

/**
 * LoginScreen composable with Facebook-style design and green color scheme.
 * Handles user authentication with username and password validation.
 * 
 * @param onLoginSuccess Callback function called when login is successful
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppColors.Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(FacebookStyleElements.LargePadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // App Title/Logo
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = FacebookStyleElements.LargePadding),
                elevation = CardDefaults.cardElevation(defaultElevation = FacebookStyleElements.CardElevation),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(FacebookStyleElements.CardCornerRadius),
                colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(FacebookStyleElements.LargePadding),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Bienvenido",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.Primary,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                    
                    Text(
                        text = "Inicia sesión para continuar",
                        fontSize = 16.sp,
                        color = AppColors.OnSurface,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Username Field
            OutlinedTextField(
                value = username,
                onValueChange = { 
                    username = it
                    errorMessage = "" // Clear error when user types
                },
                label = { Text("Nombre de usuario") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = FacebookStyleElements.StandardPadding),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppColors.Primary,
                    focusedLabelColor = AppColors.Primary,
                    cursorColor = AppColors.Primary
                ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            // Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { 
                    password = it
                    errorMessage = "" // Clear error when user types
                },
                label = { Text("Contraseña") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = FacebookStyleElements.StandardPadding),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppColors.Primary,
                    focusedLabelColor = AppColors.Primary,
                    cursorColor = AppColors.Primary
                ),
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (passwordVisible)
                        Icons.Filled.Visibility
                    else Icons.Filled.VisibilityOff

                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = image,
                            contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = AppColors.Primary
                        )
                    }
                }
            )

            // Error Message
            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = AppColors.Error,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = FacebookStyleElements.StandardPadding),
                    textAlign = TextAlign.Center
                )
            }

            // Login Button
            Button(
                onClick = {
                    isLoading = true
                    errorMessage = ""
                    
                    // Validate fields
                    when {
                        username.isBlank() && password.isBlank() -> {
                            errorMessage = "Todos los campos son requeridos"
                            isLoading = false
                        }
                        username.isBlank() -> {
                            errorMessage = "El nombre de usuario es requerido"
                            isLoading = false
                        }
                        password.isBlank() -> {
                            errorMessage = "La contraseña es requerida"
                            isLoading = false
                        }
                        else -> {
                            // Attempt login
                            val loginResult = UserSession.login(username, password)
                            if (loginResult) {
                                onLoginSuccess()
                            } else {
                                errorMessage = "Credenciales inválidas. Inténtalo de nuevo."
                            }
                            isLoading = false
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.Primary,
                    contentColor = AppColors.OnPrimary
                ),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(FacebookStyleElements.ButtonCornerRadius),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = AppColors.OnPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(FacebookStyleElements.LargePadding))

            // Additional Info
            Text(
                text = "Usa cualquier nombre de usuario y contraseña para continuar",
                fontSize = 12.sp,
                color = AppColors.OnBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = FacebookStyleElements.StandardPadding)
            )
        }
    }
}