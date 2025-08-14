package com.example.bismillahprojekbkd

import android.content.Intent
import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView

class CekEmailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cek_email)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // --- Menerapkan efek blur pada View lingkaran ---
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // Pastikan API Level >= 31 (Android 12)
            val blurRadius = 25f // Sesuaikan nilai radius blur sesuai keinginan Anda

            val circleBiruAtas = findViewById<View>(R.id.circle_biruatas)
            val circleBiruTengah = findViewById<View>(R.id.circle_birutengah)
            val circleBiruBawah = findViewById<View>(R.id.circle_birubawah)

            // Buat efek blur
            val blurEffect = RenderEffect.createBlurEffect(
                blurRadius,
                blurRadius,
                Shader.TileMode.CLAMP // CLAMP mencegah mengulang piksel di tepi
            )

            // Terapkan efek blur ke masing-masing View lingkaran
            circleBiruAtas.setRenderEffect(blurEffect)
            circleBiruTengah.setRenderEffect(blurEffect)
            circleBiruBawah.setRenderEffect(blurEffect)

        } else {
            // Opsional: Handle untuk perangkat Android versi lama
            // Anda bisa menampilkan pesan Toast atau melakukan hal lain jika ingin
            // Toast.makeText(this, "Efek blur tidak didukung di Android versi ini.", Toast.LENGTH_LONG).show()
        }
        val btnhalsel = findViewById<Button>(R.id.btn_nexthal)
        btnhalsel.setOnClickListener {
            val intent = Intent(this, NewPasswordActivity::class.java)
            startActivity(intent)
        }
        val emailUser = intent.getStringExtra("EMAIL_USER")
        val successTextView = findViewById<TextView>(R.id.pesansukses)
        if (!emailUser.isNullOrEmpty()) {
            successTextView.text = "Permintaan Berhasil Dikirim ke $emailUser, Cek Email Kamu Ya!"
        }
    }
    @Suppress("MissingSuperCall")
    override fun onBackPressed() {
        // Tombol back dinonaktifkan agar tidak kembali ke halaman sebelumnya
        // Bisa juga ditambahkan Toast jika ingin beri feedback
        // Toast.makeText(this, "Tidak bisa kembali", Toast.LENGTH_SHORT).show()
    }
}