package com.example.bismillahprojekbkd

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.cardview.widget.CardView

class PresensiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_presensi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val home = findViewById<LinearLayout>(R.id.homepage)
        home.setOnClickListener {
            val intent = Intent(this, HomePageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val gaji = findViewById<LinearLayout>(R.id.gajipage)
        gaji.setOnClickListener {
            val intent = Intent(this, GajiActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val btnRiwayat = findViewById<LinearLayout>(R.id.riwayatpagerealtime)
        btnRiwayat.setOnClickListener {
            val intent = Intent(this, RealTimeActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val setting = findViewById<LinearLayout>(R.id.settingpage)
        setting.setOnClickListener {
            val intent = Intent(this, SettingActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val presensicard = findViewById<CardView>(R.id.presensicard)
        presensicard.setOnClickListener {
            val intent = Intent(this, MenuPresensiWajahActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        }
    }
    @Suppress("MissingSuperCall")
    override fun onBackPressed() {
        // Tombol back dinonaktifkan agar tidak kembali ke halaman sebelumnya
        // Bisa juga ditambahkan Toast jika ingin beri feedback
        // Toast.makeText(this, "Tidak bisa kembali", Toast.LENGTH_SHORT).show()
    }
}