package com.example.androidloginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.androidloginapp.ui.theme.AndroidLoginAppTheme

/**
 * Main activity for the Android Login App.
 * Handles app lifecycle, session management, and sets up the Compose UI with green theme.
 * 
 * Requirements addressed:
 * - 5.3: Session reset on app restart
 * - 5.4: Logout functionality and session management
 */
class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Handle session management on app lifecycle
        handleSessionOnCreate()
        
        setContent {
            AndroidLoginAppTheme {
                // Surface container with green background color from theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
    
    override fun onResume() {
        super.onResume()
        // Ensure session state is maintained during app resume
        // No action needed as UserSession maintains state in memory
    }
    
    override fun onPause() {
        super.onPause()
        // Session persists during pause (requirement 5.1)
        // No action needed as we want to maintain session during normal app usage
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Reset session when app is destroyed (requirement 5.3)
        // This ensures fresh authentication is required when app restarts
        if (isFinishing) {
            UserSession.logout()
        }
    }
    
    /**
     * Handles session management when the activity is created.
     * Implements requirement 5.3: Session reset on app restart.
     */
    private fun handleSessionOnCreate() {
        // For this implementation, we reset session on each app restart
        // This ensures users must authenticate each time they open the app
        // In a production app, you might want to implement persistent sessions
        UserSession.logout()
    }
    
    /**
     * Provides logout functionality that can be called from UI components.
     * Implements requirement 5.4: Logout functionality.
     */
    fun performLogout() {
        UserSession.logout()
        // The navigation will handle redirecting to login screen
        // when UserSession.isLoggedIn() returns false
    }
}