package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "news")
data class News(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val category: String,
    val timestamp: Long,
    val imageUrl: String? = null,
    val language: String = "om" // om = Afaan Oromoo, am = Amharic
)
