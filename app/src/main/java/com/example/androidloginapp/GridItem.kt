package com.example.androidloginapp

/**
 * Data class representing an item in the grid display.
 * Used for displaying objects in the main grid screen with Facebook-style layout.
 * 
 * @param id Unique identifier for the grid item
 * @param title The title/name of the grid item
 * @param description Brief description of the grid item
 * @param imageResource Resource ID for the item's image (drawable resource)
 */
data class GridItem(
    val id: Int,
    val title: String,
    val description: String,
    val imageResource: Int
)