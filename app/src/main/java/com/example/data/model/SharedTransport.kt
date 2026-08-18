package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shared_transports")
data class SharedTransportTrip(
    @PrimaryKey val tripId: String, // e.g. "TRIP-NGP-EAST-01"
    val routeName: String, // "Katol/Kalmeshwar Farm Hub → Nagpur Central"
    val originRegion: String, // "Katol Rural Belt, Nagpur"
    val destinationRegion: String, // "Nagpur City Hubs & Residential Clusters"
    val vehicleType: String, // "Electric Farm Mini-Truck (Tata Ace EV)"
    val driverName: String, // "Ramesh B. (Local Community Driver)"
    val driverPhone: String, // "+91 98234 11223"
    val maxCapacityKg: Double = 1200.0,
    val bookedCapacityKg: Double = 840.0,
    val participatingFarmers: String, // "Rajesh Patil (500kg), Suresh Deshmukh (340kg)"
    val totalDistanceKm: Double = 32.0,
    val estTravelTimeMin: Int = 55,
    val standardCostRs: Double = 1400.0,
    val pooledCostRs: Double = 820.0,
    val farmerSavingsRs: Double = 580.0,
    val savingsPercent: Int = 41,
    val departureDate: String = "28 August 2026, 06:30 AM",
    val isMatched: Boolean = true
)
