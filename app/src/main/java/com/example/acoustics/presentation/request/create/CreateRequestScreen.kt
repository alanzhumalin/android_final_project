package com.example.acoustics.presentation.request.create
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.acoustics.presentation.product.components.SectionCard
import com.example.acoustics.presentation.request.create.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRequestScreen(
    selectedProductIds: List<Long>,
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: CreateRequestViewModel = hiltViewModel()
) {
    val state = viewModel.state.value

    LaunchedEffect(selectedProductIds) {
        viewModel.load(selectedProductIds)
    }

    LaunchedEffect(state.success) {
        if (state.success) onSuccess()
    }

    val total by remember(state.products, state.counts) {
        derivedStateOf {
            state.products.sumOf { p ->
                val c = state.counts[p.id] ?: 1
                (p.price.toLong() * c.toLong())
            }
        }
    }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                title = { Text("Create request", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            if (!state.isLoading && state.products.isNotEmpty()) {
                TotalBar(
                    total = total,
                    onSubmit = viewModel::submit,
                    isLoading = false
                )
            }
        }
    ) { padding ->

        when {
            state.isLoading -> {
                Box(
                    Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.Blue
                    )
                }
            }

            state.error != null && state.products.isEmpty() -> {
                Box(
                    Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(state.error, color = MaterialTheme.colorScheme.error)
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 12.dp,
                        bottom = 110.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    item {
                        SectionCard (title = "Delivery") {
                            CityDropdown (
                                cities = state.cities,
                                selected = state.selectedCity?.name.orEmpty(),
                                onSelect = { cityId -> viewModel.onCitySelected(cityId) }
                            )

                            Spacer(Modifier.height(12.dp))

                            OutlinedTextField(
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                    cursorColor = MaterialTheme.colorScheme.primary,
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                                ),
                                shape = RoundedCornerShape(14.dp),
                                value = state.address,
                                onValueChange = viewModel::onAddressChange,
                                label = { Text("Address") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                        }
                    }

                    item {
                        SectionCard(title = "Notes") {
                            OutlinedTextField(
                                shape = RoundedCornerShape(14.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                    cursorColor = MaterialTheme.colorScheme.primary,
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                                ),
                                value = state.comments,
                                onValueChange = viewModel::onCommentsChange,
                                label = { Text("Comments") },
                                modifier = Modifier.fillMaxWidth(),
                                minLines = 2
                            )
                        }
                    }

                    item {
                        Text(
                            text = "Items",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    items(state.products, key = { it.id }) { p ->
                        val count = state.counts[p.id] ?: 1
                        RequestItemCard(
                            product = p,
                            count = count,
                            onDec = { viewModel.dec(p.id) },
                            onInc = { viewModel.inc(p.id) }
                        )
                    }

                    item {
                        state.error?.let {
                            Text(it, color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}
