package com.kelompokf.boostbrain

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class QuizStep1Activity : AppCompatActivity() {

    private var selectedLevel = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_step1)
        
        val session = SessionManager(this)
        
        // Topbar
        findViewById<TextView>(R.id.txtXP)?.text = "${session.getUserXP()} XP"
        val name = session.getUserName()
        val initials = name.split(" ").take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("")
        findViewById<TextView>(R.id.txtUserInitials)?.text = if (initials.isNotEmpty()) initials else "U"
        
        findViewById<ImageView>(R.id.btnBack)?.setOnClickListener { finish() }

        // Cards Definition
        val card7 = findViewById<LinearLayout>(R.id.cardKelas7)
        val card8 = findViewById<LinearLayout>(R.id.cardKelas8)
        val card9 = findViewById<LinearLayout>(R.id.cardKelas9)

        val bgIcon7 = findViewById<FrameLayout>(R.id.bgIconKelas7)
        val bgIcon8 = findViewById<FrameLayout>(R.id.bgIconKelas8)
        val bgIcon9 = findViewById<FrameLayout>(R.id.bgIconKelas9)

        val title7 = findViewById<TextView>(R.id.titleKelas7)
        val title8 = findViewById<TextView>(R.id.titleKelas8)
        val title9 = findViewById<TextView>(R.id.titleKelas9)

        val desc7 = findViewById<TextView>(R.id.descKelas7)
        val desc8 = findViewById<TextView>(R.id.descKelas8)
        val desc9 = findViewById<TextView>(R.id.descKelas9)

        val icon7 = findViewById<ImageView>(R.id.iconKelas7)
        val icon8 = findViewById<ImageView>(R.id.iconKelas8)
        val icon9 = findViewById<ImageView>(R.id.iconKelas9)

        val radio7 = findViewById<ImageView>(R.id.radioKelas7)
        val radio8 = findViewById<ImageView>(R.id.radioKelas8)
        val radio9 = findViewById<ImageView>(R.id.radioKelas9)

        fun resetCards() {
            val unselectedBg = R.drawable.bg_quiz_card_unselected
            val emptyRadio = R.drawable.bg_radio_empty
            val blackText = Color.parseColor("#212121")
            val grayText = Color.parseColor("#757575")

            card7?.setBackgroundResource(unselectedBg)
            card8?.setBackgroundResource(unselectedBg)
            card9?.setBackgroundResource(unselectedBg)

            title7?.setTextColor(blackText)
            title8?.setTextColor(blackText)
            title9?.setTextColor(blackText)

            desc7?.setTextColor(grayText)
            desc8?.setTextColor(grayText)
            desc9?.setTextColor(grayText)

            radio7?.setBackgroundResource(emptyRadio)
            radio8?.setBackgroundResource(emptyRadio)
            radio9?.setBackgroundResource(emptyRadio)

            // Reset icon tint and backgrounds to original
            bgIcon7?.setBackgroundResource(R.drawable.bg_icon_orange)
            bgIcon8?.setBackgroundResource(R.drawable.bg_icon_blue_dark)
            bgIcon9?.setBackgroundResource(R.drawable.bg_icon_gray)
            
            icon7?.setColorFilter(Color.parseColor("#000000"))
            icon8?.setColorFilter(Color.parseColor("#FFFFFF"))
            icon9?.setColorFilter(Color.parseColor("#757575"))
        }

        fun selectCard(
            card: LinearLayout?, title: TextView?, desc: TextView?, 
            radio: ImageView?, levelCode: String
        ) {
            resetCards()
            card?.setBackgroundResource(R.drawable.bg_quiz_card_selected)
            title?.setTextColor(Color.parseColor("#002159"))
            desc?.setTextColor(Color.parseColor("#184e9c"))
            radio?.setBackgroundResource(R.drawable.ic_radio_checked)
            selectedLevel = levelCode
        }

        // Initialize logic state
        resetCards()
        // Kita nyalakan default Kelas 8 seperti pada mockup
        selectCard(card8, title8, desc8, radio8, "Kelas 8")

        card7?.setOnClickListener { selectCard(card7, title7, desc7, radio7, "Kelas 7") }
        card8?.setOnClickListener { selectCard(card8, title8, desc8, radio8, "Kelas 8") }
        card9?.setOnClickListener { selectCard(card9, title9, desc9, radio9, "Kelas 9") }

        findViewById<Button>(R.id.btnLanjutkan)?.setOnClickListener {
            if (selectedLevel.isEmpty()) {
                Toast.makeText(this, "Silakan pilih jenjang pendidikan dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            // Simpan jenjang yang dipilih ke sesi profil
            session.saveLevel(selectedLevel)
            
            val intent = Intent(this, QuizStep2Activity::class.java)
            intent.putExtra("LEVEL", selectedLevel)
            startActivity(intent)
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
