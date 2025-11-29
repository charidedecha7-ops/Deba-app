package com.debaloko.community.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.debaloko.community.data.model.ServiceRequest

@Dao
interface ServiceRequestDao {
    @Query("SELECT * FROM service_requests ORDER BY timestamp DESC")
    fun getAllRequests(): LiveData<List<ServiceRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(request: ServiceRequest)

    @Query("UPDATE service_requests SET status = :status WHERE id = :id")
    suspend fun updateStatus(id: String, status: String)
}
