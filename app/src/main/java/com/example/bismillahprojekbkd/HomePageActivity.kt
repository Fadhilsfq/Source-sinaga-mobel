package com.example.bismillahprojekbkd

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import android.content.Intent
import android.widget.TextView
import androidx.cardview.widget.CardView
import android.widget.ImageView
import androidx.appcompat.app.AlertDialog
import android.view.ViewGroup

class HomePageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tombolpintu = findViewById<ImageView>(R.id.tombolpintu)
        tombolpintu.setOnClickListener {
            showLogoutDialog()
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
        val guru = findViewById<TextView>(R.id.namaguru)
        guru.setOnClickListener {
            val intent = Intent(this, PersonalActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        }
        val presensi = findViewById<CardView>(R.id.presensicard)
        presensi.setOnClickListener {
            val intent = Intent(this, PresensiActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }

//        menu-menu
        val faq = findViewById<CardView>(R.id.faq)
        faq.setOnClickListener {
            val intent = Intent(this, FaqActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val pksp = findViewById<CardView>(R.id.pksp)
        pksp.setOnClickListener {
            val intent = Intent(this, PkspActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val efile = findViewById<CardView>(R.id.efile)
        efile.setOnClickListener {
            val intent = Intent(this, EfileActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val cuti = findViewById<CardView>(R.id.cutionlen)
        cuti.setOnClickListener {
            val intent = Intent(this, CutiOnlineActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val jadwalcat = findViewById<CardView>(R.id.jadwalcat)
        jadwalcat.setOnClickListener {
            val intent = Intent(this, JadwalCatActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val tugasbelajar = findViewById<CardView>(R.id.tugasbelajar)
        tugasbelajar.setOnClickListener {
            val intent = Intent(this, TugasBelajarActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val sidetik = findViewById<CardView>(R.id.sidetik)
        sidetik.setOnClickListener {
            val intent = Intent(this, SidetikMainActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
        val profilkepeg= findViewById<CardView>(R.id.profilkepegawaian)
        profilkepeg.setOnClickListener {
            val intent = Intent(this, ProfilKepegawaianJatengActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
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