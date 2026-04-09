package com.example.lks_2026.api

import androidx.annotation.BoolRes
import androidx.constraintlayout.widget.ReactiveGuide
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.Retrofit
import retrofit2.http.Body

data class RegisterRequest(
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val password: String,
    val password_confirmation: String
)

data class RegisterResponse(
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val updated_at: String,
    val created_at: String,
    val id: Int
)

data class LoginRequest(
    val email: String,
    val password: String
)


data class LoginResponse(
   val token: String
)







interface ApiServices {
    @POST("/register")
    suspend fun Register(@Body req: RegisterRequest): Response<RegisterResponse>

    @POST("/login")
    suspend fun Login(@Body req: LoginRequest): Response<LoginResponse>
}