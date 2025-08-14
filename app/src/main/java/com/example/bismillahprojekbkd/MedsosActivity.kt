package com.example.bismillahprojekbkd

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.net.Uri
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.cardview.widget.CardView

class MedsosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_medsos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val cardWebBkd = findViewById<androidx.cardview.widget.CardView>(R.id.cardwebbkd)
        cardWebBkd.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bkd.jatengprov.go.id/"))
            startActivity(intent)
        }
        val cardEmail = findViewById<androidx.cardview.widget.CardView>(R.id.cardemail)
        cardEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:bkd@jatengprov.go.id")
            }
            startActivity(emailIntent)
        }
        val cardFesnuk = findViewById<androidx.cardview.widget.CardView>(R.id.cardfesnuk)
        cardFesnuk.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/share/1ELPNMMQvd/"))
            startActivity(intent)
        }
        val cardIg = findViewById<androidx.cardview.widget.CardView>(R.id.cardig)
        cardIg.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/bkdprovjateng/"))
            startActivity(intent)
        }
        val cardX = findViewById<androidx.cardview.widget.CardView>(R.id.cardx)
        cardX.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://x.com/bkdprovjateng"))
            startActivity(intent)
        }
        val cardYt = findViewById<androidx.cardview.widget.CardView>(R.id.cardyt)
        cardYt.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/@bkdprovinsijawatengah3723"))
            startActivity(intent)
        }
        val cardWa = findViewById<androidx.cardview.widget.CardView>(R.id.cardwa)
        cardWa.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/6281127773737"))
            startActivity(intent)
        }
        val cardTele = findViewById<androidx.cardview.widget.CardView>(R.id.cardtele)
        cardTele.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://web.telegram.org/a/#1003828997"))
            startActivity(intent)
        }
        val cardSpotify = findViewById<androidx.cardview.widget.CardView>(R.id.cardspotify)
        cardSpotify.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://open.spotify.com/show/3DXpgj4Gg96ok87vSZSAuF?si=b7074fa2b38f4440"))
            startActivity(intent)
        }

        val tombolleft = findViewById<ImageView>(R.id.tombolleft)
        tombolleft.setOnClickListener {
            val intent = Intent(this, SettingActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }
    }
}