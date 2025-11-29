package com.debaloko.community.data.repository

import androidx.lifecycle.LiveData
import com.debaloko.community.data.local.ServiceRequestDao
import com.debaloko.community.data.model.ServiceRequest
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID

class ServiceRequestRepository(private val serviceRequestDao: ServiceRequestDao) {
    private val firestore = FirebaseFirestore.getInstance()

    fun getAllRequests(): LiveData<List<ServiceRequest>> = serviceRequestDao.getAllRequests()

    suspend fun submitRequest(type: String, description: String, location: String) {
        val request = ServiceRequest(
            id = UUID.randomUUID().toString(),
            type = type,
            description = description,
            location = location,
            timestamp = System.currentTimeMillis()
        )
        
        serviceRequestDao.insert(request)
        
        try {
            firestore.collection("service_requests")
                .document(request.id)
                .set(request)
        } catch (e: Exception) {
            // Will sync when online
        }
    }
}
