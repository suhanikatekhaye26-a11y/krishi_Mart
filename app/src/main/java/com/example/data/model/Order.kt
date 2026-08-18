package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class OrderStatus(val displayName: String, val stepIndex: Int) {
    ORDER_PLACED("Order Placed", 0),
    CONFIRMED("Confirmed by Farmer", 1),
    PREPARING("Harvesting / Sorting", 2),
    READY_FOR_DELIVERY("Packed & Matched for Transport", 3),
    OUT_FOR_DELIVERY("Out for Direct Delivery", 4),
    DELIVERED("Delivered & Verified", 5)
}

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey val orderId: String, // e.g. "ORD-8492"
    val cropId: Long,
    val cropName: String,
    val cropImageDrawableName: String,
    val farmerId: String,
    val farmerName: String,
    val farmerLocation: String,
    val consumerId: String,
    val consumerName: String,
    val consumerLocation: String, // e.g. "Dharampeth, Nagpur"
    val deliveryAddress: String,
    
    val quantityKg: Double,
    val pricePerKg: Double,
    val cropTotal: Double,
    val transportCost: Double,
    val sharedTransportSavings: Double = 0.0,
    val totalAmount: Double,
    
    val isPreBooking: Boolean = true,
    val harvestDate: String = "28 August 2026",
    val paymentStatus: String = "Paid (Escrow/Direct)", // "Paid", "Pending"
    val paymentMethod: String = "UPI / Direct Bank Transfer",
    val transactionId: String = "TXN-AGRI-982143",
    
    val orderStatus: OrderStatus = OrderStatus.ORDER_PLACED,
    val sharedTransportGroup: String? = "Nagpur Cluster Route #4",
    val estimatedDeliveryTime: String = "28 Aug 2026, 4:00 PM",
    val routeDistanceKm: Double = 14.5,
    val estimatedTravelMinutes: Int = 35,
    
    val ratingGiven: Float? = null,
    val reviewText: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
