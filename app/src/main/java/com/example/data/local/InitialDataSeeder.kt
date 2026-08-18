package com.example.data.local

import com.example.data.model.CropCategory
import com.example.data.model.CropListing
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.SharedTransportTrip
import com.example.data.model.User
import com.example.data.model.UserRole

object InitialDataSeeder {
    suspend fun seedDatabase(database: AppDatabase) {
        val userDao = database.userDao()
        val cropDao = database.cropDao()
        val orderDao = database.orderDao()
        val transportDao = database.sharedTransportDao()

        // 1. Seed Users (Farmer & Consumer)
        val farmerRajesh = User(
            id = "FARMER_RAJESH_01",
            role = UserRole.FARMER,
            name = "Rajesh Patil",
            phone = "+91 94221 87654",
            location = "Katol Road, Nagpur, Maharashtra",
            farmDetails = "Patil Natural Farm (12 Acres) • Certified Organic Soil #MAH-ORG-492",
            isVerified = true,
            rating = 4.9f,
            totalReviews = 42,
            joinedYear = "2023"
        )

        val farmerSuresh = User(
            id = "FARMER_SURESH_02",
            role = UserRole.FARMER,
            name = "Suresh Deshmukh",
            phone = "+91 98223 44556",
            location = "Kalmeshwar, Nagpur",
            farmDetails = "Deshmukh Citrus & Agro Orchards (8 Acres)",
            isVerified = true,
            rating = 4.8f,
            totalReviews = 29,
            joinedYear = "2024"
        )

        val consumerDemo = User(
            id = "CONSUMER_DEMO_01",
            role = UserRole.CONSUMER,
            name = "Demo Consumer (Suhani)",
            phone = "+91 98765 43210",
            location = "Dharampeth, Nagpur, Maharashtra",
            isVerified = true,
            rating = 5.0f,
            totalReviews = 14,
            joinedYear = "2025"
        )

        userDao.insertUsers(listOf(farmerRajesh, farmerSuresh, consumerDemo))

        // 2. Seed Crops (Including requested master demo scenario crop: Tomato 500kg, harvest 28 August 2026, ₹28-₹32/kg)
        val tomatoListing = CropListing(
            id = 1,
            cropName = "Fresh Organic Tomatoes (Desi Hybrid)",
            category = CropCategory.VEGETABLES,
            cropImageDrawableName = "img_crop_tomatoes",
            totalQuantityKg = 500.0,
            remainingQuantityKg = 500.0,
            expectedHarvestDate = "28 August 2026",
            isHarvested = false,
            isPreBookingAvailable = true,
            preBookingsCount = 0,
            aiSuggestedPriceMin = 28.0,
            aiSuggestedPriceMax = 32.0,
            farmerPricePerKg = 30.0,
            aiPriceExplanation = "Calculated based on Kharif monsoon arrival, 8.4% supply deficit in Vidarbha Mandis, and premium for direct-from-vine organic grade.",
            qualityScore = 95,
            qualityGrade = "Grade A (Export/Direct Premium)",
            detectedDefects = "Zero pest damage detected; deep crimson lycopene coloration; firm skin luster (0.94 firmness index)",
            qualityDisclaimer = "Visual AI scan based on color wavelength & surface texture. Non-destructive pre-harvest assessment.",
            farmerId = "FARMER_RAJESH_01",
            farmerName = "Rajesh Patil",
            location = "Nagpur",
            farmName = "Patil Natural Farm, Katol Belt",
            farmerRating = 4.9f,
            isFarmerVerified = true,
            description = "Naturally ripened, pesticide-free field tomatoes grown with drip irrigation. Pre-book your lot now for farm-gate harvest delivery.",
            harvestSeason = "Kharif 2026"
        )

        val orangeListing = CropListing(
            id = 2,
            cropName = "GI-Tagged Nagpur Sweet Oranges (Santra)",
            category = CropCategory.FRUITS,
            cropImageDrawableName = "img_crop_oranges",
            totalQuantityKg = 800.0,
            remainingQuantityKg = 650.0,
            expectedHarvestDate = "05 September 2026",
            isHarvested = false,
            isPreBookingAvailable = true,
            preBookingsCount = 4,
            aiSuggestedPriceMin = 55.0,
            aiSuggestedPriceMax = 64.0,
            farmerPricePerKg = 58.0,
            aiPriceExplanation = "High festive consumer demand index, peak Brix sweetness reading (12.2°), and direct transit cooling matching.",
            qualityScore = 93,
            qualityGrade = "Grade A+ (Premium Table Fruit)",
            detectedDefects = "Uniform citrus rind; optimal juice vesicle maturity; no sunburn spots",
            qualityDisclaimer = "Spectral surface analysis verified against Maharashtra Agro Horticulture standards.",
            farmerId = "FARMER_SURESH_02",
            farmerName = "Suresh Deshmukh",
            location = "Kalmeshwar, Nagpur",
            farmName = "Deshmukh Citrus Orchards",
            farmerRating = 4.8f,
            isFarmerVerified = true,
            description = "Famous sweet and tangy Nagpur oranges picked directly from tree canopies upon order confirmation.",
            harvestSeason = "Mrig Bahar Harvest 2026"
        )

        val wheatListing = CropListing(
            id = 3,
            cropName = "Sharbati Whole Wheat Grain (Sun-Dried)",
            category = CropCategory.GRAINS_PULSES,
            cropImageDrawableName = "img_crop_wheat",
            totalQuantityKg = 1200.0,
            remainingQuantityKg = 980.0,
            expectedHarvestDate = "Ready in Stock (Fresh Barn)",
            isHarvested = true,
            isPreBookingAvailable = false,
            preBookingsCount = 8,
            aiSuggestedPriceMin = 42.0,
            aiSuggestedPriceMax = 48.0,
            farmerPricePerKg = 44.0,
            aiPriceExplanation = "Reflects low moisture content (<11%), golden lustre index, and zero stone adulteration.",
            qualityScore = 96,
            qualityGrade = "Grade A (Cleaned & Graded)",
            detectedDefects = "Zero weevil infestation; 99.2% grain cleanliness; dry golden kernel profile",
            qualityDisclaimer = "Optical grain inspection verified against FSSAI food grain standards.",
            farmerId = "FARMER_RAJESH_01",
            farmerName = "Rajesh Patil",
            location = "Nagpur",
            farmName = "Patil Natural Farm",
            farmerRating = 4.9f,
            isFarmerVerified = true,
            description = "Premium Sharbati wheat grains, naturally sun-dried and machine winnowed. Ideal for nutritious soft rotis.",
            harvestSeason = "Rabi Harvest Stock"
        )

        cropDao.insertCrops(listOf(tomatoListing, orangeListing, wheatListing))

        // 3. Seed Shared Transport Grouping (Simulating matched nearby farmers moving towards Nagpur urban nodes)
        val transportTrip1 = SharedTransportTrip(
            tripId = "TRIP-NGP-HUB-04",
            routeName = "Katol & Kalmeshwar Agriloop → Nagpur City Hub",
            originRegion = "Katol-Kalmeshwar Farm Cluster",
            destinationRegion = "Dharampeth, Ramdaspeth, Sitabuldi (Nagpur)",
            vehicleType = "Clean Electric Eco-Carrier (Tata Ace EV)",
            driverName = "Manoj Shende (Agrilogistics Community Partner)",
            driverPhone = "+91 97654 33211",
            maxCapacityKg = 1200.0,
            bookedCapacityKg = 720.0,
            participatingFarmers = "Rajesh Patil (Katol) + Suresh Deshmukh (Kalmeshwar)",
            totalDistanceKm = 28.4,
            estTravelTimeMin = 45,
            standardCostRs = 1200.0,
            pooledCostRs = 720.0,
            farmerSavingsRs = 480.0,
            savingsPercent = 40,
            departureDate = "28 August 2026, 07:00 AM",
            isMatched = true
        )

        transportDao.insertTrips(listOf(transportTrip1))

        // 4. Seed an existing active order for initial demonstration
        val sampleOrder = Order(
            orderId = "ORD-KBN-7721",
            cropId = 2,
            cropName = "GI-Tagged Nagpur Sweet Oranges",
            cropImageDrawableName = "img_crop_oranges",
            farmerId = "FARMER_SURESH_02",
            farmerName = "Suresh Deshmukh",
            farmerLocation = "Kalmeshwar, Nagpur",
            consumerId = "CONSUMER_DEMO_01",
            consumerName = "Demo Consumer",
            consumerLocation = "Dharampeth, Nagpur",
            deliveryAddress = "Flat 402, Green Acre Heights, Dharampeth, Nagpur",
            quantityKg = 15.0,
            pricePerKg = 58.0,
            cropTotal = 870.0,
            transportCost = 60.0,
            sharedTransportSavings = 40.0,
            totalAmount = 930.0,
            isPreBooking = true,
            harvestDate = "05 September 2026",
            paymentStatus = "Paid (Escrow Secured)",
            paymentMethod = "Direct UPI (Zero Fee)",
            transactionId = "TXN-UPI-88492019",
            orderStatus = OrderStatus.CONFIRMED,
            sharedTransportGroup = "Katol & Kalmeshwar Agriloop #4",
            estimatedDeliveryTime = "05 Sep 2026, 11:30 AM",
            routeDistanceKm = 18.2,
            estimatedTravelMinutes = 40
        )

        orderDao.insertOrder(sampleOrder)
    }
}
