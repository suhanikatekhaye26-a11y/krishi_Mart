package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.CropCategory
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.BackgroundLight
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.ForestGreenPrimary
import com.example.ui.theme.HarvestGold
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.PaleGreenContainer
import com.example.ui.theme.SoftGreenCard
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.FarmViewModel
import com.example.ui.viewmodel.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCropScreen(
    viewModel: FarmViewModel,
    modifier: Modifier = Modifier
) {
    val aiPriceRec by viewModel.aiPriceRecommendation.collectAsStateWithLifecycle()
    val aiQualityResult by viewModel.aiQualityAnalysis.collectAsStateWithLifecycle()
    val isAnalyzing by viewModel.isAnalyzingAI.collectAsStateWithLifecycle()

    var cropName by remember { mutableStateOf("Fresh Organic Tomatoes (Desi Hybrid)") }
    var selectedCategory by remember { mutableStateOf(CropCategory.VEGETABLES) }
    var quantityKgText by remember { mutableStateOf("500") }
    var harvestDateText by remember { mutableStateOf("28 August 2026") }
    var farmerPriceText by remember { mutableStateOf("30") }
    var descriptionText by remember { mutableStateOf("Naturally ripened on vine, zero chemical spray, direct from Patil farm gate.") }
    var enablePreBooking by remember { mutableStateOf(true) }
    var isOrganic by remember { mutableStateOf(true) }
    var selectedDrawableName by remember { mutableStateOf("img_crop_tomatoes") }

    val quickCropSuggestions = listOf(
        Triple("Fresh Organic Tomatoes", CropCategory.VEGETABLES, "img_crop_tomatoes"),
        Triple("Nagpur Sweet Oranges", CropCategory.FRUITS, "img_crop_oranges"),
        Triple("Sharbati Whole Wheat", CropCategory.GRAINS_PULSES, "img_crop_wheat"),
        Triple("Nashik Red Onions", CropCategory.VEGETABLES, "img_crop_tomatoes"),
        Triple("Green Bell Peppers", CropCategory.VEGETABLES, "img_crop_tomatoes")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "List My Crop Directly",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(Screen.FARMER_DASHBOARD) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = ForestGreenPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = BackgroundLight,
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Intro Banner
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PaleGreenContainer),
                border = BorderStroke(1.dp, OutlineBorder)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Sell,
                        contentDescription = null,
                        tint = ForestGreenDark,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "List your crop directly for consumers. AI inspects visual quality and recommends the fair market price to maximize your profit.",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = ForestGreenDark
                    )
                }
            }

            // Quick Crop Selection Chips
            Text(
                "QUICK PRESETS FOR TESTING",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp
                ),
                color = TextSecondary
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickCropSuggestions.take(3).forEach { (name, category, drawable) ->
                    FilterChip(
                        selected = cropName == name,
                        onClick = {
                            cropName = name
                            selectedCategory = category
                            selectedDrawableName = drawable
                            if (name.contains("Tomato")) {
                                quantityKgText = "500"
                                harvestDateText = "28 August 2026"
                                farmerPriceText = "30"
                            } else if (name.contains("Orange")) {
                                quantityKgText = "800"
                                harvestDateText = "05 September 2026"
                                farmerPriceText = "58"
                            } else {
                                quantityKgText = "1200"
                                harvestDateText = "Ready in Stock"
                                farmerPriceText = "44"
                            }
                        },
                        label = { Text(name.take(16), style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold)) },
                        shape = RoundedCornerShape(100.dp),
                        border = BorderStroke(1.dp, if (cropName == name) ForestGreenPrimary else OutlineBorder),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreenPrimary,
                            selectedLabelColor = Color.White,
                            containerColor = Color.White,
                            labelColor = TextPrimary
                        )
                    )
                }
            }

            // Form Inputs Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, OutlineBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = cropName,
                        onValueChange = { cropName = it },
                        label = { Text("Crop Name & Variety") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ForestGreenPrimary,
                            unfocusedBorderColor = OutlineBorder
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().testTag("input_crop_name"),
                        singleLine = true
                    )

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = quantityKgText,
                            onValueChange = { quantityKgText = it },
                            label = { Text("Quantity (kg)") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForestGreenPrimary,
                                unfocusedBorderColor = OutlineBorder
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).testTag("input_crop_quantity"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = harvestDateText,
                            onValueChange = { harvestDateText = it },
                            label = { Text("Harvest Date") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForestGreenPrimary,
                                unfocusedBorderColor = OutlineBorder
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1.3f).testTag("input_harvest_date"),
                            singleLine = true
                        )
                    }

                    // Category Selector
                    Text("Crop Category:", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CropCategory.entries.take(3).forEach { category ->
                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = { selectedCategory = category },
                                label = { Text(category.name.replace("_", " "), style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)) },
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
            }

            // AI Action 1: Crop Quality Check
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
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = ForestGreenPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    "AI Crop Quality Check",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp),
                                    color = TextPrimary
                                )
                                Text(
                                    "Surface freshness assessment",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                    color = TextSecondary
                                )
                            }
                        }

                        Button(
                            onClick = { viewModel.analyzeCropQuality(cropName, selectedCategory.name) },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreenPrimary),
                            shape = RoundedCornerShape(100.dp),
                            modifier = Modifier.testTag("check_quality_button")
                        ) {
                            Text("Scan Quality", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (aiQualityResult != null) {
                        val res = aiQualityResult!!
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SoftGreenCard,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Quality Score: ${res.score}/100",
                                        fontWeight = FontWeight.ExtraBold,
                                        style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp),
                                        color = ForestGreenPrimary
                                    )
                                    Text(
                                        text = res.grade,
                                        fontWeight = FontWeight.Bold,
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                        color = SuccessGreen
                                    )
                                }
                                Text(
                                    text = res.statusTitle,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                res.detectedDefects.forEach { defect ->
                                    Text("• $defect", style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp), color = ForestGreenDark)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Disclaimer: ${res.disclaimer}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }
            }

            // AI Action 2: Fair Price Recommendation
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AmberContainer.copy(alpha = 0.6f)),
                border = BorderStroke(1.dp, OutlineBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = null,
                                tint = HarvestGold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    "AI Fair Price Advisor",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp),
                                    color = TextPrimary
                                )
                                Text(
                                    "Real-time mandi model",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                    color = TextSecondary
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val qty = quantityKgText.toDoubleOrNull() ?: 500.0
                                viewModel.requestAiPriceSuggestion(
                                    cropName = cropName,
                                    category = selectedCategory,
                                    quantityKg = qty,
                                    location = "Nagpur",
                                    harvestDate = harvestDateText,
                                    season = "Kharif 2026",
                                    isOrganic = isOrganic
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = HarvestGold),
                            shape = RoundedCornerShape(100.dp),
                            modifier = Modifier.testTag("get_fair_price_button")
                        ) {
                            Text("Get Fair Price", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (aiPriceRec != null) {
                        val rec = aiPriceRec!!
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "Suggested Fair Band",
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                            color = TextSecondary
                                        )
                                        Text(
                                            text = "₹${rec.suggestedMinPrice.toInt()} – ₹${rec.suggestedMaxPrice.toInt()} / kg",
                                            style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp),
                                            fontWeight = FontWeight.ExtraBold,
                                            color = ForestGreenPrimary
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(100.dp),
                                        color = PaleGreenContainer
                                    ) {
                                        Text(
                                            text = "+${rec.directMarginFarmerGainPercent}% vs Mandi",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = ForestGreenDark,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = rec.explanation,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                    color = TextPrimary
                                )
                            }
                        }
                    }
                }
            }

            // Farmer Sets Final Listing Price
            OutlinedTextField(
                value = farmerPriceText,
                onValueChange = { farmerPriceText = it },
                label = { Text("My Selling Price (₹ per kg)") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreenPrimary,
                    unfocusedBorderColor = OutlineBorder
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().testTag("input_farmer_price"),
                singleLine = true
            )

            // Pre-Booking Checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { enablePreBooking = !enablePreBooking }
            ) {
                Checkbox(
                    checked = enablePreBooking,
                    onCheckedChange = { enablePreBooking = it },
                    colors = CheckboxDefaults.colors(checkedColor = ForestGreenPrimary)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text("Enable Smart Harvest Pre-Booking", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp), color = TextPrimary)
                    Text("Allows consumers to book orders before harvest, securing demand & preventing wastage.", style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp), color = TextSecondary)
                }
            }

            OutlinedTextField(
                value = descriptionText,
                onValueChange = { descriptionText = it },
                label = { Text("Farm Details & Crop Description") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreenPrimary,
                    unfocusedBorderColor = OutlineBorder
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Publish Button
            Button(
                onClick = {
                    val qty = quantityKgText.toDoubleOrNull() ?: 500.0
                    val price = farmerPriceText.toDoubleOrNull() ?: 30.0
                    viewModel.addNewCropListing(
                        cropName = cropName,
                        category = selectedCategory,
                        quantityKg = qty,
                        harvestDate = harvestDateText,
                        pricePerKg = price,
                        description = descriptionText,
                        isPreBookingAvailable = enablePreBooking,
                        drawableImageName = selectedDrawableName
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("publish_crop_button"),
                colors = ButtonDefaults.buttonColors(containerColor = ForestGreenPrimary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(imageVector = Icons.Default.Check, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Publish Direct Crop Listing", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
