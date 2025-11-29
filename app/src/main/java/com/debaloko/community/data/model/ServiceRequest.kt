package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "service_requests")
data class ServiceRequest(
    @PrimaryKey val id: String,
    val type: String, // water, road, health, other
    val description: String,
    val location: String,
    val status: String = "pending", // pending, in_progress, resolved
    val timestamp: Long,
    val userId: String? = null
)
