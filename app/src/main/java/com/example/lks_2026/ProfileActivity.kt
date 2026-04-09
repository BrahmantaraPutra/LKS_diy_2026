package com.example.lks_2026

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class ProfileActivity : AppCompatActivity() {

    private lateinit var btnlogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.profile_form)

        btnlogout = findViewById(R.id.btn_logout)

        btnlogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}