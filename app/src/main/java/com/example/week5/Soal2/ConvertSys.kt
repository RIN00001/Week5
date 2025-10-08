package com.example.week5.Soal2

object ConvertSys {

//Manual dulu karna di soalnya masih 5 hehe, nanti kalo banyak pake Currency Rate
    private val convertRate = mapOf(
        "USD" to mapOf("IDR" to 15000.0, "SGD" to 1.36, "JPY" to 145.0),
        "IDR" to mapOf("USD" to 0.000067, "SGD" to 0.000091, "JPY" to 0.0097),
        "SGD" to mapOf("USD" to 0.74, "IDR" to 11000.0, "JPY" to 106.0),
        "JPY" to mapOf("USD" to 0.0069, "IDR" to 92.0, "SGD" to 0.0094)
    )

    fun convert(from: String, to: String, amount: Double): Double {
        val rate = convertRate[from]?.get(to) ?: 1.0
        return amount * rate
    }
}