package com.example.icetask3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    //   array containing 5 temperature values
    private val temperatures = arrayOf(25, 30, 22, 28, 26)

    private lateinit var temperatureDisplay: TextView
    private lateinit var processButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        temperatureDisplay = findViewById(R.id.temperatureDisplay)
        processButton = findViewById(R.id.processButton)

        // When button is clicked, perform calculations
        processButton.setOnClickListener {
            processTemperatures()
        }
    }

    private fun processTemperatures() {
        val outputBuilder = StringBuilder()

        // Display all temperatures (each on a new line)
        outputBuilder.append("Temperatures recorded:\n")
        for (temp in temperatures) {
            outputBuilder.append("$temp°C\n")
        }
        outputBuilder.append("\n")

        // Calculate the total and find the highest temperature
        var totalTemperature = 0
        var highestTemperature = temperatures[0] // Assume first element is highest initially

        for (temp in temperatures) {
            totalTemperature += temp
            if (temp > highestTemperature) {
                highestTemperature = temp
            }
        }
        outputBuilder.append("Total Temperature: $totalTemperature°C\n")

        // Calculate the average temperature
        val averageTemperature = totalTemperature.toDouble() / temperatures.size
        
        // Format average to two decimal places using string template and format
        val formattedAverage = "%.2f".format(averageTemperature)
        outputBuilder.append("Average Temperature: $formattedAverage°C\n")

        // Display the highest temperature
        outputBuilder.append("Highest Temperature: $highestTemperature°C\n")

        // Update the TextView with results
        temperatureDisplay.text = outputBuilder.toString()
    }
}
