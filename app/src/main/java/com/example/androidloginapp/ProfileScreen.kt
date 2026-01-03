package com.example.androidloginapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidloginapp.ui.theme.AppColors
import com.example.androidloginapp.ui.theme.FacebookStyleElements

/**
 * ProfileScreen composable with Facebook-style profile layout.
 * Displays user information with green color scheme and Facebook-inspired design.
 * 
 * @param onLogout Callback function called when user wants to logout
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onLogout: () -> Unit = {}
) {
    val currentUsername = UserSession.getCurrentUser()
    
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppColors.Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(FacebookStyleElements.StandardPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Main Profile Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = FacebookStyleElements.StandardPadding),
                elevation = CardDefaults.cardElevation(defaultElevation = FacebookStyleElements.CardElevation),
                shape = RoundedCornerShape(FacebookStyleElements.CardCornerRadius),
                colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(FacebookStyleElements.LargePadding),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Circular Avatar
                    Box(
                        modifier = Modifier
                            .size(FacebookStyleElements.AvatarSize)
                            .clip(CircleShape)
                            .background(AppColors.Secondary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Avatar del usuario",
                            modifier = Modifier.size(48.dp),
                            colorFilter = ColorFilter.tint(AppColors.Primary)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.StandardPadding))
                    
                    // Username Display
                    Text(
                        text = currentUsername,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.OnSurface,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                    
                    // User Status
                    Text(
                        text = "Usuario Activo",
                        fontSize = 16.sp,
                        color = AppColors.Primary,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Medium
                    )
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.StandardPadding))
                    
                    // Green accent divider
                    HorizontalDivider(
                        modifier = Modifier.fillMaxWidth(0.8f),
                        thickness = 2.dp,
                        color = AppColors.Secondary.copy(alpha = 0.3f)
                    )
                }
            }
            
            // User Information Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = FacebookStyleElements.StandardPadding),
                elevation = CardDefaults.cardElevation(defaultElevation = FacebookStyleElements.CardElevation),
                shape = RoundedCornerShape(FacebookStyleElements.CardCornerRadius),
                colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(FacebookStyleElements.StandardPadding)
                ) {
                    Text(
                        text = "Información del Perfil",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.OnSurface,
                        modifier = Modifier.padding(bottom = FacebookStyleElements.StandardPadding)
                    )
                    
                    // Profile Information Rows
                    ProfileInfoRow(
                        label = "Nombre de Usuario:",
                        value = currentUsername
                    )
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                    
                    ProfileInfoRow(
                        label = "Estado de Sesión:",
                        value = if (UserSession.isLoggedIn()) "Conectado" else "Desconectado"
                    )
                    
                    Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                    
                    ProfileInfoRow(
                        label = "Tipo de Cuenta:",
                        value = "Usuario Estándar"
                    )
                }
            }
            
            // Actions Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = FacebookStyleElements.CardElevation),
                shape = RoundedCornerShape(FacebookStyleElements.CardCornerRadius),
                colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(FacebookStyleElements.StandardPadding)
                ) {
                    Text(
                        text = "Acciones",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.OnSurface,
                        modifier = Modifier.padding(bottom = FacebookStyleElements.StandardPadding)
                    )
                    
                    // Logout Button
                    Button(
                        onClick = {
                            UserSession.logout()
                            onLogout()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AppColors.Error,
                            contentColor = AppColors.OnPrimary
                        ),
                        shape = RoundedCornerShape(FacebookStyleElements.ButtonCornerRadius)
                    ) {
                        Text(
                            text = "Cerrar Sesión",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Footer Information
            Text(
                text = "Perfil creado con éxito",
                fontSize = 12.sp,
                color = AppColors.OnBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(FacebookStyleElements.StandardPadding)
            )
        }
    }
}

/**
 * Composable for displaying profile information in a consistent format.
 * 
 * @param label The label for the information field
 * @param value The value to display
 */
@Composable
private fun ProfileInfoRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = AppColors.OnSurface.copy(alpha = 0.7f),
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        
        Text(
            text = value,
            fontSize = 14.sp,
            color = AppColors.Primary,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f)
        )
    }
}