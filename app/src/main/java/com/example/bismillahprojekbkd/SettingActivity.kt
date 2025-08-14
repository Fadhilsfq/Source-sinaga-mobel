package com.example.bismillahprojekbkd

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SettingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_setting)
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
            overridePendingTransition(R.anim.zoom_in, R.anim.fade_in)
        }
        val presensicard = findViewById<CardView>(R.id.presensicard)
        presensicard.setOnClickListener {
            val intent = Intent(this, MenuPresensiWajahActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }

        val bahasaCard = findViewById<CardView>(R.id.bahasacard)
        val panahBahasa = findViewById<ImageView>(R.id.panahbahasa)

        val bahasaClickListener = {
            val intent = Intent(this, BahasaActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        }
        bahasaCard.setOnClickListener { bahasaClickListener() }
        panahBahasa.setOnClickListener { bahasaClickListener() }

        val personalcard = findViewById<CardView>(R.id.personalcard)
        val panahpersonal = findViewById<ImageView>(R.id.panahpersonal)
        val personalClickListener = {
            val intent = Intent(this, PersonalActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        }
        personalcard.setOnClickListener { personalClickListener() }
        panahpersonal.setOnClickListener { personalClickListener() }

        val sosmed = findViewById<CardView>(R.id.sosmedcard)
        sosmed.setOnClickListener {
            val intent = Intent(this, MedsosActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        }
        val logoutcard = findViewById<CardView>(R.id.logoutcard)
        logoutcard.setOnClickListener {
            showLogoutDialog()
        }
    }
    private fun showLogoutDialog(){
        // membuat dialog logout dengan cardview
        val dialogBuilder = AlertDialog.Builder(this, R.style.TransparentDialog)
        val inflater = layoutInflater
        val dialogView = layoutInflater.inflate(R.layout.dialog_logout, null)

        dialogBuilder.setView(dialogView)
        val alertDialog = dialogBuilder.create()

        //mencari tombol di dalam dialog
        val btnYa = dialogView.findViewById<TextView>(R.id.btn_ya)
        val btnTidak = dialogView.findViewById<TextView>(R.id.btn_tidak)

        //set OnClickListener untuk tombol ya
        btnYa.setOnClickListener {
            alertDialog.dismiss()
            logout()
        }
        //set OnClickListener untuk tombol tidak
        btnTidak.setOnClickListener {
            alertDialog.dismiss()
            //halaman tetap sama
        }

        //menampilkan dialog
        alertDialog.show()

        // Optional: Set ukuran dialog
        val window = alertDialog.window
        window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.8).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun logout() {
        //hapus data session/preferences
        clearUserSession()
        // inten ke halaman login
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        finish()
    }

    private fun clearUserSession() {
        //hapus sharedpreferences
        val sharedPreferences = getSharedPreferences("user_session", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()
    }

    @Suppress("MissingSuperCall")
    override fun onBackPressed() {
        // Tombol back dinonaktifkan agar tidak kembali ke halaman sebelumnya
        // Bisa juga ditambahkan Toast jika ingin beri feedback
        // Toast.makeText(this, "Tidak bisa kembali", Toast.LENGTH_SHORT).show()
    }
}