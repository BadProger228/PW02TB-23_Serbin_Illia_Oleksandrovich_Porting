package com.example.wastefuelcalculator

class EmissionCalculator {

    fun totalEmission(rate: Double, q: Double, b: Double): Double {
        return (rate * q * b) / 1_000_000
    }

    fun emissionRate(props: FuelProperties, efficiency: Double): Double {
        val m = props.moist ?: 0.0
        return (1_000_000 / props.qValue) *
                props.alpha *
                (props.ash / (100 - m)) *
                (1 - efficiency)
    }
}