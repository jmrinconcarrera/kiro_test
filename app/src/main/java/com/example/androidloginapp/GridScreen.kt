package com.example.androidloginapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidloginapp.ui.theme.AppColors
import com.example.androidloginapp.ui.theme.FacebookStyleElements

/**
 * GridScreen composable with Facebook-style feed layout.
 * Displays a grid of items with green color scheme and Facebook-inspired design.
 * 
 * @param onItemClick Callback function called when a grid item is clicked
 * @param onFabClick Callback function called when the FloatingActionButton is clicked
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GridScreen(
    onItemClick: (GridItem) -> Unit = {},
    onFabClick: () -> Unit = {}
) {
    // Sample data for the grid - at least 6 items as required
    val gridItems = remember {
        listOf(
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
    }

    Scaffold(
        containerColor = AppColors.Background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onFabClick,
                containerColor = AppColors.Primary,
                contentColor = AppColors.OnPrimary,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar nuevo elemento",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(FacebookStyleElements.SmallPadding),
            horizontalArrangement = Arrangement.spacedBy(FacebookStyleElements.SmallPadding),
            verticalArrangement = Arrangement.spacedBy(FacebookStyleElements.SmallPadding)
        ) {
            items(gridItems) { item ->
                GridItemCard(
                    item = item,
                    onClick = { onItemClick(item) }
                )
            }
        }
    }
}

/**
 * Individual grid item card with Facebook-style design.
 * 
 * @param item The GridItem data to display
 * @param onClick Callback function called when the card is clicked
 */
@Composable
private fun GridItemCard(
    item: GridItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = FacebookStyleElements.CardElevation),
        shape = RoundedCornerShape(FacebookStyleElements.CardCornerRadius),
        colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image section
            Image(
                painter = painterResource(id = item.imageResource),
                contentDescription = item.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(
                        topStart = FacebookStyleElements.PostImageCornerRadius,
                        topEnd = FacebookStyleElements.PostImageCornerRadius
                    )),
                contentScale = ContentScale.Crop
            )
            
            // Content section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(FacebookStyleElements.StandardPadding)
            ) {
                // Title
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.OnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                
                // Description
                Text(
                    text = item.description,
                    fontSize = 14.sp,
                    color = AppColors.OnSurface.copy(alpha = 0.7f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 18.sp
                )
                
                Spacer(modifier = Modifier.height(FacebookStyleElements.SmallPadding))
                
                // Green accent divider
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 2.dp,
                    color = AppColors.Secondary.copy(alpha = 0.3f)
                )
            }
        }
    }
}