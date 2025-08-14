package com.example.high_rise_rengecy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.high_rise_rengecy.databinding.ActivityMainBinding
import com.example.high_rise_rengecy.databinding.NotificationItemBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Get NavController using NavHostFragment (more reliable method)
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.fragmentcontainerview) as NavHostFragment
        val navController = navHostFragment.navController
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.setupWithNavController(navController)
        binding.notificationButton.setOnClickListener{
            val bottomSheetDialog = Notification_Bottom_fragment()
            bottomSheetDialog.show(supportFragmentManager, "Test")

        }
    }
}