package com.kelompokf.boostbrain

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class QuizStep2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_step2)
        
        val session = SessionManager(this)
        
        // Membaca level yang sebelumnya dipilih jika diteruskan via Intent
        val selectedLevel = intent.getStringExtra("LEVEL") ?: "Belum Pilih Jenjang"

        // Topbar
        findViewById<TextView>(R.id.txtXP)?.text = "${session.getUserXP()} XP"
        val name = session.getUserName()
        val initials = name.split(" ").take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("")
        findViewById<TextView>(R.id.txtUserInitials)?.text = if (initials.isNotEmpty()) initials else "U"
        
        findViewById<ImageView>(R.id.btnBack)?.setOnClickListener { finish() }

        // Logic Navigasi ke Step 3 dengan membawa nama mata pelajaran
        fun moveToStep3(subject: String) {
            val intent = Intent(this, QuizStep3Activity::class.java)
            intent.putExtra("LEVEL", selectedLevel)
            intent.putExtra("SUBJECT", subject)
            startActivity(intent)
        }

        findViewById<View>(R.id.cardMath)?.setOnClickListener { moveToStep3("Matematika") }
        findViewById<View>(R.id.cardEnglish)?.setOnClickListener { moveToStep3("Bahasa Inggris") }
        findViewById<View>(R.id.cardScience)?.setOnClickListener { moveToStep3("IPA") }
        
        // Untuk Banner Logika, baik klik seluruh kartu maupun tombol spesifik
        findViewById<View>(R.id.cardLogic)?.setOnClickListener { moveToStep3("Tes Logika") }
        findViewById<Button>(R.id.btnLogic)?.setOnClickListener { moveToStep3("Tes Logika") }

        // Navigation Bar Bottom Setup
        findViewById<View>(R.id.navHome)?.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        findViewById<View>(R.id.navProfile)?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
    }
}
