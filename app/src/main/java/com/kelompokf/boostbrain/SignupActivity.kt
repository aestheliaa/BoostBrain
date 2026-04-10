package com.kelompokf.boostbrain

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {

    lateinit var name: EditText
    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var btnSignup: Button
    lateinit var txtSignin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)

        // Hubungkan ke XML
        name = findViewById(R.id.etName)
        email = findViewById(R.id.etEmail)
        password = findViewById(R.id.etPassword)
        btnSignup = findViewById(R.id.btnSignup)
        txtSignin = findViewById(R.id.txtSignin)

        // Pindah ke Sign In
        txtSignin.setOnClickListener {
            startActivity(Intent(this, SigninActivity::class.java))
            finish()
        }

        // LOGIC SIGN UP
        btnSignup.setOnClickListener {

            val inputName = name.text.toString().trim()
            val inputEmail = email.text.toString().trim()
            val inputPassword = password.text.toString().trim()
            var isValid = true

            // Validasi nama
            if (inputName.isEmpty()) {
                name.error = "Nama tidak boleh kosong"
                isValid = false
            }

            // Validasi email
            if (inputEmail.isEmpty()) {
                email.error = "Email tidak boleh kosong"
                isValid = false
            } else if (!Patterns.EMAIL_ADDRESS.matcher(inputEmail).matches()) {
                email.error = "Format email tidak valid"
                isValid = false
            }


            // Validasi password
            if (inputPassword.isEmpty()) {
                password.error = "Password tidak boleh kosong"
                isValid = false
            } else if (inputPassword.length < 6) {
                password.error = "Password minimal 6 karakter"
                isValid = false
            }

            if (!isValid) return@setOnClickListener

            // Simpan Profil ke Bawah Tanah (Sesi Lokal)
            val sessionManager = SessionManager(this)
            sessionManager.loginUser(inputName, inputEmail)

            Toast.makeText(this, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()

            // Langsung masuk Home karena sudah buat sesi
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}