package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.model.CropListing
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.SharedTransportTrip
import com.example.data.model.User
import kotlinx.coroutines.flow.Flow

class FarmRepository(private val db: AppDatabase) {

    val allCrops: Flow<List<CropListing>> = db.cropDao().getAllCrops()
    val allOrders: Flow<List<Order>> = db.orderDao().getAllOrders()
    val allUsers: Flow<List<User>> = db.userDao().getAllUsers()
    val allTrips: Flow<List<SharedTransportTrip>> = db.sharedTransportDao().getAllTrips()

    fun getCropsByFarmer(farmerId: String): Flow<List<CropListing>> =
        db.cropDao().getCropsByFarmer(farmerId)

    fun getCropByIdFlow(cropId: Long): Flow<CropListing?> =
        db.cropDao().getCropFlowById(cropId)

    suspend fun getCropById(cropId: Long): CropListing? =
        db.cropDao().getCropById(cropId)

    suspend fun insertCrop(crop: CropListing): Long =
        db.cropDao().insertCrop(crop)

    suspend fun updateCrop(crop: CropListing) =
        db.cropDao().updateCrop(crop)

    suspend fun deleteCrop(cropId: Long) =
        db.cropDao().deleteCrop(cropId)

    fun getOrdersByFarmer(farmerId: String): Flow<List<Order>> =
        db.orderDao().getOrdersByFarmer(farmerId)

    fun getOrdersByConsumer(consumerId: String): Flow<List<Order>> =
        db.orderDao().getOrdersByConsumer(consumerId)

    fun getOrderByIdFlow(orderId: String): Flow<Order?> =
        db.orderDao().getOrderFlowById(orderId)

    suspend fun getOrderById(orderId: String): Order? =
        db.orderDao().getOrderById(orderId)

    suspend fun placeOrder(order: Order, cropId: Long, newRemainingKg: Double) {
        db.orderDao().insertOrder(order)
        db.cropDao().updateCropBooking(cropId, newRemainingKg)
    }

    suspend fun updateOrderStatus(orderId: String, status: OrderStatus) =
        db.orderDao().updateOrderStatus(orderId, status)

    suspend fun submitRating(orderId: String, rating: Float, review: String) =
        db.orderDao().submitRating(orderId, rating, review)

    suspend fun insertUser(user: User) =
        db.userDao().insertUser(user)

    suspend fun getUserById(userId: String): User? =
        db.userDao().getUserById(userId)

    suspend fun insertTrip(trip: SharedTransportTrip) =
        db.sharedTransportDao().insertTrip(trip)
}
