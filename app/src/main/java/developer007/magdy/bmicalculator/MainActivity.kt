package developer007.magdy.bmicalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import developer007.magdy.bmicalculator.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    // Single responsibility: only setup listeners here
    private fun setupListeners() {
        binding.btnCalculate.setOnClickListener {
            onCalculateClicked()
        }
    }

    private fun onCalculateClicked() {
        val weight = parseInput(binding.etWeight.text.toString())
        val heightCm = parseInput(binding.etHeight.text.toString())

        if (weight == null || heightCm == null) {
            showToast(R.string.please_enter_valid_numbers)
            return
        }

        if (weight <= 0 || heightCm <= 0) {
            showToast(R.string.please_enter_valid_numbers)
            return
        }

        val bmi = BmiCalculator.calculate(weight, heightCm)
        showResult(bmi)
    }

    private fun parseInput(input: String): Double? {
        return input.trim().toDoubleOrNull()
    }

    private fun showResult(bmi: Double) {
        // Locale.US fixes Arabic locale comma issue: 22,9 -> 22.9
        val bmiFormatted = String.format(Locale.US, "%.1f", bmi)
        binding.tvResult.text = getString(R.string.your_bmi_format, bmiFormatted)

        val category = BmiCategory.fromBmi(bmi)
        binding.tvCategory.text = getString(category.labelRes)
        binding.tvCategory.setTextColor(
            ContextCompat.getColor(this, category.colorRes)
        )
    }

    private fun showToast(messageRes: Int) {
        Toast.makeText(this, getString(messageRes), Toast.LENGTH_SHORT).show()
    }
}