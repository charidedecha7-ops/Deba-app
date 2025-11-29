package com.debaloko.community.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "directory")
data class Directory(
    @PrimaryKey val id: String,
    val name: String,
    val type: String, // school, health, government, business
    val address: String,
    val phone: String? = null,
    val description: String? = null,
    val language: String = "om"
)
