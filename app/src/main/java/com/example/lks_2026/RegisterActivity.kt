package com.example.lks_2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import javax.security.auth.callback.PasswordCallback
import androidx.lifecycle.lifecycleScope
import com.example.lks_2026.api.RegisterRequest
import kotlinx.coroutines.launch
import com.example.lks_2026.api.*

class RegisterActivity : AppCompatActivity() {

    private lateinit var fullname : EditText
    private lateinit var alamat: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var confirm:  EditText
    private lateinit var btnregis : Button
    private lateinit var linklogin : TextView

    private lateinit var phone: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.registrer_form)

         fullname = findViewById(R.id.txt_fullname)
         alamat  = findViewById(R.id.txt_alamat)
         email = findViewById(R.id.txt_email)
         password = findViewById(R.id.txt_password)
        confirm = findViewById(R.id.txt_confirm)
        btnregis = findViewById(R.id.btn_regis)
        linklogin = findViewById(R.id.link_login)
        phone  = findViewById(R.id.txt_phone)

        linklogin.setOnClickListener {
            finish()
        }

        btnregis.setOnClickListener {
            newregis()
        }

    }

    private fun newregis(){
        val Fullname = fullname.toString().trim()
        val Alamat =  alamat.toString().trim()
        val Email = email.toString().trim()
        val Phone = phone.toString().trim()
        val Password = password.toString().trim()
        val Confirm = confirm.toString().trim()

        if(Fullname.isEmpty() || Alamat.isEmpty() || Email.isEmpty() || Password.isEmpty() || Confirm.isEmpty())
        {
            Toast.makeText(this, "Semua field wajib di isi", Toast.LENGTH_SHORT).show()
            return
        }

        if(Password.length < 8){
            Toast.makeText(this, "Password minimal 8 Karakter", Toast.LENGTH_SHORT).show()
        }

        if(Password != Confirm){
            Toast.makeText(this, "Password harus sama", Toast.LENGTH_SHORT).show()
        }





        lifecycleScope.launch {
            try{
                val request = RegisterRequest(Fullname, Email, Phone, Alamat, Password, Confirm)
                val response = ApiClient.instance.Register(request)

                if(!response.isSuccessful)
                {
                    Toast.makeText(this@RegisterActivity, "Registrasi berhasil!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@RegisterActivity, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                } else{
                    Toast.makeText(this@RegisterActivity, "Gagal registrasi Email sudah di gunakan",
                        Toast.LENGTH_SHORT).show()
                }
            } catch (ex: Exception)
            {
                Toast.makeText(this@RegisterActivity, "Koneksi error: ${ex.message}",
                    Toast.LENGTH_SHORT).show()
            }
        }


    }
}