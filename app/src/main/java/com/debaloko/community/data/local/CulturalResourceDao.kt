package com.debaloko.community.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.debaloko.community.data.model.CulturalResource

@Dao
interface CulturalResourceDao {
    @Query("SELECT * FROM cultural_resources ORDER BY timestamp DESC")
    fun getAllResources(): LiveData<List<CulturalResource>>

    @Query("SELECT * FROM cultural_resources WHERE category = :category ORDER BY timestamp DESC")
    fun getResourcesByCategory(category: String): LiveData<List<CulturalResource>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(resources: List<CulturalResource>)
}
