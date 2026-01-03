package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe

/**
 * Unit tests for data models (User and GridItem).
 * Tests data class creation and properties according to requirements 2.2 and 4.1.
 */
class DataModelsTest : StringSpec({

    "User data class should create instance with username and default authentication state" {
        // Given: A username
        val username = "testuser"
        
        // When: Creating a User with default authentication
        val user = User(username)
        
        // Then: User should have correct properties
        user.username shouldBe username
        user.isAuthenticated shouldBe false
    }

    "User data class should create instance with explicit authentication state" {
        // Given: A username and authentication state
        val username = "authenticateduser"
        val isAuthenticated = true
        
        // When: Creating a User with explicit authentication
        val user = User(username, isAuthenticated)
        
        // Then: User should have correct properties
        user.username shouldBe username
        user.isAuthenticated shouldBe isAuthenticated
    }

    "User data class should support equality comparison" {
        // Given: Two users with same properties
        val user1 = User("testuser", true)
        val user2 = User("testuser", true)
        val user3 = User("differentuser", true)
        
        // Then: Equal users should be equal, different users should not be equal
        user1 shouldBe user2
        user1 shouldNotBe user3
    }

    "GridItem data class should create instance with all properties" {
        // Given: GridItem properties
        val id = 1
        val title = "Test Item"
        val description = "This is a test item description"
        val imageResource = android.R.drawable.ic_menu_gallery
        
        // When: Creating a GridItem
        val gridItem = GridItem(id, title, description, imageResource)
        
        // Then: GridItem should have correct properties
        gridItem.id shouldBe id
        gridItem.title shouldBe title
        gridItem.description shouldBe description
        gridItem.imageResource shouldBe imageResource
    }

    "GridItem data class should support equality comparison" {
        // Given: Two grid items with same properties
        val item1 = GridItem(1, "Title", "Description", android.R.drawable.ic_menu_gallery)
        val item2 = GridItem(1, "Title", "Description", android.R.drawable.ic_menu_gallery)
        val item3 = GridItem(2, "Different Title", "Different Description", android.R.drawable.ic_menu_camera)
        
        // Then: Equal items should be equal, different items should not be equal
        item1 shouldBe item2
        item1 shouldNotBe item3
    }

    "GridItem data class should handle empty strings appropriately" {
        // Given: GridItem with empty strings
        val gridItem = GridItem(0, "", "", 0)
        
        // Then: GridItem should accept empty strings
        gridItem.title shouldBe ""
        gridItem.description shouldBe ""
        gridItem.id shouldBe 0
        gridItem.imageResource shouldBe 0
    }

    "User data class should handle empty username" {
        // Given: Empty username
        val user = User("")
        
        // Then: User should accept empty username
        user.username shouldBe ""
        user.isAuthenticated shouldBe false
    }
})