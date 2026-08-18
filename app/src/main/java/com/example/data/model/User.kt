package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole {
    FARMER,
    CONSUMER
}

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val role: UserRole,
    val name: String,
    val phone: String,
    val location: String,
    val farmDetails: String? = null, // e.g. "Patil Organic Farm, 12 Acres - Soil Certified"
    val isVerified: Boolean = true,
    val rating: Float = 4.9f,
    val totalReviews: Int = 38,
    val joinedYear: String = "2024",
    val profilePhotoRes: String? = null
)
