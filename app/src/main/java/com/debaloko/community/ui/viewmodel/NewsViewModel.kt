package com.debaloko.community.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.debaloko.community.DebaLokoApp
import com.debaloko.community.data.model.News
import com.debaloko.community.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NewsRepository
    val news: LiveData<List<News>>

    init {
        val newsDao = (application as DebaLokoApp).database.newsDao()
        repository = NewsRepository(newsDao)
        news = repository.getAllNews()
        
        viewModelScope.launch {
            repository.syncNews()
        }
    }
}
