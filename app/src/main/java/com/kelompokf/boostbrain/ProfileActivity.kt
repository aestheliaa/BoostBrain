package com.kelompokf.boostbrain

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        
        val session = SessionManager(this)

        // Binding Teks Identitas
        val txtFullName = findViewById<TextView>(R.id.txtFullName)
        val txtUserLevel = findViewById<TextView>(R.id.txtUserLevel)
        val txtAvatarInitials = findViewById<TextView>(R.id.txtAvatarInitials)
        val txtProfileXP = findViewById<TextView>(R.id.txtProfileXP)

        val name = session.getUserName()
        txtFullName?.text = name
        
        // Logika Avatar Inisial Dinamis
        val initials = name.split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .joinToString("")
        txtAvatarInitials?.text = if (initials.isNotEmpty()) initials else "U"

        // Format Angka XP (Bila lebih dari 1000, beri titik)
        val xp = session.getUserXP()
        val xpFormatted = String.format("%,d", xp).replace(',', '.')
        txtProfileXP?.text = xpFormatted

        // Menampilkan Jenjang — hanya tampil jika sudah dipilih saat kuis
        val level = session.getUserLevel()
        if (level.isNotEmpty() && level != "Siswa Umum") {
            txtUserLevel?.text = level.uppercase()
            txtUserLevel?.visibility = android.view.View.VISIBLE
        } else {
            txtUserLevel?.visibility = android.view.View.GONE
        }

        // Fungsionalitas Tombol
        findViewById<ImageView>(R.id.btnBack)?.setOnClickListener { finish() }

        // Fitur Minta Login Ulang (Logout)
        findViewById<LinearLayout>(R.id.btnLogout)?.setOnClickListener {
            // Hapus Data Sesi
            session.logout()
            Toast.makeText(this, "Berhasil Keluar Akun", Toast.LENGTH_SHORT).show()
            
            // Redirect dan Hapus History Navigasi
            val intent = Intent(this, SigninActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // Navigasi Bawah
        findViewById<View>(R.id.navHome)?.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        
        findViewById<View>(R.id.navQuiz)?.setOnClickListener {
            startActivity(Intent(this, QuizStep1Activity::class.java))
        }
    }
}
