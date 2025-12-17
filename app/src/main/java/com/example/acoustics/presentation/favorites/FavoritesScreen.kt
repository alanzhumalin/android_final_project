package com.example.acoustics.presentation.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.acoustics.presentation.favorites.components.FavoriteProductCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onCreateRequestClick: (List<Long>) -> Unit = {},
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val state = viewModel.state.value

    val selectedIds = remember { mutableStateMapOf<Long, Boolean>() }
    val selectedCount by remember { derivedStateOf { selectedIds.values.count { it } } }
    val hasSelection by remember { derivedStateOf { selectedCount > 0 } }

    LaunchedEffect(Unit) {
        viewModel.loadFavorites()
    }

    Scaffold(
        containerColor = Color.White,
        topBar = {

            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black
                ),
                title = {
                    Column {
                        Text(
                            text = "Favorites",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = when {
                                state.isLoading -> "Loading…"
                                state.products.isEmpty() -> "No items"
                                selectedCount > 0 -> "Selected: $selectedCount"
                                else -> "Tap checkbox to select items"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            val fabEnabled = hasSelection

            FloatingActionButton(
                onClick = {
                    if (!fabEnabled) return@FloatingActionButton
                    val ids = selectedIds.filterValues { it }.keys.toList()
                    onCreateRequestClick(ids)
                },
                modifier = Modifier.alpha(if (fabEnabled) 1f else 0.45f),
                containerColor = Color.Blue,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Create request"
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(color = Color.Blue, modifier = Modifier.align(Alignment.Center))
                }

                state.products.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Center)
                            .padding(horizontal = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No favorites yet",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Save products you like and find them here ❤️",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 12.dp,
                            bottom = 96.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.products, key = { it.id }) { product ->
                            val checked = selectedIds[product.id] == true

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color.Blue,
                                        checkmarkColor = Color.White,
                                        uncheckedColor = Color.Gray,
                                        disabledCheckedColor = Color.Blue.copy(alpha = 0.4f)
                                    ),
                                    checked = checked,
                                    onCheckedChange = { isChecked ->
                                        selectedIds[product.id] = isChecked
                                    }
                                )

                                Spacer(Modifier.width(10.dp))

                                Box(modifier = Modifier.weight(1f)) {
                                    FavoriteProductCard(
                                        product = product,
                                        onRemoveClick = viewModel::removeFavorite
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
