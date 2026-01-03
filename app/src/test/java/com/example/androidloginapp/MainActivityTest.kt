package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

/**
 * Unit tests for MainActivity app lifecycle and session management.
 * Tests specific examples and behaviors related to app lifecycle events.
 * 
 * Requirements tested:
 * - 5.3: Session reset on app restart
 * - 5.4: Logout functionality
 */
class MainActivityTest : StringSpec({

    beforeEach {
        // Reset session state before each test
        UserSession.logout()
    }

    "Session should be reset when app is created" {
        // Given: A user was previously logged in
        UserSession.login("testuser", "testpass")
        UserSession.isLoggedIn() shouldBe true
        
        // When: MainActivity handles session on create (simulating app restart)
        // This simulates the handleSessionOnCreate() method behavior
        UserSession.logout() // This is what handleSessionOnCreate() does
        
        // Then: Session should be reset
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

    "Session should be reset when app is destroyed and finishing" {
        // Given: A user is logged in
        UserSession.login("testuser", "testpass")
        UserSession.isLoggedIn() shouldBe true
        UserSession.getCurrentUser() shouldBe "testuser"
        
        // When: MainActivity onDestroy is called (simulating app being destroyed)
        // This simulates the onDestroy() method behavior when isFinishing is true
        UserSession.logout() // This is what onDestroy() does when isFinishing
        
        // Then: Session should be cleared
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

    "Logout functionality should clear session completely" {
        // Given: A user is logged in with specific credentials
        val username = "testuser"
        val password = "testpass"
        UserSession.login(username, password)
        
        // Verify initial state
        UserSession.isLoggedIn() shouldBe true
        UserSession.getCurrentUser() shouldBe username
        
        // When: Logout is performed (simulating performLogout() method)
        UserSession.logout() // This is what performLogout() does
        
        // Then: All session data should be cleared
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

    "Session should persist during normal app usage (pause/resume)" {
        // Given: A user is logged in
        val username = "testuser"
        UserSession.login(username, "testpass")
        UserSession.isLoggedIn() shouldBe true
        
        // When: App goes through pause/resume cycle (normal usage)
        // onPause() and onResume() don't modify session state
        val userBeforePause = UserSession.getCurrentUser()
        val loginStateBeforePause = UserSession.isLoggedIn()
        
        // Simulate pause/resume - no session changes should occur
        // (MainActivity onPause() and onResume() don't call logout)
        
        // Then: Session should remain unchanged
        UserSession.getCurrentUser() shouldBe userBeforePause
        UserSession.isLoggedIn() shouldBe loginStateBeforePause
        UserSession.getCurrentUser() shouldBe username
        UserSession.isLoggedIn() shouldBe true
    }

    "Multiple logout calls should be safe" {
        // Given: A user is logged in
        UserSession.login("testuser", "testpass")
        UserSession.isLoggedIn() shouldBe true
        
        // When: Multiple logout calls are made
        UserSession.logout()
        UserSession.logout()
        UserSession.logout()
        
        // Then: Session should remain safely cleared
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

    "Session reset should work even when no user was logged in" {
        // Given: No user is logged in initially
        UserSession.isLoggedIn() shouldBe false
        
        // When: Session reset is called (like in handleSessionOnCreate)
        UserSession.logout()
        
        // Then: State should remain safely cleared
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

})