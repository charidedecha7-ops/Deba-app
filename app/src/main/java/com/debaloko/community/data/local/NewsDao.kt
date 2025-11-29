package com.debaloko.community.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.debaloko.community.data.model.News

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY timestamp DESC")
    fun getAllNews(): LiveData<List<News>>

    @Query("SELECT * FROM news WHERE language = :lang ORDER BY timestamp DESC")
    fun getNewsByLanguage(lang: String): LiveData<List<News>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(news: List<News>)

    @Query("DELETE FROM news")
    suspend fun deleteAll()
}
