package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class CropCategory {
    VEGETABLES,
    FRUITS,
    GRAINS_PULSES,
    SPICES,
    OILSEEDS
}

@Entity(tableName = "crop_listings")
data class CropListing(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cropName: String,
    val category: CropCategory,
    val cropImageDrawableName: String, // e.g. "img_crop_tomatoes"
    val totalQuantityKg: Double,
    val remainingQuantityKg: Double,
    val expectedHarvestDate: String, // e.g. "28 August 2026"
    val isHarvested: Boolean = false,
    val isPreBookingAvailable: Boolean = true,
    val preBookingsCount: Int = 0,
    
    // AI Fair Pricing info
    val aiSuggestedPriceMin: Double,
    val aiSuggestedPriceMax: Double,
    val farmerPricePerKg: Double,
    val aiPriceExplanation: String,
    
    // AI Quality Verification info
    val qualityScore: Int = 92, // 0-100
    val qualityGrade: String = "Grade A (Fresh & Crisp)",
    val detectedDefects: String = "No visible pest punctures; high skin luster; uniform maturity",
    val qualityDisclaimer: String = "AI visual screening based on surface uniformity and color profile. Non-chemical inspection.",
    
    // Farmer & Farm Details
    val farmerId: String,
    val farmerName: String,
    val location: String, // e.g. "Nagpur, Maharashtra"
    val farmName: String,
    val farmerRating: Float = 4.9f,
    val isFarmerVerified: Boolean = true,
    val description: String,
    val harvestSeason: String = "Kharif Season 2026",
    val listedAt: Long = System.currentTimeMillis()
)
