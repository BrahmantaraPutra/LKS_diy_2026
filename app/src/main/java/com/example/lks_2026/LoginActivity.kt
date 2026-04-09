package com.example.lks_2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.content.Context
import com.example.lks_2026.api.ApiServices
import com.example.lks_2026.api.LoginRequest
import com.example.lks_2026.api.LoginResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.SharedPreferences
import android.widget.Toast
import androidx.navigationevent.NavigationEventDispatcherOwner

class LoginActivity : AppCompatActivity() {

    private lateinit var email: EditText
    private lateinit var password: EditText

    private lateinit var btnlogin: Button

    private lateinit var linkregis: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login_form)

        email = findViewById(R.id.txt_email)
        password = findViewById(R.id.txt_password)
        btnlogin = findViewById(R.id.btn_login)
        linkregis = findViewById(R.id.link_login)

        linkregis.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnlogin.setOnClickListener {
            LogicLogin()
        }
    }

    val retrofit = Retrofit.Builder()
        .baseUrl("https://yourapi.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authService = retrofit.create(ApiServices::class.java)


    private fun LogicLogin(){
        val Email = email.toString().trim()
        val Password = password.toString().trim()

        if(Email.isEmpty() || Password.isEmpty()){
            Toast.makeText(this, "Semua filed wajib di isi", Toast.LENGTH_SHORT).show()
            return;
        }

        startActivity(Intent(this, MainActivity::class.java))
    }
}