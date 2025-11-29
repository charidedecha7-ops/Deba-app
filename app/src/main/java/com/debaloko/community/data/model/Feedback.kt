package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "feedback")
data class Feedback(
    @PrimaryKey val id: String,
    val type: String, // yaada (feedback), gorsa (suggestion), komii (complaint)
    val content: String,
    val category: String? = null,
    val status: String = "ergame", // ergame (sent), ilaalame (reviewed), deebii_kennameef (responded)
    val timestamp: Long,
    val userId: String? = null
)
