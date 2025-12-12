package com.example.myapplicationlab1.viewmodels

import androidx.lifecycle.ViewModel
import com.example.myapplicationlab1.data.ZodiacRepository

class ZodiacViewModel : ViewModel() {

    val signs = ZodiacRepository.zodiacSigns

    fun getRandomPrediction(): String {
        return ZodiacRepository.predictions.random()
    }
}
