package com.example.androidloginapp

/**
 * Data class representing a user in the application.
 * 
 * @param username The user's username
 * @param isAuthenticated Whether the user is currently authenticated
 */
data class User(
    val username: String,
    val isAuthenticated: Boolean = false
)