package com.example.high_rise_rengecy

import android.os.Bundle
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.high_rise_rengecy.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private val binding: ActivityLoginBinding by lazy{
        ActivityLoginBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.loginbutton.setOnClickListener{
            val intent=Intent(this,SiginActivity::class.java)
            startActivity(intent)
        }
        binding.signupbutton.setOnClickListener{
            val intent=Intent(this,SiginActivity::class.java)
            startActivity(intent)
        }

    }
}