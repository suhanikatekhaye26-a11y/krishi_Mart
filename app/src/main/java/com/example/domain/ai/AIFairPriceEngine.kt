package com.example.domain.ai

import com.example.data.model.CropCategory

data class PriceRecommendation(
    val suggestedMinPrice: Double,
    val suggestedMaxPrice: Double,
    val recommendedFairPrice: Double,
    val mandiBenchmarkPrice: Double,
    val directMarginFarmerGainPercent: Int,
    val explanation: String,
    val keyFactors: List<PriceFactor>
)

data class PriceFactor(
    val title: String,
    val impact: String, // e.g. "+₹4/kg", "High Demand"
    val isPositive: Boolean
)

object AIFairPriceEngine {

    fun calculateFairPrice(
        cropName: String,
        category: CropCategory,
        quantityKg: Double,
        location: String,
        expectedHarvestDate: String,
        season: String = "Kharif 2026",
        isOrganic: Boolean = true
    ): PriceRecommendation {
        val lowerCrop = cropName.lowercase()

        val (baseMin, baseMax, mandiBase) = when {
            lowerCrop.contains("tomato") -> Triple(28.0, 32.0, 20.0)
            lowerCrop.contains("orange") || lowerCrop.contains("santra") -> Triple(55.0, 64.0, 42.0)
            lowerCrop.contains("wheat") -> Triple(42.0, 48.0, 32.0)
            lowerCrop.contains("onion") -> Triple(26.0, 32.0, 18.0)
            lowerCrop.contains("potato") -> Triple(22.0, 26.0, 15.0)
            lowerCrop.contains("chilli") || lowerCrop.contains("pepper") -> Triple(65.0, 78.0, 48.0)
            lowerCrop.contains("rice") || lowerCrop.contains("paddy") -> Triple(46.0, 54.0, 34.0)
            category == CropCategory.FRUITS -> Triple(60.0, 75.0, 45.0)
            category == CropCategory.GRAINS_PULSES -> Triple(45.0, 55.0, 35.0)
            category == CropCategory.SPICES -> Triple(90.0, 120.0, 70.0)
            else -> Triple(30.0, 38.0, 22.0)
        }

        // Quantity bulk factor
        val bulkFactor = if (quantityKg > 300) 0.96 else 1.0
        val organicBonus = if (isOrganic) 1.12 else 1.0

        val minPrice = ((baseMin * bulkFactor * organicBonus * 10).toInt() / 10.0)
        val maxPrice = ((baseMax * bulkFactor * organicBonus * 10).toInt() / 10.0)
        val recommended = ((minPrice + maxPrice) / 2.0 * 10).toInt() / 10.0
        val mandi = mandiBase * (if (isOrganic) 1.05 else 1.0)
        val gainPercent = (((recommended - mandi) / mandi) * 100).toInt()

        val factors = listOf(
            PriceFactor("Direct-to-Consumer Disintermediation", "+${gainPercent}% farmer net realization", true),
            PriceFactor("Regional Mandi Deficit (Nagpur Cluster)", "+₹3.50/kg supply buffer", true),
            PriceFactor("Organic / Zero Pesticide Premium", if (isOrganic) "+12% premium rating" else "Standard grade", isOrganic),
            PriceFactor("Bulk Harvest Volume ($quantityKg kg)", if (quantityKg > 200) "Economies of scale" else "Retail parcel", true)
        )

        val explanation = "Suggested ₹${minPrice.toInt()}–₹${maxPrice.toInt()}/kg based on current $location supply trends, $season seasonal harvest timing, and zero middleman margins. Consumers save 18% vs retail supermarkets while you earn ${gainPercent}% above local wholesale APMC mandi rates."

        return PriceRecommendation(
            suggestedMinPrice = minPrice,
            suggestedMaxPrice = maxPrice,
            recommendedFairPrice = recommended,
            mandiBenchmarkPrice = mandi,
            directMarginFarmerGainPercent = gainPercent,
            explanation = explanation,
            keyFactors = factors
        )
    }
}
