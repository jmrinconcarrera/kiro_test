package com.example.androidloginapp

/**
 * Singleton class for managing user session state throughout the application.
 * Handles authentication, session persistence, and user data management.
 */
object UserSession {
    private var currentUser: User? = null
    
    /**
     * Attempts to authenticate a user with provided credentials.
     * For this demo app, we use simple validation logic.
     * 
     * @param username The username to authenticate
     * @param password The password to authenticate
     * @return true if authentication is successful, false otherwise
     */
    fun login(username: String, password: String): Boolean {
        // Simple validation: non-empty username and password
        // In a real app, this would validate against a backend service
        return if (username.isNotBlank() && password.isNotBlank()) {
            currentUser = User(username = username, isAuthenticated = true)
            true
        } else {
            false
        }
    }
    
    /**
     * Logs out the current user and clears session data.
     */
    fun logout() {
        currentUser = null
    }
    
    /**
     * Gets the current authenticated user's username.
     * 
     * @return The username of the current user, or empty string if no user is logged in
     */
    fun getCurrentUser(): String {
        return currentUser?.username ?: ""
    }
    
    /**
     * Checks if a user is currently logged in.
     * 
     * @return true if a user is authenticated, false otherwise
     */
    fun isLoggedIn(): Boolean {
        return currentUser?.isAuthenticated == true
    }
}