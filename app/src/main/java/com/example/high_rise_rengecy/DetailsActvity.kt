package com.example.high_rise_rengecy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.high_rise_rengecy.databinding.ActivityDetailsActvityBinding

class DetailsActvity : AppCompatActivity() {
    private lateinit var binding : ActivityDetailsActvityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsActvityBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val foodName = intent.getStringExtra("MenuItemName")
        val foodImage = intent.getIntExtra("MenuItemImage",0)
        binding.DetailFoodName.text = foodName
        binding.DetailImageView.setImageResource(foodImage)

        binding.imageButton.setOnClickListener {
            finish()

        }


    }
}