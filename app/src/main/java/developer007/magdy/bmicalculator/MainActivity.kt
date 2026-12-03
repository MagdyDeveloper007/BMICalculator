package developer007.magdy.bmicalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import developer007.magdy.bmicalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener {

            val weightStr = binding.etWeight.text.toString().trim()
            val heightStr = binding.etHeight.text.toString().trim()

            // Validation
            if (weightStr.isEmpty() || heightStr.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.please_enter_weight_and_height), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val weight = weightStr.toDoubleOrNull()
            val heightCm = heightStr.toDoubleOrNull()

            if (weight == null || heightCm == null || weight <= 0 || heightCm <= 0) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Formula: BMI = weight (kg) / (height (m) * height (m))
            val heightM = heightCm / 100
            val bmi = weight / (heightM * heightM)

            // Format to 1 decimal: e.g. 22.9
            val bmiFormatted = String.format(getString(R.string._1f_format), bmi)
            binding.tvResult.text = getString(R.string.your_bmi_format, bmiFormatted)

            when {
                bmi < 18.5 -> {
                    binding.tvCategory.text = getString(R.string.underweight)
                    binding.tvCategory.setTextColor(
                        ContextCompat.getColor(
                            this,
                            android.R.color.holo_blue_dark
                        )
                    )
                }

                bmi < 25 -> {
                    binding.tvCategory.text = getString(R.string.normal)
                    binding.tvCategory.setTextColor(
                        ContextCompat.getColor(
                            this,
                            android.R.color.holo_green_dark
                        )
                    )
                }

                bmi < 30 -> {
                    binding.tvCategory.text = getString(R.string.overweight)
                    binding.tvCategory.setTextColor(
                        ContextCompat.getColor(
                            this,
                            android.R.color.holo_orange_dark
                        )
                    )
                }

                else -> {
                    binding.tvCategory.text = getString(R.string.obese)
                    binding.tvCategory.setTextColor(
                        ContextCompat.getColor(
                            this,
                            android.R.color.holo_red_dark
                        )
                    )
                }
            }
        }
    }
}