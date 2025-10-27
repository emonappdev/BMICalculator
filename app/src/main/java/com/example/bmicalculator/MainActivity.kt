package com.example.bmicalculator

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bmicalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // -------------------------------------------------------------------------------



        val mater = 0.3048
        binding.button.setOnClickListener {

            val heightStr = binding.etHeight.text.toString().trim()
            val weightStr = binding.etWeight.text.toString().trim()


            if (heightStr.isEmpty()) {
                binding.etHeight.error = "Please enter your height"

            }

            if (weightStr.isEmpty()) {
                binding.etWeight.error = "Please enter your weight"

            }


            try {
                val height = heightStr.toDouble() * mater
                val weight = weightStr.toDouble()
                val bmiResult = weight / (height * height)

                val bmiType = when {
                    bmiResult in 1.0..18.5 ->"You are Underweight.\n\nTips:\n• Eat more frequently and increase your calorie intake.\n• Include high-protein foods like eggs, meat, and nuts.\n• Drink milk and healthy smoothies regularly.\n• Get enough sleep and reduce stress.\n• Do light strength exercises to build muscle."
                    bmiResult in 18.5..25.0 -> "You have a Normal weight.\n\nTips:\n• Maintain your healthy diet and active lifestyle.\n• Eat balanced meals with vegetables, fruits, and lean proteins.\n• Drink plenty of water daily.\n• Exercise regularly (at least 30 minutes a day).\n• Continue monitoring your BMI every few months."
                    bmiResult in 25.1..28.0 -> "You are Overweight.\n\nTips:\n• Reduce sugar and oily food intake.\n• Add more vegetables, fruits, and whole grains to your meals.\n• Exercise at least 5 days a week (cardio + strength training).\n• Avoid late-night eating.\n• Stay consistent and track your progress weekly."
                    else -> "You are Obese.\n\nTips:\n• Consult a doctor or nutritionist for a personalized weight loss plan.\n• Avoid junk food, processed sugar, and soft drinks.\n• Focus on low-calorie, high-fiber foods.\n• Exercise daily — start slow and increase gradually.\n• Get enough sleep and stay mentally positive."
                }


                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra("Bmi_score", bmiResult)
                intent.putExtra("Bmi_type", bmiType)
                startActivity(intent)

            } catch (e: Exception) {
                Toast.makeText(this, "Please enter valid numbers!", Toast.LENGTH_SHORT).show()
            }
        }
    }


}