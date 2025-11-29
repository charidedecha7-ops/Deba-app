package com.debaloko.community.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    
    fun formatTimestamp(timestamp: Long, locale: Locale = Locale.getDefault()): String {
        val sdf = SimpleDateFormat("MMM dd, yyyy", locale)
        return sdf.format(Date(timestamp))
    }
    
    fun formatDateTime(timestamp: Long, locale: Locale = Locale.getDefault()): String {
        val sdf = SimpleDateFormat("MMM dd, yyyy HH:mm", locale)
        return sdf.format(Date(timestamp))
    }
    
    fun getRelativeTime(timestamp: Long, context: android.content.Context): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        val seconds = diff / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        val days = hours / 24
        
        return when {
            seconds < 60 -> "Just now"
            minutes < 60 -> "$minutes min ago"
            hours < 24 -> "$hours hr ago"
            days < 7 -> "$days days ago"
            else -> formatTimestamp(timestamp)
        }
    }
}
