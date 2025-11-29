package com.debaloko.community.data.repository

import androidx.lifecycle.LiveData
import com.debaloko.community.data.local.FeedbackDao
import com.debaloko.community.data.model.Feedback
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID

class FeedbackRepository(private val feedbackDao: FeedbackDao) {
    private val firestore = FirebaseFirestore.getInstance()

    fun getAllFeedback(): LiveData<List<Feedback>> = feedbackDao.getAllFeedback()

    suspend fun submitFeedback(type: String, content: String, category: String?) {
        val feedback = Feedback(
            id = UUID.randomUUID().toString(),
            type = type,
            content = content,
            category = category,
            timestamp = System.currentTimeMillis()
        )
        
        feedbackDao.insert(feedback)
        
        try {
            firestore.collection("feedback")
                .document(feedback.id)
                .set(feedback)
        } catch (e: Exception) {
            // Will sync when online
        }
    }
}
