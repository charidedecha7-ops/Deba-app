package com.debaloko.community.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.debaloko.community.data.model.Directory

@Dao
interface DirectoryDao {
    @Query("SELECT * FROM directory ORDER BY name ASC")
    fun getAllDirectories(): LiveData<List<Directory>>

    @Query("SELECT * FROM directory WHERE type = :type ORDER BY name ASC")
    fun getDirectoriesByType(type: String): LiveData<List<Directory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(directories: List<Directory>)
}
