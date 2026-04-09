package com.example.lks_2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnbayar: Button
    private lateinit var btnprofile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main_form)

         btnbayar = findViewById(R.id.btn_bayar_main)
         btnprofile = findViewById(R.id.btn_profile_main)

        btnbayar.setOnClickListener {
            startActivity(Intent(this, InvoiceActivity::class.java))
        }

        btnprofile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }



}