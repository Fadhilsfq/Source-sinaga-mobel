package com.example.bismillahprojekbkd

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.Toast

class CutiOnlineActivity : AppCompatActivity() {
    private lateinit var otpFields: List<EditText>
    private lateinit var btnVerifikasiCuti: Button

    private fun setupOtpInputs() {
        val otp1 = findViewById<EditText>(R.id.otp1)
        val otp2 = findViewById<EditText>(R.id.otp2)
        val otp3 = findViewById<EditText>(R.id.otp3)
        val otp4 = findViewById<EditText>(R.id.otp4)
        val otp5 = findViewById<EditText>(R.id.otp5)
        val otp6 = findViewById<EditText>(R.id.otp6)
        otpFields = listOf(otp1, otp2, otp3, otp4, otp5, otp6)

        for (i in otpFields.indices) {
            otpFields[i].addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && i < otpFields.size - 1) {
                        otpFields[i + 1].requestFocus()
                    } else if (s?.isEmpty() == true && i > 0) {
                        otpFields[i - 1].requestFocus()
                    }
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })
        }
    }
    private fun setupVerifikasiLogic(){
        btnVerifikasiCuti = findViewById(R.id.btn_verifikasi_cuti)
        btnVerifikasiCuti.setOnClickListener {
            var isValid = true
            //reset error dahulu
            otpFields.forEach { it.error = null }
            for (field in otpFields) {
                if (field.text.toString().trim().isEmpty()) {
                    field.error = "Kode OTP harus diisi"
                    isValid = false
                }
            }

            if (isValid) {
                //kode otp valid dan lengap -> lanjut ke halaman selanjutnya
                val otpCode = otpFields.joinToString("") { it.text.toString().trim() }
                val intent = Intent(this, CutiOnlineKosonganActivity::class.java)
                intent.putExtra("otp_code", otpCode)
                startActivity(intent)
                finish()
            } else {
                //ada field yang kosong, tampilkan pesan error
                Toast.makeText(this, "Mohon lengkapi semua Kode OTP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cuti_online)

        setupOtpInputs()
        setupVerifikasiLogic()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tombolleft = findViewById<ImageView>(R.id.tombolleft)
        tombolleft.setOnClickListener {
            val intent = Intent(this, HomePageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }
    }
}