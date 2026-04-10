package com.kelompokf.boostbrain

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // Binding Data ke UI
        val session = SessionManager(this)
        val txtGreeting = findViewById<TextView>(R.id.txtGreeting)
        val txtXP = findViewById<TextView>(R.id.txtXP)
        val txtInitials = findViewById<TextView>(R.id.txtUserInitials)
        val btnKlaim = findViewById<android.widget.Button>(R.id.btnKlaimXP)
        
        val name = session.getUserName()
        txtGreeting?.text = "Halo, ${name.split(" ")[0]}"
        txtXP?.text = "${session.getUserXP()} XP"
        
        // Logika Avatar Inisial (Max 2 huruf)
        val initials = name.split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .joinToString("")
        txtInitials?.text = if (initials.isNotEmpty()) initials else "U"

        // Tombol Klaim XP
        btnKlaim?.setOnClickListener {
            session.addXP(5)
            txtXP?.text = "${session.getUserXP()} XP"
            btnKlaim.text = "XP Sudah Diklaim"
            btnKlaim.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#B0BEC5"))
            btnKlaim.isEnabled = false
            android.widget.Toast.makeText(this, "Berhasil klaim harian: +5 XP!", android.widget.Toast.LENGTH_SHORT).show()
        }

        // Navigasi
        findViewById<View>(R.id.navProfile)?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
        }
        
        findViewById<View>(R.id.navQuiz)?.setOnClickListener {
            startActivity(Intent(this, QuizStep1Activity::class.java))
        }
        
        // Tombol Lanjutkan & Mulai Belajar (Redirect ke Quiz Step 1)
        findViewById<View>(R.id.btnMulaiBelajar)?.setOnClickListener {
            startActivity(Intent(this, QuizStep1Activity::class.java))
        }

        // Loading Screen Logic
        val overlay = findViewById<FrameLayout>(R.id.loadingOverlay)
        Handler(Looper.getMainLooper()).postDelayed({
            if (overlay != null) {
                overlay.animate().alpha(0f).setDuration(400).withEndAction {
                    overlay.visibility = View.GONE
                }
            }
        }, 1500)
    }
    
    override fun onResume() {
        super.onResume()
        // Update XP in case it changed in other activities
        val session = SessionManager(this)
        val txtXP = findViewById<TextView>(R.id.txtXP)
        txtXP?.text = "${session.getUserXP()} XP"
    }
}
