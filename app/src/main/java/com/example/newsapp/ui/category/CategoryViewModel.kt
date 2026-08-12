package com.example.newsapp.ui.category

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor() : ViewModel() {
    private val _categories = MutableStateFlow(
        listOf("Business", "Entertainment", "General", "Health", "Science", "Sports", "Technology")
    )
    val categories: StateFlow<List<String>> = _categories.asStateFlow()
}