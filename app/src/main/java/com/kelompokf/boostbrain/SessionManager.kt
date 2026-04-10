package com.kelompokf.boostbrain

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("BoostBrainSession", Context.MODE_PRIVATE)

    companion object {
        const val KEY_IS_LOGGED_IN = "isLoggedIn"
        const val KEY_NAME = "userName"
        const val KEY_EMAIL = "userEmail"
        const val KEY_LEVEL = "userLevel"
        const val KEY_XP = "userXP"
    }

    fun loginUser(name: String, email: String) {
        val editor = prefs.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.putString(KEY_NAME, name)
        editor.putString(KEY_EMAIL, email)
        if (prefs.getInt(KEY_XP, -1) == -1) {
            editor.putInt(KEY_XP, 0)
        }
        editor.apply()
    }

    fun saveLevel(level: String) {
        prefs.edit().putString(KEY_LEVEL, level).apply()
    }

    fun getUserName(): String = prefs.getString(KEY_NAME, "User") ?: "User"
    fun getUserEmail(): String = prefs.getString(KEY_EMAIL, "") ?: ""
    fun getUserLevel(): String = prefs.getString(KEY_LEVEL, "Siswa Umum") ?: "Siswa Umum"
    fun getUserXP(): Int = prefs.getInt(KEY_XP, 0)
    
    fun addXP(amount: Int) {
        val currentXP = getUserXP()
        prefs.edit().putInt(KEY_XP, currentXP + amount).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun logout() {
        prefs.edit().clear().apply()
    }
}
