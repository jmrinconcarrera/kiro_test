package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll

/**
 * Property-based tests for UserSession functionality.
 * Tests universal properties that should hold across all valid inputs.
 */
class UserSessionTest : StringSpec({

    beforeEach {
        // Reset session state before each test
        UserSession.logout()
    }

    "Property 4: Persistencia de nombre de usuario en sesión - Feature: android-login-app, Property 4: Para cualquier usuario que se autentique exitosamente, su nombre de usuario debe estar disponible en la sesión para uso posterior" {
        checkAll<String, String>(
            iterations = 100,
            Arb.string(minSize = 1, maxSize = 50), // Non-empty username
            Arb.string(minSize = 1, maxSize = 50)  // Non-empty password
        ) { username, password ->
            // Given: A user attempts to login with valid credentials
            val loginResult = UserSession.login(username, password)
            
            // When: Login is successful
            if (loginResult) {
                // Then: The username should be available in the session
                UserSession.getCurrentUser() shouldBe username
                UserSession.isLoggedIn() shouldBe true
            }
            
            // Clean up for next iteration
            UserSession.logout()
        }
    }

    "Property 11: Persistencia de sesión durante uso - Feature: android-login-app, Property 11: Para cualquier usuario autenticado, la sesión debe mantenerse activa durante toda la navegación por la aplicación" {
        checkAll<String, String>(
            iterations = 100,
            Arb.string(minSize = 1, maxSize = 50), // Non-empty username
            Arb.string(minSize = 1, maxSize = 50)  // Non-empty password
        ) { username, password ->
            // Given: A user logs in successfully
            val loginResult = UserSession.login(username, password)
            
            if (loginResult) {
                // When: Multiple session checks are performed (simulating navigation)
                val initialUser = UserSession.getCurrentUser()
                val initialLoginState = UserSession.isLoggedIn()
                
                // Simulate multiple calls during app navigation
                repeat(10) {
                    UserSession.getCurrentUser() shouldBe username
                    UserSession.isLoggedIn() shouldBe true
                }
                
                // Then: Session should remain consistent throughout
                UserSession.getCurrentUser() shouldBe initialUser
                UserSession.isLoggedIn() shouldBe initialLoginState
                UserSession.getCurrentUser() shouldBe username
                UserSession.isLoggedIn() shouldBe true
            }
            
            // Clean up for next iteration
            UserSession.logout()
        }
    }

})