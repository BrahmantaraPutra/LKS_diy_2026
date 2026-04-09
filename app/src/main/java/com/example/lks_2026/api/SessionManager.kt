package com.example.lks_2026.api

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("smart_session", Context.MODE_PRIVATE)

    companion object{
        private const val TOKEN_KEY = "auth_token"
        private const val KEEP_LOGIN_KEY = "keep_login"
    }

    fun saveSession(token: String, keepLogin: Boolean){
        val editor = prefs.edit()
        editor.putString(TOKEN_KEY, token)
        editor.putBoolean(KEEP_LOGIN_KEY, keepLogin)
        editor.apply()
    }

    fun getToken(): String? = prefs.getString(TOKEN_KEY, null)

    fun isKeepLogin(): Boolean = prefs.getBoolean(KEEP_LOGIN_KEY, false)

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}