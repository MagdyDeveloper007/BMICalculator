package developer007.magdy.bmicalculator

object BmiCalculator {
    fun calculate(weightKg: Double, heightCm: Double): Double {
        require(weightKg > 0) { "Weight must be > 0" }
        require(heightCm > 0) { "Height must be > 0" }
        val heightM = heightCm / 100.0
        return weightKg / (heightM * heightM)
    }
}