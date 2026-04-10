package com.kelompokf.boostbrain

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class QuizStep3Activity : AppCompatActivity() {

    private var selectedDifficulty = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_step3)
        
        val session = SessionManager(this)
        
        // Membaca level dan subjek yang sebelumnya dipilih
        val selectedLevel = intent.getStringExtra("LEVEL") ?: "Belum Pilih Jenjang"
        val selectedSubject = intent.getStringExtra("SUBJECT") ?: "Belum Pilih MatPel"

        // Topbar
        findViewById<TextView>(R.id.txtXP)?.text = "${session.getUserXP()} XP"
        val name = session.getUserName()
        val initials = name.split(" ").take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("")
        findViewById<TextView>(R.id.txtUserInitials)?.text = if (initials.isNotEmpty()) initials else "U"
        
        findViewById<ImageView>(R.id.btnBack)?.setOnClickListener { finish() }

        // Komponen Mudah
        val cardEasy = findViewById<ConstraintLayout>(R.id.cardEasy)
        val iconFrameEasy = findViewById<FrameLayout>(R.id.iconFrameEasy)
        val iconEasy = findViewById<ImageView>(R.id.iconEasy)
        val titleEasy = findViewById<TextView>(R.id.titleEasy)
        val descEasy = findViewById<TextView>(R.id.descEasy)
        val xpTextEasy = findViewById<TextView>(R.id.xpTextEasy)
        val lblPerEasy = findViewById<TextView>(R.id.lblPerEasy)
        val badgeEasy = findViewById<ImageView>(R.id.badgeEasy)

        // Komponen Sedang
        val cardMedium = findViewById<ConstraintLayout>(R.id.cardMedium)
        val iconFrameMedium = findViewById<FrameLayout>(R.id.iconFrameMedium)
        val iconMedium = findViewById<ImageView>(R.id.iconMedium)
        val titleMedium = findViewById<TextView>(R.id.titleMedium)
        val descMedium = findViewById<TextView>(R.id.descMedium)
        val xpTextMedium = findViewById<TextView>(R.id.xpTextMedium)
        val lblPerMedium = findViewById<TextView>(R.id.lblPerMedium)
        val badgeMedium = findViewById<ImageView>(R.id.badgeMedium)

        // Komponen Sulit
        val cardHard = findViewById<ConstraintLayout>(R.id.cardHard)
        val iconFrameHard = findViewById<FrameLayout>(R.id.iconFrameHard)
        val iconHard = findViewById<ImageView>(R.id.iconHard)
        val titleHard = findViewById<TextView>(R.id.titleHard)
        val descHard = findViewById<TextView>(R.id.descHard)
        val xpTextHard = findViewById<TextView>(R.id.xpTextHard)
        val lblPerHard = findViewById<TextView>(R.id.lblPerHard)
        val badgeHard = findViewById<ImageView>(R.id.badgeHard)

        fun resetCards() {
            val unselectedBg = R.drawable.bg_quiz_card_unselected
            val blackText = Color.parseColor("#212121")
            val grayText = Color.parseColor("#757575")
            val grayLabel = Color.parseColor("#9E9E9E")

            // Reset Mudah
            cardEasy?.setBackgroundResource(unselectedBg)
            titleEasy?.setTextColor(blackText)
            descEasy?.setTextColor(grayText)
            xpTextEasy?.setTextColor(Color.parseColor("#005db9"))
            lblPerEasy?.setTextColor(grayLabel)
            iconFrameEasy?.setBackgroundResource(R.drawable.bg_icon_box_light_blue)
            iconEasy?.setColorFilter(Color.parseColor("#5C9EFC"))
            badgeEasy?.visibility = View.GONE

            // Reset Sedang
            cardMedium?.setBackgroundResource(unselectedBg)
            titleMedium?.setTextColor(blackText)
            descMedium?.setTextColor(grayText)
            xpTextMedium?.setTextColor(Color.parseColor("#005db9"))
            lblPerMedium?.setTextColor(grayLabel)
            iconFrameMedium?.setBackgroundResource(R.drawable.bg_icon_box_light_blue)
            iconMedium?.setColorFilter(Color.parseColor("#5C9EFC"))
            badgeMedium?.visibility = View.GONE

            // Reset Sulit
            cardHard?.setBackgroundResource(unselectedBg)
            titleHard?.setTextColor(blackText)
            descHard?.setTextColor(grayText)
            xpTextHard?.setTextColor(Color.parseColor("#B77B13"))
            lblPerHard?.setTextColor(grayLabel)
            iconFrameHard?.setBackgroundResource(R.drawable.bg_icon_box_soft_orange)
            iconHard?.setColorFilter(Color.parseColor("#B77B13"))
            badgeHard?.visibility = View.GONE
        }

        fun selectDifficulty(difficulty: String) {
            resetCards()
            selectedDifficulty = difficulty
            
            val selectedBg = R.drawable.bg_quiz_card_selected
            val darkBlueText = Color.parseColor("#002159")
            val midBlueText = Color.parseColor("#184e9c")

            if (difficulty == "Mudah") {
                cardEasy?.setBackgroundResource(selectedBg)
                titleEasy?.setTextColor(darkBlueText)
                descEasy?.setTextColor(midBlueText)
                xpTextEasy?.setTextColor(Color.WHITE)
                lblPerEasy?.setTextColor(midBlueText)
                iconFrameEasy?.setBackgroundResource(R.drawable.bg_icon_box_trans_white)
                iconEasy?.setColorFilter(Color.WHITE)
                badgeEasy?.visibility = View.VISIBLE
            } else if (difficulty == "Sedang") {
                cardMedium?.setBackgroundResource(selectedBg)
                titleMedium?.setTextColor(darkBlueText)
                descMedium?.setTextColor(midBlueText)
                xpTextMedium?.setTextColor(Color.WHITE)
                lblPerMedium?.setTextColor(midBlueText)
                iconFrameMedium?.setBackgroundResource(R.drawable.bg_icon_box_trans_white)
                iconMedium?.setColorFilter(Color.WHITE)
                badgeMedium?.visibility = View.VISIBLE
            } else if (difficulty == "Sulit") {
                cardHard?.setBackgroundResource(selectedBg)
                titleHard?.setTextColor(darkBlueText)
                descHard?.setTextColor(midBlueText)
                xpTextHard?.setTextColor(Color.WHITE)
                lblPerHard?.setTextColor(midBlueText)
                iconFrameHard?.setBackgroundResource(R.drawable.bg_icon_box_trans_white)
                iconHard?.setColorFilter(Color.WHITE)
                badgeHard?.visibility = View.VISIBLE
            }
        }

        // Inisialisasi State: Pilih Sedang sebagai Default (Sesuai Mockup)
        selectDifficulty("Sedang")

        cardEasy?.setOnClickListener { selectDifficulty("Mudah") }
        cardMedium?.setOnClickListener { selectDifficulty("Sedang") }
        cardHard?.setOnClickListener { selectDifficulty("Sulit") }

        findViewById<Button>(R.id.btnMulaiKuis)?.setOnClickListener {
            // Simulasi mulai kuis
            val finalIntentData = "Memulai Kuis $selectedSubject\n($selectedLevel - $selectedDifficulty)"
            Toast.makeText(this, finalIntentData, Toast.LENGTH_LONG).show()
        }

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
