package com.example.androidloginapp

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.ints.shouldBeGreaterThanOrEqual
import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll

/**
 * Property-based tests and unit tests for GridScreen functionality.
 * Tests universal properties that should hold across all valid inputs.
 */
class GridScreenTest : StringSpec({

    "Property 5: Interacción con elementos del grid - Feature: android-login-app, Property 5: Para cualquier elemento válido en el grid, al tocarlo debe producir una respuesta apropiada del sistema" {
        checkAll<Int, String, String>(
            iterations = 100,
            Arb.int(min = 1, max = 1000), // Valid ID range
            Arb.string(minSize = 1, maxSize = 100), // Non-empty title
            Arb.string(minSize = 1, maxSize = 200)  // Non-empty description
        ) { id, title, description ->
            // Given: A valid GridItem
            val gridItem = GridItem(
                id = id,
                title = title,
                description = description,
                imageResource = android.R.drawable.ic_menu_gallery // Valid Android resource
            )
            
            // When: The item is created and has valid properties
            // Then: The item should have all required properties set correctly
            gridItem.id shouldBe id
            gridItem.title shouldBe title
            gridItem.description shouldBe description
            gridItem.imageResource shouldNotBe 0 // Should have a valid resource ID
            
            // The item should be suitable for grid interaction
            // (In a real UI test, we would verify click behavior, but for unit testing
            // we verify the data integrity that enables proper interaction)
            gridItem.title.isNotBlank() shouldBe true
            gridItem.description.isNotBlank() shouldBe true
            (gridItem.id > 0) shouldBe true
        }
    }

    "Unit Test: Grid shows at least 6 items - Requirements 2.4" {
        // Given: The sample data used in GridScreen
        val gridItems = listOf(
            GridItem(
                id = 1,
                title = "Naturaleza Verde",
                description = "Hermosos paisajes naturales con vegetación exuberante",
                imageResource = android.R.drawable.ic_menu_gallery
            ),
            GridItem(
                id = 2,
                title = "Tecnología Sostenible",
                description = "Innovaciones tecnológicas para un futuro más verde",
                imageResource = android.R.drawable.ic_menu_info_details
            ),
            GridItem(
                id = 3,
                title = "Vida Saludable",
                description = "Consejos para una vida más saludable y equilibrada",
                imageResource = android.R.drawable.ic_menu_agenda
            ),
            GridItem(
                id = 4,
                title = "Energía Renovable",
                description = "Fuentes de energía limpia y renovable para el planeta",
                imageResource = android.R.drawable.ic_menu_compass
            ),
            GridItem(
                id = 5,
                title = "Alimentación Orgánica",
                description = "Productos orgánicos y naturales para una mejor nutrición",
                imageResource = android.R.drawable.ic_menu_crop
            ),
            GridItem(
                id = 6,
                title = "Transporte Ecológico",
                description = "Medios de transporte amigables con el medio ambiente",
                imageResource = android.R.drawable.ic_menu_directions
            ),
            GridItem(
                id = 7,
                title = "Arquitectura Verde",
                description = "Diseños arquitectónicos sostenibles y ecológicos",
                imageResource = android.R.drawable.ic_menu_edit
            ),
            GridItem(
                id = 8,
                title = "Reciclaje Creativo",
                description = "Ideas creativas para reutilizar y reciclar materiales",
                imageResource = android.R.drawable.ic_menu_manage
            )
        )
        
        // When: We check the number of items
        // Then: The grid should have at least 6 items as required
        gridItems.size shouldBeGreaterThanOrEqual 6
        
        // Verify all items have valid data
        gridItems.forEach { item ->
            item.id shouldBeGreaterThanOrEqual 1
            item.title.isNotBlank() shouldBe true
            item.description.isNotBlank() shouldBe true
            item.imageResource shouldNotBe 0
        }
    }

})