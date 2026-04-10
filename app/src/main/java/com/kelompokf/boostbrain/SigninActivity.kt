package com.kelompokf.boostbrain

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SigninActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var btnLogin: Button
    lateinit var forgotPassword: TextView
    lateinit var signUp: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)

        // Hubungkan ke XML
        email = findViewById(R.id.etEmail)
        password = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnSignIn)
        forgotPassword = findViewById(R.id.txtForgotPassword)
        signUp = findViewById(R.id.txtSignup)

        // Pindah ke Sign Up
        signUp.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // Pindah ke Reset Password
        forgotPassword.setOnClickListener {
            startActivity(Intent(this, ResetPasswordActivity::class.java))
        }

        // LOGIN LOGIC
        btnLogin.setOnClickListener {

            val inputEmail = email.text.toString().trim()
            val inputPassword = password.text.toString().trim()
            var isValid = true

            // Validasi email
            if (inputEmail.isEmpty()) {
                email.error = "Email tidak boleh kosong"
                isValid = false
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(inputEmail).matches()) {
                email.error = "Format email tidak valid"
                isValid = false
            }

            // Validasi password
            if (inputPassword.isEmpty()) {
                password.error = "Password tidak boleh kosong"
                isValid = false
            }

            if (!isValid) return@setOnClickListener

            // Validasi dummy (sementara)
            if (inputEmail == "admin@gmail.com" && inputPassword == "123456") {
                // Set default admin session
                val sessionManager = SessionManager(this)
                sessionManager.loginUser("Aditya Pratama", inputEmail)
                if (sessionManager.getUserXP() < 12450) {
                    sessionManager.addXP(12450 - sessionManager.getUserXP())
                }

                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Email atau Password salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}