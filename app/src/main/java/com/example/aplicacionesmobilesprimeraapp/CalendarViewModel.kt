package com.example.aplicacionesmobilesprimeraapp

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CalendarViewModel : ViewModel() {

    private val _matches = MutableLiveData<Map<String, List<Match>>>()
    val matches: LiveData<Map<String, List<Match>>> = _matches

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadMatches()
    }

    private fun loadMatches() {
        viewModelScope.launch {
            _isLoading.value = true

            val data = MatchRepository.getMockMatches()
            Log.d("WorldCup", "Total partidos: ${data.size}")

            val grouped = MatchRepository.groupMatchesByDate(data)
            Log.d("WorldCup", "Fechas agrupadas: ${grouped.keys}")

            _matches.value = grouped
            _isLoading.value = false
        }
    }
}