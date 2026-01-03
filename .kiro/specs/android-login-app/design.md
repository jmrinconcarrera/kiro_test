# Design Document

## Overview

Esta aplicación Android implementa un sistema de autenticación básico con navegación entre tres pantallas principales: Login, Grid de objetos, y Perfil de usuario. La aplicación utiliza Jetpack Compose para la interfaz de usuario y sigue un esquema de colores verdes con un diseño inspirado en Facebook, manteniendo los patrones de Material Design 3.

## Architecture

### Patrón Arquitectónico
- **MVVM (Model-View-ViewModel)**: Para separación clara de responsabilidades
- **Jetpack Compose**: Para interfaz de usuario declarativa
- **Navigation Compose**: Para manejo de navegación entre composables
- **Single Activity**: Una actividad principal con múltiples composables

### Design System
- **Esquema de colores**: Tonos verdes como color primario
- **Inspiración**: Diseño similar a Facebook con cards, feed-style layout
- **Tipografía**: Material Design 3 con énfasis en legibilidad

### Flujo de Navegación
```
LoginScreen → GridScreen ↔ ProfileScreen
     ↑              ↓
     └──────────────┘
```

## Components and Interfaces

### 1. MainActivity
- **Responsabilidad**: Actividad contenedora principal
- **Componentes**: 
  - NavHost para navegación con Compose
  - Scaffold con TopAppBar (visible solo después del login)

### 2. LoginScreen (Composable)
- **Responsabilidad**: Autenticación de usuario
- **Componentes**:
  - Surface con fondo verde claro
  - Column centrada con logo/título
  - OutlinedTextField para nombre de usuario (bordes verdes)
  - OutlinedTextField para contraseña con visualToggle (bordes verdes)
  - Button con fondo verde oscuro para iniciar sesión
  - Text para mensajes de error en rojo suave
  - Card elevada con esquinas redondeadas (estilo Facebook)
- **Estilo Facebook**:
  - Fondo blanco con acentos verdes
  - Botón principal prominente y redondeado
  - Campos de texto con bordes suaves
- **Validaciones**:
  - Campos no vacíos
  - Credenciales válidas (simuladas)

### 3. GridScreen (Composable)
- **Responsabilidad**: Pantalla principal con grid de objetos (estilo feed de Facebook)
- **Componentes**:
  - LazyVerticalGrid con GridCells.Fixed(2)
  - Card para cada elemento con elevación y esquinas redondeadas
  - Cada card incluye imagen, título, descripción (estilo post de Facebook)
  - FloatingActionButton verde para acciones
  - Scaffold con TopAppBar verde y NavigationDrawer
  - Dividers sutiles entre elementos
- **Estilo Facebook**:
  - Cards con sombras suaves
  - Espaciado generoso entre elementos
  - Imágenes con esquinas redondeadas
  - Texto con jerarquía clara (título bold, descripción regular)
- **Datos**: Lista de objetos de ejemplo con imagen y texto

### 4. ProfileScreen (Composable)
- **Responsabilidad**: Mostrar información del usuario (estilo perfil de Facebook)
- **Componentes**:
  - Surface con fondo verde muy claro
  - Card principal con información del usuario
  - AsyncImage circular para avatar (placeholder verde)
  - Text para nombre de usuario (tipografía prominente)
  - Card secundaria para información adicional
  - Column para layout vertical con espaciado Facebook-style
- **Estilo Facebook**:
  - Avatar circular prominente
  - Nombre en tipografía bold
  - Cards con información organizada
  - Colores verdes suaves para acentos

### 5. UserSession (Singleton)
- **Responsabilidad**: Gestión de sesión de usuario
- **Métodos**:
  - `login(username, password): Boolean`
  - `logout(): void`
  - `getCurrentUser(): String`
  - `isLoggedIn(): Boolean`

### 6. Navigation Setup
- **Responsabilidad**: Configuración de navegación con Compose
- **Componentes**:
  - NavController
  - NavHost con rutas definidas
  - NavigationDrawer para menú lateral

## Data Models

### Color Scheme
```kotlin
object AppColors {
    val Primary = Color(0xFF2E7D32)        // Verde oscuro
    val PrimaryVariant = Color(0xFF1B5E20)  // Verde muy oscuro
    val Secondary = Color(0xFF66BB6A)       // Verde medio
    val SecondaryVariant = Color(0xFF4CAF50) // Verde claro
    val Background = Color(0xFFF1F8E9)      // Verde muy claro
    val Surface = Color(0xFFFFFFFF)         // Blanco
    val OnPrimary = Color(0xFFFFFFFF)       // Blanco sobre verde
    val OnSecondary = Color(0xFF000000)     // Negro sobre verde claro
    val OnBackground = Color(0xFF1B5E20)    // Verde oscuro sobre fondo
    val OnSurface = Color(0xFF2E2E2E)       // Gris oscuro sobre superficie
    val Error = Color(0xFFD32F2F)           // Rojo para errores
}
```

### Facebook-Inspired Design Elements
```kotlin
object FacebookStyleElements {
    val CardElevation = 4.dp
    val CardCornerRadius = 12.dp
    val ButtonCornerRadius = 8.dp
    val AvatarSize = 80.dp
    val PostImageCornerRadius = 8.dp
    val StandardPadding = 16.dp
    val SmallPadding = 8.dp
    val LargePadding = 24.dp
}
```

### User
```kotlin
data class User(
    val username: String,
    val isAuthenticated: Boolean = false
)
```

### GridItem
```kotlin
data class GridItem(
    val id: Int,
    val title: String,
    val description: String,
    val imageResource: Int
)
```

### Navigation State
```kotlin
sealed class NavigationState {
    object Login : NavigationState()
    object Grid : NavigationState()
    object Profile : NavigationState()
}
```

## Correctness Properties

*Una propiedad es una característica o comportamiento que debe mantenerse verdadero en todas las ejecuciones válidas del sistema - esencialmente, una declaración formal sobre lo que el sistema debe hacer. Las propiedades sirven como puente entre especificaciones legibles por humanos y garantías de corrección verificables por máquina.*

### Property 1: Autenticación válida navega al grid
*Para cualquier* combinación válida de nombre de usuario y contraseña, cuando se realiza el login, el sistema debe navegar a la pantalla del grid
**Validates: Requirements 1.2, 2.1**

### Property 2: Credenciales inválidas mantienen en login
*Para cualquier* combinación inválida de credenciales, el intento de login debe mostrar error y mantener al usuario en la pantalla de login
**Validates: Requirements 1.3**

### Property 3: Campos vacíos requieren validación
*Para cualquier* combinación de campos vacíos (usuario, contraseña, o ambos), el sistema debe mostrar mensaje de campos requeridos
**Validates: Requirements 1.4**

### Property 4: Persistencia de nombre de usuario en sesión
*Para cualquier* usuario que se autentique exitosamente, su nombre de usuario debe estar disponible en la sesión para uso posterior
**Validates: Requirements 1.5, 5.2**

### Property 5: Interacción con elementos del grid
*Para cualquier* elemento válido en el grid, al tocarlo debe producir una respuesta apropiada del sistema
**Validates: Requirements 2.3**

### Property 6: Accesibilidad del grid desde menú
*Para cualquier* pantalla post-login, el grid debe ser accesible a través del menú de navegación
**Validates: Requirements 2.5**

### Property 7: Menú visible en pantallas post-login
*Para cualquier* pantalla después del login (Grid o Profile), el menú de navegación debe estar visible y accesible
**Validates: Requirements 3.1**

### Property 8: Navegación por menú funcional
*Para cualquier* opción válida del menú, seleccionarla debe navegar a la pantalla correspondiente
**Validates: Requirements 3.4, 4.4**

### Property 9: Indicador visual de pantalla activa
*Para cualquier* pantalla activa, el menú debe indicar visualmente cuál pantalla está siendo mostrada
**Validates: Requirements 3.5**

### Property 10: Consistencia de datos de usuario en perfil
*Para cualquier* usuario autenticado, el nombre mostrado en el perfil debe coincidir exactamente con el nombre usado en el login
**Validates: Requirements 4.1, 4.3**

### Property 11: Persistencia de sesión durante uso
*Para cualquier* usuario autenticado, la sesión debe mantenerse activa durante toda la navegación por la aplicación
**Validates: Requirements 5.1**

## Error Handling

### Autenticación
- **Credenciales inválidas**: Mostrar mensaje de error claro sin revelar información específica
- **Campos vacíos**: Validación en tiempo real con mensajes descriptivos
- **Errores de red**: Manejo graceful con reintentos automáticos

### Navegación
- **Estados inválidos**: Prevenir navegación a pantallas sin autenticación
- **Back button**: Manejo apropiado del botón atrás en cada pantalla
- **Deep links**: Validación de estado de sesión antes de mostrar contenido

### Datos
- **Sesión expirada**: Redirección automática al login
- **Datos faltantes**: Valores por defecto y placeholders apropiados

## Testing Strategy

### Dual Testing Approach
La aplicación utilizará tanto pruebas unitarias como pruebas basadas en propiedades para cobertura completa:

- **Unit tests**: Verificarán ejemplos específicos, casos edge, y condiciones de error
- **Property tests**: Verificarán propiedades universales a través de todos los inputs posibles
- Ambos tipos son complementarios y necesarios para cobertura integral

### Property-Based Testing Configuration
- **Framework**: Utilizaremos Kotest Property Testing para Android/Kotlin
- **Iteraciones mínimas**: 100 iteraciones por prueba de propiedad
- **Etiquetado**: Cada prueba referenciará su propiedad del documento de diseño
- **Formato de etiqueta**: **Feature: android-login-app, Property {number}: {property_text}**

### Unit Testing Balance
- Las pruebas unitarias se enfocarán en:
  - Ejemplos específicos que demuestren comportamiento correcto
  - Puntos de integración entre componentes
  - Casos edge y condiciones de error
- Las pruebas de propiedades se enfocarán en:
  - Propiedades universales que se mantienen para todos los inputs
  - Cobertura integral de inputs a través de randomización

### Testing Framework Stack
- **Unit Testing**: JUnit 4/5 con AndroidX Test
- **Property Testing**: Kotest Property Testing
- **UI Testing**: Compose Testing para pruebas de interfaz
- **Mocking**: MockK para objetos mock en Kotlin
- **Compose Testing**: ComposeTestRule para testing de composables