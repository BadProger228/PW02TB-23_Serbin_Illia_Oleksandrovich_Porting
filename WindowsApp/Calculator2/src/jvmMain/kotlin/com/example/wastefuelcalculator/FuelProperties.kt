package com.example.wastefuelcalculator

data class FuelProperties(
    val qValue: Double,
    val ash: Double,
    val alpha: Double,
    val moist: Double? = null
)