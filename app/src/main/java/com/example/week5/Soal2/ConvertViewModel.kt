package com.example.week5.Soal2

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class ConvertViewModel : ViewModel(){

    var amount = mutableStateOf("")
    var fromCurrency = mutableStateOf("IDR")
    var toCurrency = mutableStateOf("USD")

    var result = mutableStateOf("")

    fun convert() {
        val amt = amount.value.toDoubleOrNull() ?: 0.0
        val res = ConvertSys.convert(fromCurrency.value, toCurrency.value, amt)
        result.value = String.format("%.2f", res)
    }
}