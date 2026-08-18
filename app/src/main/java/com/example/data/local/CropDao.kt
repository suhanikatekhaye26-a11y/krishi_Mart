package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.CropListing
import kotlinx.coroutines.flow.Flow

@Dao
interface CropDao {
    @Query("SELECT * FROM crop_listings ORDER BY id DESC")
    fun getAllCrops(): Flow<List<CropListing>>

    @Query("SELECT * FROM crop_listings WHERE farmerId = :farmerId ORDER BY id DESC")
    fun getCropsByFarmer(farmerId: String): Flow<List<CropListing>>

    @Query("SELECT * FROM crop_listings WHERE id = :cropId")
    suspend fun getCropById(cropId: Long): CropListing?

    @Query("SELECT * FROM crop_listings WHERE id = :cropId")
    fun getCropFlowById(cropId: Long): Flow<CropListing?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrop(crop: CropListing): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrops(crops: List<CropListing>)

    @Update
    suspend fun updateCrop(crop: CropListing)

    @Query("UPDATE crop_listings SET remainingQuantityKg = :newRemaining, preBookingsCount = preBookingsCount + 1 WHERE id = :cropId")
    suspend fun updateCropBooking(cropId: Long, newRemaining: Double)

    @Query("DELETE FROM crop_listings WHERE id = :cropId")
    suspend fun deleteCrop(cropId: Long)
}
