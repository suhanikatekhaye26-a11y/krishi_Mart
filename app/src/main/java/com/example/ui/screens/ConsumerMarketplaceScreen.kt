package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.CropCategory
import com.example.data.model.UserRole
import com.example.ui.components.AppHeader
import com.example.ui.components.CropCard
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.BackgroundLight
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.ForestGreenPrimary
import com.example.ui.theme.HarvestGold
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.PaleGreenContainer
import com.example.ui.theme.SoftGreenCard
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.FarmViewModel
import com.example.ui.viewmodel.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsumerMarketplaceScreen(
    viewModel: FarmViewModel,
    modifier: Modifier = Modifier
) {
    val crops by viewModel.filteredCrops.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val onlyPreBooking by viewModel.filterOnlyPreBooking.collectAsStateWithLifecycle()
    val consumerOrders by viewModel.consumerOrders.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            AppHeader(
                currentRole = UserRole.CONSUMER,
                onSwitchRole = { viewModel.switchRole(it) },
                onProfileClick = { viewModel.navigateTo(Screen.PROFILE) }
            )
        },
        containerColor = BackgroundLight,
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Consumer Banner
            item {
                ConsumerHeroBanner(
                    consumerName = "Demo Consumer",
                    location = "Dharampeth, Nagpur",
                    activeOrdersCount = consumerOrders.size,
                    onViewOrders = {
                        if (consumerOrders.isNotEmpty()) {
                            viewModel.selectOrderForTracking(consumerOrders.first().orderId)
                        } else {
                            viewModel.navigateTo(Screen.PROFILE)
                        }
                    }
                )
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    placeholder = {
                        Text(
                            "Search fresh crops, farms, or Nagpur locations...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = ForestGreenPrimary)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = ForestGreenPrimary,
                        unfocusedBorderColor = OutlineBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("consumer_search_bar"),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )
            }

            // Category and Pre-booking filter chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null && !onlyPreBooking,
                            onClick = {
                                viewModel.setCategoryFilter(null)
                                if (onlyPreBooking) viewModel.togglePreBookingFilter()
                            },
                            label = { Text("All Produce", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)) },
                            shape = RoundedCornerShape(100.dp),
                            border = BorderStroke(1.dp, if (selectedCategory == null && !onlyPreBooking) ForestGreenPrimary else OutlineBorder),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ForestGreenPrimary,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White,
                                labelColor = TextPrimary
                            )
                        )
                    }

                    item {
                        FilterChip(
                            selected = onlyPreBooking,
                            onClick = { viewModel.togglePreBookingFilter() },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.CalendarMonth,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = if (onlyPreBooking) Color.White else HarvestGold
                                )
                            },
                            label = { Text("Pre-Book Harvest", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)) },
                            shape = RoundedCornerShape(100.dp),
                            border = BorderStroke(1.dp, if (onlyPreBooking) HarvestGold else OutlineBorder),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HarvestGold,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White,
                                labelColor = TextPrimary
                            )
                        )
                    }

                    items(CropCategory.entries) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { viewModel.setCategoryFilter(category) },
                            label = { Text(category.name.replace("_", " & "), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)) },
                            shape = RoundedCornerShape(100.dp),
                            border = BorderStroke(1.dp, if (selectedCategory == category) ForestGreenPrimary else OutlineBorder),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ForestGreenPrimary,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White,
                                labelColor = TextPrimary
                            )
                        )
                    }
                }
            }

            // Section Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "DIRECT FARM MARKETPLACE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            ),
                            color = TextSecondary
                        )
                        Text(
                            text = "Fresh harvest directly from verified local growers",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = TextSecondary
                        )
                    }
                    Text(
                        text = "${crops.size} Available",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = ForestGreenPrimary
                    )
                }
            }

            // Crop Cards List
            if (crops.isEmpty()) {
                item {
                    EmptyStateCard(
                        title = "No Crops Found",
                        message = "No crops matching '$searchQuery'. Try clearing filters or searching for 'Tomato' or 'Orange'."
                    )
                }
            } else {
                items(crops, key = { it.id }) { crop ->
                    CropCard(
                        crop = crop,
                        onCardClick = { viewModel.selectCrop(crop.id) },
                        onActionClick = { viewModel.selectCrop(crop.id) },
                        actionButtonLabel = if (crop.isPreBookingAvailable && !crop.isHarvested) "Pre-Book Harvest" else "Order Direct"
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun ConsumerHeroBanner(
    consumerName: String,
    location: String,
    activeOrdersCount: Int,
    onViewOrders: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, OutlineBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(PaleGreenContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Eco,
                            contentDescription = null,
                            tint = ForestGreenPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Direct Farm-to-Consumer",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = TextPrimary
                        )
                        Text(
                            text = "Location: $location",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                            color = TextSecondary
                        )
                    }
                }

                if (activeOrdersCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(100.dp),
                        color = PaleGreenContainer,
                        modifier = Modifier.clickable { onViewOrders() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalShipping,
                                contentDescription = null,
                                tint = ForestGreenDark,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$activeOrdersCount Orders",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ForestGreenDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SoftGreenCard,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = ForestGreenPrimary,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "100% Direct From Farm Gate",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = TextPrimary
                        )
                    }

                    Text(
                        text = "Zero Middlemen Markups",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = ForestGreenPrimary
                    )
                }
            }
        }
    }
}
