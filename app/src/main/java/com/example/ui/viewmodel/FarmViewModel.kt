package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.CropCategory
import com.example.data.model.CropListing
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.SharedTransportTrip
import com.example.data.model.User
import com.example.data.model.UserRole
import com.example.data.repository.FarmRepository
import com.example.domain.ai.AIFairPriceEngine
import com.example.domain.ai.AICropQualityInspector
import com.example.domain.ai.AITransportOptimizer
import com.example.domain.ai.PriceRecommendation
import com.example.domain.ai.QualityAnalysisResult
import com.example.domain.ai.SharedMatchRecommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

class FarmViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FarmRepository

    init {
        val db = AppDatabase.getDatabase(application, viewModelScope)
        repository = FarmRepository(db)
    }

    // Role state
    private val _currentRole = MutableStateFlow(UserRole.CONSUMER)
    val currentRole: StateFlow<UserRole> = _currentRole.asStateFlow()

    private val _currentFarmerId = MutableStateFlow("FARMER_RAJESH_01")
    val currentFarmerId: StateFlow<String> = _currentFarmerId.asStateFlow()

    private val _currentConsumerId = MutableStateFlow("CONSUMER_DEMO_01")
    val currentConsumerId: StateFlow<String> = _currentConsumerId.asStateFlow()

    // Search and filter
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<CropCategory?>(null)
    val selectedCategory: StateFlow<CropCategory?> = _selectedCategory.asStateFlow()

    private val _filterOnlyPreBooking = MutableStateFlow(false)
    val filterOnlyPreBooking: StateFlow<Boolean> = _filterOnlyPreBooking.asStateFlow()

    // Selected items for detail/tracking
    private val _selectedCropId = MutableStateFlow<Long?>(1L)
    val selectedCropId: StateFlow<Long?> = _selectedCropId.asStateFlow()

    private val _selectedOrderId = MutableStateFlow<String?>(null)
    val selectedOrderId: StateFlow<String?> = _selectedOrderId.asStateFlow()

    // Navigation screen state
    private val _currentScreen = MutableStateFlow(Screen.MARKETPLACE)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Live AI Tool States for Farmers
    private val _aiPriceRecommendation = MutableStateFlow<PriceRecommendation?>(null)
    val aiPriceRecommendation: StateFlow<PriceRecommendation?> = _aiPriceRecommendation.asStateFlow()

    private val _aiQualityAnalysis = MutableStateFlow<QualityAnalysisResult?>(null)
    val aiQualityAnalysis: StateFlow<QualityAnalysisResult?> = _aiQualityAnalysis.asStateFlow()

    private val _isAnalyzingAI = MutableStateFlow(false)
    val isAnalyzingAI: StateFlow<Boolean> = _isAnalyzingAI.asStateFlow()

    // Data streams from repository
    val allCrops: StateFlow<List<CropListing>> = repository.allCrops
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredCrops: StateFlow<List<CropListing>> = combine(
        repository.allCrops,
        _searchQuery,
        _selectedCategory,
        _filterOnlyPreBooking
    ) { crops, query, category, onlyPreBook ->
        crops.filter { crop ->
            val matchesQuery = query.isBlank() ||
                    crop.cropName.contains(query, ignoreCase = true) ||
                    crop.location.contains(query, ignoreCase = true) ||
                    crop.farmerName.contains(query, ignoreCase = true)
            val matchesCat = category == null || crop.category == category
            val matchesPreBook = !onlyPreBook || crop.isPreBookingAvailable
            matchesQuery && matchesCat && matchesPreBook
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val farmerCrops: StateFlow<List<CropListing>> = repository.getCropsByFarmer("FARMER_RAJESH_01")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allOrders: StateFlow<List<Order>> = repository.allOrders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val consumerOrders: StateFlow<List<Order>> = repository.getOrdersByConsumer("CONSUMER_DEMO_01")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val farmerOrders: StateFlow<List<Order>> = repository.getOrdersByFarmer("FARMER_RAJESH_01")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allTrips: StateFlow<List<SharedTransportTrip>> = repository.allTrips
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun switchRole(newRole: UserRole) {
        _currentRole.value = newRole
        _currentScreen.value = if (newRole == UserRole.FARMER) Screen.FARMER_DASHBOARD else Screen.MARKETPLACE
    }

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategoryFilter(category: CropCategory?) {
        _selectedCategory.value = category
    }

    fun togglePreBookingFilter() {
        _filterOnlyPreBooking.value = !_filterOnlyPreBooking.value
    }

    fun selectCrop(cropId: Long) {
        _selectedCropId.value = cropId
        _currentScreen.value = Screen.CROP_DETAIL
    }

    fun selectOrderForTracking(orderId: String) {
        _selectedOrderId.value = orderId
        _currentScreen.value = Screen.ORDER_TRACKING
    }

    // AI Price Suggestion Action
    fun requestAiPriceSuggestion(
        cropName: String,
        category: CropCategory,
        quantityKg: Double,
        location: String,
        harvestDate: String,
        season: String,
        isOrganic: Boolean
    ) {
        viewModelScope.launch {
            _isAnalyzingAI.value = true
            val recommendation = AIFairPriceEngine.calculateFairPrice(
                cropName = cropName,
                category = category,
                quantityKg = quantityKg,
                location = location,
                expectedHarvestDate = harvestDate,
                season = season,
                isOrganic = isOrganic
            )
            _aiPriceRecommendation.value = recommendation
            _isAnalyzingAI.value = false
        }
    }

    // AI Quality Check Action
    fun analyzeCropQuality(cropName: String, categoryName: String) {
        viewModelScope.launch {
            _isAnalyzingAI.value = true
            val analysis = AICropQualityInspector.analyzeCropVisual(cropName, categoryName)
            _aiQualityAnalysis.value = analysis
            _isAnalyzingAI.value = false
        }
    }

    // Farmer Adds a New Crop
    fun addNewCropListing(
        cropName: String,
        category: CropCategory,
        quantityKg: Double,
        harvestDate: String,
        pricePerKg: Double,
        description: String,
        isPreBookingAvailable: Boolean,
        drawableImageName: String = "img_crop_tomatoes"
    ) {
        viewModelScope.launch {
            val aiRec = _aiPriceRecommendation.value ?: AIFairPriceEngine.calculateFairPrice(
                cropName = cropName,
                category = category,
                quantityKg = quantityKg,
                location = "Nagpur",
                expectedHarvestDate = harvestDate
            )
            val aiQuality = _aiQualityAnalysis.value ?: AICropQualityInspector.analyzeCropVisual(cropName, category.name)

            val newListing = CropListing(
                cropName = cropName,
                category = category,
                cropImageDrawableName = drawableImageName,
                totalQuantityKg = quantityKg,
                remainingQuantityKg = quantityKg,
                expectedHarvestDate = harvestDate,
                isHarvested = harvestDate.lowercase().contains("ready") || harvestDate.lowercase().contains("stock"),
                isPreBookingAvailable = isPreBookingAvailable,
                preBookingsCount = 0,
                aiSuggestedPriceMin = aiRec.suggestedMinPrice,
                aiSuggestedPriceMax = aiRec.suggestedMaxPrice,
                farmerPricePerKg = pricePerKg,
                aiPriceExplanation = aiRec.explanation,
                qualityScore = aiQuality.score,
                qualityGrade = aiQuality.grade,
                detectedDefects = aiQuality.detectedDefects.joinToString("; "),
                qualityDisclaimer = aiQuality.disclaimer,
                farmerId = "FARMER_RAJESH_01",
                farmerName = "Rajesh Patil",
                location = "Nagpur",
                farmName = "Patil Natural Farm, Katol Belt",
                farmerRating = 4.9f,
                isFarmerVerified = true,
                description = description.ifBlank { "Direct harvested farm produce grown naturally. Fresh from farm gate." },
                harvestSeason = "Kharif 2026"
            )

            val newId = repository.insertCrop(newListing)
            _aiPriceRecommendation.value = null
            _aiQualityAnalysis.value = null
            _currentScreen.value = Screen.FARMER_DASHBOARD
        }
    }

    // Consumer Pre-Book / Direct Order Placement (The core Demo CUJ)
    fun placeCropOrder(
        crop: CropListing,
        quantityKg: Double,
        deliveryAddress: String,
        paymentMethod: String,
        onSuccess: (Order) -> Unit
    ) {
        viewModelScope.launch {
            val orderId = "ORD-KBN-${Random.nextInt(1000, 9999)}"
            val cropTotal = quantityKg * crop.farmerPricePerKg
            val standardTransport = 90.0
            val sharedTransportDiscount = 40.0
            val finalTransport = standardTransport - sharedTransportDiscount
            val grandTotal = cropTotal + finalTransport

            val order = Order(
                orderId = orderId,
                cropId = crop.id,
                cropName = crop.cropName,
                cropImageDrawableName = crop.cropImageDrawableName,
                farmerId = crop.farmerId,
                farmerName = crop.farmerName,
                farmerLocation = crop.location,
                consumerId = "CONSUMER_DEMO_01",
                consumerName = "Demo Consumer",
                consumerLocation = "Nagpur",
                deliveryAddress = deliveryAddress.ifBlank { "Flat 402, Green Acre Heights, Dharampeth, Nagpur" },
                quantityKg = quantityKg,
                pricePerKg = crop.farmerPricePerKg,
                cropTotal = cropTotal,
                transportCost = finalTransport,
                sharedTransportSavings = sharedTransportDiscount,
                totalAmount = grandTotal,
                isPreBooking = crop.isPreBookingAvailable && !crop.isHarvested,
                harvestDate = crop.expectedHarvestDate,
                paymentStatus = "Paid (Direct Farm Escrow)",
                paymentMethod = paymentMethod,
                transactionId = "TXN-DIRECT-${Random.nextInt(100000, 999999)}",
                orderStatus = OrderStatus.CONFIRMED,
                sharedTransportGroup = "Katol & Kalmeshwar Agriloop #4",
                estimatedDeliveryTime = if (crop.isHarvested) "Tomorrow, 3:30 PM" else "${crop.expectedHarvestDate}, 4:00 PM",
                routeDistanceKm = 14.5,
                estimatedTravelMinutes = 35
            )

            val newRemaining = maxOf(0.0, crop.remainingQuantityKg - quantityKg)
            repository.placeOrder(order, crop.id, newRemaining)

            // Select this order for tracking and navigate
            _selectedOrderId.value = orderId
            onSuccess(order)
        }
    }

    // Update order status (Farmer workflow)
    fun advanceOrderStatus(orderId: String, currentStatus: OrderStatus) {
        viewModelScope.launch {
            val nextStatus = when (currentStatus) {
                OrderStatus.ORDER_PLACED -> OrderStatus.CONFIRMED
                OrderStatus.CONFIRMED -> OrderStatus.PREPARING
                OrderStatus.PREPARING -> OrderStatus.READY_FOR_DELIVERY
                OrderStatus.READY_FOR_DELIVERY -> OrderStatus.OUT_FOR_DELIVERY
                OrderStatus.OUT_FOR_DELIVERY -> OrderStatus.DELIVERED
                OrderStatus.DELIVERED -> OrderStatus.DELIVERED
            }
            repository.updateOrderStatus(orderId, nextStatus)
        }
    }

    // Submit Consumer Rating & Review
    fun submitRating(orderId: String, rating: Float, review: String) {
        viewModelScope.launch {
            repository.submitRating(orderId, rating, review)
        }
    }
}

enum class Screen {
    MARKETPLACE,
    CROP_DETAIL,
    CHECKOUT,
    ORDER_TRACKING,
    FARMER_DASHBOARD,
    ADD_CROP,
    AI_PRICE_ADVISOR,
    AI_QUALITY_CHECK,
    SHARED_TRANSPORT,
    PROFILE
}
