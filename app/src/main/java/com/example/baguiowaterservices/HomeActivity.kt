package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Buttons
        val btnWaterQuality = findViewById<Button>(R.id.btnWaterQuality)
        val btnWaterUsage = findViewById<Button>(R.id.btnWaterUsage)
        val btnMaintenance = findViewById<Button>(R.id.btnMaintenance)
        val btnReport = findViewById<Button>(R.id.btnReport)

        btnWaterQuality.setOnClickListener {
            Toast.makeText(this, "Go to Water Quality page", Toast.LENGTH_SHORT).show()
            // startActivity(Intent(this, WaterQualityActivity::class.java))
        }

        btnWaterUsage.setOnClickListener {
            Toast.makeText(this, "Go to Water Usage page", Toast.LENGTH_SHORT).show()
            // startActivity(Intent(this, WaterUsageActivity::class.java))
        }

        btnMaintenance.setOnClickListener {
            Toast.makeText(this, "Go to Maintenance page", Toast.LENGTH_SHORT).show()
            // startActivity(Intent(this, MaintenanceActivity::class.java))
        }

        btnReport.setOnClickListener {
            Toast.makeText(this, "Go to Report page", Toast.LENGTH_SHORT).show()
            // startActivity(Intent(this, ReportActivity::class.java))
        }

        // Bottom Navigation
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile page", Toast.LENGTH_SHORT).show()
                    // startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.nav_settings -> {
                    Toast.makeText(this, "Settings page", Toast.LENGTH_SHORT).show()
                    // startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
