package com.debaloko.community.data.repository

import androidx.lifecycle.LiveData
import com.debaloko.community.data.local.NewsDao
import com.debaloko.community.data.model.News
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class NewsRepository(private val newsDao: NewsDao) {
    private val firestore = FirebaseFirestore.getInstance()

    fun getAllNews(): LiveData<List<News>> = newsDao.getAllNews()

    suspend fun syncNews() {
        try {
            val snapshot = firestore.collection("news").get().await()
            val newsList = snapshot.documents.mapNotNull { doc ->
                doc.toObject(News::class.java)?.copy(id = doc.id)
            }
            newsDao.insertAll(newsList)
        } catch (e: Exception) {
            // Handle offline mode - data already in local DB
        }
    }
}
