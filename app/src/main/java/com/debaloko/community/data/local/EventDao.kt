package com.debaloko.community.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.debaloko.community.data.model.Event

@Dao
interface EventDao {
    @Query("SELECT * FROM events WHERE eventDate >= :currentTime ORDER BY eventDate ASC")
    fun getUpcomingEvents(currentTime: Long): LiveData<List<Event>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<Event>)
}
