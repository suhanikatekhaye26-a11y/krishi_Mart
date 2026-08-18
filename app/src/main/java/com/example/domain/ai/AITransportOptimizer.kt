package com.example.domain.ai

import com.example.data.model.Order
import com.example.data.model.SharedTransportTrip

data class SharedMatchRecommendation(
    val suggestedTrip: SharedTransportTrip,
    val matchedFellowFarmer: String,
    val originHub: String,
    val destinationCluster: String,
    val estimatedSavingsRupees: Double,
    val savingsPercent: Int,
    val co2SavedKg: Double,
    val benefits: List<String>
)

object AITransportOptimizer {

    fun matchSharedTransport(farmerLocation: String, orderLocation: String, orderKg: Double): SharedMatchRecommendation {
        val trip = SharedTransportTrip(
            tripId = "TRIP-MATCH-${System.currentTimeMillis() % 10000}",
            routeName = "Katol & Kalmeshwar Agriloop → Nagpur City Hub",
            originRegion = farmerLocation,
            destinationRegion = orderLocation,
            vehicleType = "Electric Community Farm Van (Tata Ace EV)",
            driverName = "Manoj Shende (Agrilogistics Community Partner)",
            driverPhone = "+91 97654 33211",
            maxCapacityKg = 1200.0,
            bookedCapacityKg = 720.0 + orderKg,
            participatingFarmers = "Rajesh Patil (Katol) + Suresh Deshmukh (Kalmeshwar)",
            totalDistanceKm = 28.4,
            estTravelTimeMin = 45,
            standardCostRs = 1200.0,
            pooledCostRs = 720.0,
            farmerSavingsRs = 480.0,
            savingsPercent = 40,
            departureDate = "Scheduled with Harvest Dispatches",
            isMatched = true
        )

        return SharedMatchRecommendation(
            suggestedTrip = trip,
            matchedFellowFarmer = "Suresh Deshmukh (Kalmeshwar, 6.2 km away)",
            originHub = "Nagpur Rural Agriloop Point A",
            destinationCluster = orderLocation,
            estimatedSavingsRupees = 480.0,
            savingsPercent = 40,
            co2SavedKg = 14.8,
            benefits = listOf(
                "40% transport cost reduction via pooled single-trip routing",
                "Direct farm-gate pickup with zero intermediate APMC depot handling",
                "Temperature-controlled crate ventilation for maximum produce freshness",
                "Estimated 14.8 kg CO2 footprint reduction vs individual solo diesel trips"
            )
        )
    }
}
