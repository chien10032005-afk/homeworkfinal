package com.example.baithuchanhcuoi


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ThemeViewModel(private val dataStore: ThemeDataStore) : ViewModel() {

    private val _theme = MutableStateFlow(0)
    val theme: StateFlow<Int> = _theme

    init {
        viewModelScope.launch {
            dataStore.getTheme.collect {
                _theme.value = it
            }
        }
    }

    fun saveTheme(value: Int) {
        viewModelScope.launch {
            dataStore.saveTheme(value)
        }
    }
}


