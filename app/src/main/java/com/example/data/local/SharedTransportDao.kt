package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.SharedTransportTrip
import kotlinx.coroutines.flow.Flow

@Dao
interface SharedTransportDao {
    @Query("SELECT * FROM shared_transports")
    fun getAllTrips(): Flow<List<SharedTransportTrip>>

    @Query("SELECT * FROM shared_transports WHERE tripId = :tripId")
    suspend fun getTripById(tripId: String): SharedTransportTrip?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrip(trip: SharedTransportTrip)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrips(trips: List<SharedTransportTrip>)
}
