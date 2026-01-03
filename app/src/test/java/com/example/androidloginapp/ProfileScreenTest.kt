package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll

/**
 * Property-based tests for ProfileScreen functionality.
 * Tests universal properties that should hold across all valid inputs.
 */
class ProfileScreenTest : StringSpec({

    beforeEach {
        // Reset session state before each test
        UserSession.logout()
    }

    "Property 10: Consistencia de datos de usuario en perfil - Feature: android-login-app, Property 10: Para cualquier usuario autenticado, el nombre mostrado en el perfil debe coincidir exactamente con el nombre usado en el login" {
        checkAll<String, String>(
            iterations = 100,
            Arb.string(minSize = 1, maxSize = 50), // Non-empty username
            Arb.string(minSize = 1, maxSize = 50)  // Non-empty password
        ) { username, password ->
            // Given: A user logs in with specific credentials
            val loginResult = UserSession.login(username, password)
            
            // When: Login is successful
            if (loginResult) {
                // Then: The username retrieved from session should match exactly the login username
                val profileUsername = UserSession.getCurrentUser()
                profileUsername shouldBe username
                
                // And: The user should be authenticated
                UserSession.isLoggedIn() shouldBe true
                
                // And: Multiple calls should return consistent data
                repeat(5) {
                    UserSession.getCurrentUser() shouldBe username
                    UserSession.getCurrentUser() shouldBe profileUsername
                }
            }
            
            // Clean up for next iteration
            UserSession.logout()
        }
    }

})