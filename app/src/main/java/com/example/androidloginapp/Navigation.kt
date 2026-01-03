package com.example.androidloginapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

/**
 * Navigation routes for the application
 */
object NavigationRoutes {
    const val LOGIN = "login"
    const val GRID = "grid"
    const val PROFILE = "profile"
}

/**
 * Main navigation composable that handles the app's navigation structure
 * with drawer menu for post-login screens.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    // Check if user is logged in and current route is not login
    val isLoggedIn = UserSession.isLoggedIn()
    val showDrawer = isLoggedIn && currentRoute != NavigationRoutes.LOGIN

    if (showDrawer) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                NavigationDrawerContent(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            // Clear back stack to avoid multiple instances
                            popUpTo(NavigationRoutes.GRID) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    onLogout = {
                        UserSession.logout()
                        navController.navigate(NavigationRoutes.LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        ) {
            Scaffold(
                topBar = {
                    if (showDrawer) {
                        TopAppBar(
                            title = { 
                                Text(
                                    text = when (currentRoute) {
                                        NavigationRoutes.GRID -> "Grid Principal"
                                        NavigationRoutes.PROFILE -> "Mi Perfil"
                                        else -> "App"
                                    }
                                )
                            },
                            navigationIcon = {
                                IconButton(
                                    onClick = {
                                        scope.launch {
                                            drawerState.open()
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = "Abrir menú"
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = com.example.androidloginapp.ui.theme.AppColors.Primary,
                                titleContentColor = com.example.androidloginapp.ui.theme.AppColors.OnPrimary,
                                navigationIconContentColor = com.example.androidloginapp.ui.theme.AppColors.OnPrimary
                            )
                        )
                    }
                }
            ) { paddingValues ->
                AppNavHost(
                    navController = navController,
                    paddingValues = paddingValues
                )
            }
        }
    } else {
        // No drawer for login screen
        AppNavHost(
            navController = navController,
            paddingValues = PaddingValues()
        )
    }
}

/**
 * Navigation host that defines the app's navigation graph
 */
@Composable
private fun AppNavHost(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = if (UserSession.isLoggedIn()) NavigationRoutes.GRID else NavigationRoutes.LOGIN,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(NavigationRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavigationRoutes.GRID) {
                        popUpTo(NavigationRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        
        composable(NavigationRoutes.GRID) {
            GridScreen(
                onItemClick = { gridItem ->
                    // Handle grid item click - could navigate to detail screen in future
                    // For now, just a simple action
                },
                onFabClick = {
                    // Handle FAB click - could open add item dialog in future
                }
            )
        }
        
        composable(NavigationRoutes.PROFILE) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(NavigationRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}

/**
 * Navigation drawer content with menu items and styling
 */
@Composable
private fun NavigationDrawerContent(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = com.example.androidloginapp.ui.theme.AppColors.Surface,
        drawerContentColor = com.example.androidloginapp.ui.theme.AppColors.OnSurface
    ) {
        // Drawer Header
        DrawerHeader()
        
        HorizontalDivider(
            color = com.example.androidloginapp.ui.theme.AppColors.Secondary.copy(alpha = 0.3f)
        )
        
        // Navigation Items
        NavigationDrawerItem(
            icon = { 
                Icon(
                    Icons.Default.Apps, 
                    contentDescription = "Grid"
                ) 
            },
            label = { Text("Grid Principal") },
            selected = currentRoute == NavigationRoutes.GRID,
            onClick = { onNavigate(NavigationRoutes.GRID) },
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = com.example.androidloginapp.ui.theme.AppColors.Secondary.copy(alpha = 0.2f),
                selectedIconColor = com.example.androidloginapp.ui.theme.AppColors.Primary,
                selectedTextColor = com.example.androidloginapp.ui.theme.AppColors.Primary,
                unselectedIconColor = com.example.androidloginapp.ui.theme.AppColors.OnSurface,
                unselectedTextColor = com.example.androidloginapp.ui.theme.AppColors.OnSurface
            )
        )
        
        NavigationDrawerItem(
            icon = { 
                Icon(
                    Icons.Default.AccountCircle, 
                    contentDescription = "Perfil"
                ) 
            },
            label = { Text("Mi Perfil") },
            selected = currentRoute == NavigationRoutes.PROFILE,
            onClick = { onNavigate(NavigationRoutes.PROFILE) },
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = com.example.androidloginapp.ui.theme.AppColors.Secondary.copy(alpha = 0.2f),
                selectedIconColor = com.example.androidloginapp.ui.theme.AppColors.Primary,
                selectedTextColor = com.example.androidloginapp.ui.theme.AppColors.Primary,
                unselectedIconColor = com.example.androidloginapp.ui.theme.AppColors.OnSurface,
                unselectedTextColor = com.example.androidloginapp.ui.theme.AppColors.OnSurface
            )
        )
        
        HorizontalDivider(
            color = com.example.androidloginapp.ui.theme.AppColors.Secondary.copy(alpha = 0.3f)
        )
        
        // Logout Item
        NavigationDrawerItem(
            icon = { 
                Icon(
                    Icons.Default.ExitToApp, 
                    contentDescription = "Cerrar Sesión"
                ) 
            },
            label = { Text("Cerrar Sesión") },
            selected = false,
            onClick = onLogout,
            colors = NavigationDrawerItemDefaults.colors(
                unselectedIconColor = com.example.androidloginapp.ui.theme.AppColors.Error,
                unselectedTextColor = com.example.androidloginapp.ui.theme.AppColors.Error
            )
        )
    }
}

/**
 * Header section of the navigation drawer
 */
@Composable
private fun DrawerHeader() {
    val currentUser = UserSession.getCurrentUser()
    
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(com.example.androidloginapp.ui.theme.FacebookStyleElements.StandardPadding),
        color = com.example.androidloginapp.ui.theme.AppColors.Primary.copy(alpha = 0.1f),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(
            com.example.androidloginapp.ui.theme.FacebookStyleElements.CardCornerRadius
        )
    ) {
        Column(
            modifier = Modifier.padding(com.example.androidloginapp.ui.theme.FacebookStyleElements.StandardPadding)
        ) {
            Text(
                text = "Bienvenido",
                style = MaterialTheme.typography.titleMedium,
                color = com.example.androidloginapp.ui.theme.AppColors.Primary
            )
            Text(
                text = currentUser,
                style = MaterialTheme.typography.bodyLarge,
                color = com.example.androidloginapp.ui.theme.AppColors.OnSurface
            )
        }
    }
}