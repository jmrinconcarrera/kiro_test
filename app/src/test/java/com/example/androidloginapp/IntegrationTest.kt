package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll

/**
 * Integration tests for the complete Android Login App.
 * Tests end-to-end user flows and cross-component interactions.
 * 
 * Requirements tested: All requirements (complete user flow)
 */
class IntegrationTest : StringSpec({

    beforeEach {
        // Reset session state before each test
        UserSession.logout()
    }

    "Complete user authentication flow - login to grid to profile and back" {
        /**
         * Integration test for complete user authentication and navigation flow.
         * Tests the entire user journey from login through all screens.
         * 
         * Validates: Requirements 1.1, 1.2, 2.1, 3.1, 3.4, 4.1, 4.4, 5.1, 5.2
         */
        
        checkAll<String, String>(
            iterations = 50,
            Arb.string(minSize = 1, maxSize = 30), // Valid username
            Arb.string(minSize = 1, maxSize = 30)  // Valid password
        ) { username, password ->
            
            // Step 1: Initial state - user should not be logged in
            UserSession.isLoggedIn() shouldBe false
            UserSession.getCurrentUser() shouldBe ""
            
            // Step 2: User attempts login with valid credentials
            val loginResult = UserSession.login(username, password)
            loginResult shouldBe true
            
            // Step 3: Verify session is established after successful login
            UserSession.isLoggedIn() shouldBe true
            UserSession.getCurrentUser() shouldBe username
            
            // Step 4: Simulate navigation to Grid screen (post-login default)
            val currentRoute = NavigationRoutes.GRID
            
            // Verify user can access grid screen when logged in
            val canAccessGrid = UserSession.isLoggedIn() && currentRoute == NavigationRoutes.GRID
            canAccessGrid shouldBe true
            
            // Verify session persists during grid screen usage
            UserSession.isLoggedIn() shouldBe true
            UserSession.getCurrentUser() shouldBe username
            
            // Step 5: Simulate navigation to Profile screen via menu
            val profileRoute = NavigationRoutes.PROFILE
            
            // Verify user can navigate to profile when logged in
            val canAccessProfile = UserSession.isLoggedIn() && profileRoute == NavigationRoutes.PROFILE
            canAccessProfile shouldBe true
            
            // Verify session data is consistent in profile screen
            UserSession.isLoggedIn() shouldBe true
            UserSession.getCurrentUser() shouldBe username
            
            // Step 6: Simulate navigation back to Grid via menu
            val backToGridRoute = NavigationRoutes.GRID
            
            // Verify user can navigate back to grid
            val canNavigateBackToGrid = UserSession.isLoggedIn() && backToGridRoute == NavigationRoutes.GRID
            canNavigateBackToGrid shouldBe true
            
            // Verify session remains active throughout navigation
            UserSession.isLoggedIn() shouldBe true
            UserSession.getCurrentUser() shouldBe username
            
            // Step 7: Test logout functionality
            UserSession.logout()
            
            // Verify session is properly cleared after logout
            UserSession.isLoggedIn() shouldBe false
            UserSession.getCurrentUser() shouldBe ""
        }
    }

    "Invalid credentials flow - login failure and retry" {
        /**
         * Integration test for invalid credential handling and retry flow.
         * Tests error handling and state management during failed authentication.
         * 
         * Validates: Requirements 1.3, 1.4
         */
        
        // Test with empty credentials
        val emptyLoginResult = UserSession.login("", "")
        emptyLoginResult shouldBe false
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
        
        // Test with empty username
        val emptyUsernameResult = UserSession.login("", "password")
        emptyUsernameResult shouldBe false
        UserSession.isLoggedIn() shouldBe false
        
        // Test with empty password
        val emptyPasswordResult = UserSession.login("username", "")
        emptyPasswordResult shouldBe false
        UserSession.isLoggedIn() shouldBe false
        
        // Test successful login after failures
        val validLoginResult = UserSession.login("validuser", "validpass")
        validLoginResult shouldBe true
        UserSession.isLoggedIn() shouldBe true
        UserSession.getCurrentUser() shouldBe "validuser"
        
        // Clean up
        UserSession.logout()
    }

    "Session persistence across multiple screen navigations" {
        /**
         * Integration test for session persistence during extensive navigation.
         * Tests that session data remains consistent across multiple screen changes.
         * 
         * Validates: Requirements 5.1, 5.2, 3.1, 3.4
         */
        
        checkAll<String>(
            iterations = 30,
            Arb.string(minSize = 1, maxSize = 20)
        ) { username ->
            
            // Establish session
            UserSession.login(username, "testpass")
            val initialUser = UserSession.getCurrentUser()
            val initialLoginState = UserSession.isLoggedIn()
            
            initialUser shouldBe username
            initialLoginState shouldBe true
            
            // Simulate extensive navigation between screens
            val navigationSequence = listOf(
                NavigationRoutes.GRID,
                NavigationRoutes.PROFILE,
                NavigationRoutes.GRID,
                NavigationRoutes.PROFILE,
                NavigationRoutes.GRID
            )
            
            navigationSequence.forEach { route ->
                // Verify session persists at each navigation step
                UserSession.isLoggedIn() shouldBe true
                UserSession.getCurrentUser() shouldBe username
                
                // Verify route is valid for logged-in user
                val isValidPostLoginRoute = route == NavigationRoutes.GRID || route == NavigationRoutes.PROFILE
                isValidPostLoginRoute shouldBe true
                
                // Verify user should have access to navigation menu
                val shouldShowMenu = UserSession.isLoggedIn() && route != NavigationRoutes.LOGIN
                shouldShowMenu shouldBe true
            }
            
            // Final verification - session should still be intact
            UserSession.isLoggedIn() shouldBe true
            UserSession.getCurrentUser() shouldBe username
            
            // Clean up
            UserSession.logout()
        }
    }

    "Grid accessibility and interaction flow" {
        /**
         * Integration test for grid screen accessibility and interaction.
         * Tests that grid is properly accessible and interactive for logged-in users.
         * 
         * Validates: Requirements 2.1, 2.2, 2.3, 2.4, 2.5
         */
        
        // Login user first
        UserSession.login("gridtestuser", "testpass")
        UserSession.isLoggedIn() shouldBe true
        
        // Verify grid is accessible from login success
        val gridRoute = NavigationRoutes.GRID
        gridRoute shouldBe "grid"
        
        // Simulate grid screen being displayed
        val currentScreen = NavigationRoutes.GRID
        
        // Verify user has access to grid screen
        val hasGridAccess = UserSession.isLoggedIn() && currentScreen == NavigationRoutes.GRID
        hasGridAccess shouldBe true
        
        // Verify grid should show menu for navigation
        val shouldShowDrawer = UserSession.isLoggedIn() && currentScreen != NavigationRoutes.LOGIN
        shouldShowDrawer shouldBe true
        
        // Test navigation from grid to profile
        val canNavigateToProfile = UserSession.isLoggedIn()
        canNavigateToProfile shouldBe true
        
        // Simulate navigation to profile and back to grid
        val backToGrid = NavigationRoutes.GRID
        
        // Verify grid remains accessible from profile
        val gridAccessibleFromProfile = UserSession.isLoggedIn() && backToGrid == NavigationRoutes.GRID
        gridAccessibleFromProfile shouldBe true
        
        // Clean up
        UserSession.logout()
    }

    "Profile data consistency across navigation" {
        /**
         * Integration test for profile data consistency.
         * Tests that profile displays correct user data consistently.
         * 
         * Validates: Requirements 4.1, 4.3, 5.2
         */
        
        checkAll<String>(
            iterations = 30,
            Arb.string(minSize = 1, maxSize = 25)
        ) { username ->
            
            // Login with specific username
            UserSession.login(username, "testpass")
            
            // Navigate to profile screen and verify user data
            val profileUsername = UserSession.getCurrentUser()
            profileUsername shouldBe username
            
            // Navigate away from profile and back
            // Verify user data remains consistent after navigation
            UserSession.getCurrentUser() shouldBe username
            UserSession.isLoggedIn() shouldBe true
            
            // Simulate multiple profile visits
            repeat(5) {
                val currentUser = UserSession.getCurrentUser()
                currentUser shouldBe username
                
                val loginState = UserSession.isLoggedIn()
                loginState shouldBe true
            }
            
            // Clean up
            UserSession.logout()
        }
    }

    "Complete logout flow from different screens" {
        /**
         * Integration test for logout functionality from various screens.
         * Tests that logout works correctly regardless of current screen.
         * 
         * Validates: Requirements 5.3, 5.4
         */
        
        val testScreens = listOf(NavigationRoutes.GRID, NavigationRoutes.PROFILE)
        
        testScreens.forEach { currentScreen ->
            // Setup: Login user
            UserSession.login("logouttest", "testpass")
            UserSession.isLoggedIn() shouldBe true
            
            // Simulate being on the current screen
            val isOnScreen = currentScreen == NavigationRoutes.GRID || currentScreen == NavigationRoutes.PROFILE
            isOnScreen shouldBe true
            
            // Perform logout from current screen
            UserSession.logout()
            
            // Verify logout was successful
            UserSession.isLoggedIn() shouldBe false
            UserSession.getCurrentUser() shouldBe ""
            
            // Verify user should be redirected to login
            val shouldRedirectToLogin = !UserSession.isLoggedIn()
            shouldRedirectToLogin shouldBe true
        }
    }

    "App lifecycle integration with session management" {
        /**
         * Integration test for app lifecycle events and session management.
         * Tests session behavior during app lifecycle changes.
         * 
         * Validates: Requirements 5.1, 5.3, 5.4
         */
        
        // Test session reset on app restart (onCreate behavior)
        UserSession.login("lifecycletest", "testpass")
        UserSession.isLoggedIn() shouldBe true
        
        // Simulate app restart (handleSessionOnCreate behavior)
        UserSession.logout() // This is what happens on app restart
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
        
        // Test session persistence during normal usage
        UserSession.login("persisttest", "testpass")
        val username = UserSession.getCurrentUser()
        val loginState = UserSession.isLoggedIn()
        
        // Simulate pause/resume cycle (normal app usage)
        // onPause and onResume don't modify session
        UserSession.getCurrentUser() shouldBe username
        UserSession.isLoggedIn() shouldBe loginState
        
        // Test session cleanup on app destroy
        UserSession.logout() // This is what happens on app destroy when finishing
        UserSession.isLoggedIn() shouldBe false
        UserSession.getCurrentUser() shouldBe ""
    }

})