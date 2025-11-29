package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cultural_resources")
data class CulturalResource(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val category: String, // aadaa, seenaa, afaan, barnootaa
    val mediaUrl: String? = null,
    val mediaType: String? = null, // image, video, audio, pdf
    val timestamp: Long,
    val language: String = "om"
)
