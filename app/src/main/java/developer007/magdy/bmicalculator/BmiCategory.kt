package developer007.magdy.bmicalculator

import androidx.annotation.ColorRes
import androidx.annotation.StringRes

enum class BmiCategory(
    @StringRes val labelRes: Int,
    @ColorRes val colorRes: Int
) {
    UNDERWEIGHT(R.string.underweight, R.color.category_underweight),
    NORMAL(R.string.normal, R.color.category_normal),
    OVERWEIGHT(R.string.overweight, R.color.category_overweight),
    OBESE(R.string.obese, R.color.category_obese);

    companion object {
        fun fromBmi(bmi: Double): BmiCategory {
            return when {
                bmi < 18.5 -> UNDERWEIGHT
                bmi < 25.0 -> NORMAL
                bmi < 30.0 -> OVERWEIGHT
                else -> OBESE
            }
        }
    }
}