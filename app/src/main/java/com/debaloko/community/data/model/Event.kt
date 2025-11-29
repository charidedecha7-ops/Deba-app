package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class Event(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val location: String,
    val eventDate: Long,
    val category: String, // market, meeting, cultural, educational
    val language: String = "om"
)
