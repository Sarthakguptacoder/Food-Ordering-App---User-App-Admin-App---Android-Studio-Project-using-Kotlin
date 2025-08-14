package com.example.high_rise_rengecy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.high_rise_rengecy.databinding.ActivityPayOutBinding

class payOutActivity : AppCompatActivity() {
    lateinit var binding : ActivityPayOutBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPayOutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.confirmorderbutton.setOnClickListener{
            val bottomSheetDialog = CongratesBottomSheet()
            bottomSheetDialog.show(supportFragmentManager,"Test")

        }

    }
}