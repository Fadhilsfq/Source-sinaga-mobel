package com.example.bismillahprojekbkd

import android.content.Intent
import android.graphics.RenderEffect
import android.graphics.Shader
import android.graphics.Typeface
import android.text.style.StyleSpan
import android.text.SpannableString
import android.text.Spannable
import android.text.style.ForegroundColorSpan
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.ContextCompat
import android.view.animation.AnimationUtils
import android.widget.EditText
import android.widget.ImageView
import com.google.android.material.textfield.TextInputLayout
import android.text.method.PasswordTransformationMethod
import android.text.method.HideReturnsTransformationMethod


class NewPasswordActivity : AppCompatActivity() {

    private fun isPasswordValid(password: String): Boolean {
        val panjang = password.length >= 8
        val adaKapital = password.any { it.isUpperCase() }
        val adaSimbolAtauAngka = password.any { it.isDigit() || "*!@#\$%^&,".contains(it) }

        return panjang && adaKapital && adaSimbolAtauAngka
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_new_password)

        // Setup untuk insets sistem
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Menerapkan efek blur pada View lingkaran
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val blurRadius = 45f
            val circleBiruAtas = findViewById<View>(R.id.circle_biruatas)
            val circleBiruTengah = findViewById<View>(R.id.circle_birutengah)
            val circleBiruBawah = findViewById<View>(R.id.circle_birubawah)

            val blurEffect = RenderEffect.createBlurEffect(
                blurRadius,
                blurRadius,
                Shader.TileMode.CLAMP
            )

            circleBiruAtas.setRenderEffect(blurEffect)
            circleBiruTengah.setRenderEffect(blurEffect)
            circleBiruBawah.setRenderEffect(blurEffect)
        }

        val edtPasswordBaru = findViewById<EditText>(R.id.input_passwordbaru)
        val layoutPasswordBaru = findViewById<TextInputLayout>(R.id.layout_passwordbaru)
        val edtKonfirmasiPasswordBaru = findViewById<EditText>(R.id.konfir_passwordbaru)
        val layoutKonfirmasiPasswordBaru = findViewById<TextInputLayout>(R.id.layout_konfir_passwordbaru)
        val btnUbahKataSandi = findViewById<Button>(R.id.btn_ubah_katasandi)

        val togglePasswordBaru = findViewById<ImageView>(R.id.password_toggle_reset_icon)
        val toggleKonfirmasiPasswordBaru = findViewById<ImageView>(R.id.password_toggle_reset_icon2)

        var isPasswordVisible = false
        var isKonfirmasiVisible = false
        togglePasswordBaru.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            setTogglePasswordVisibility(edtPasswordBaru, togglePasswordBaru, isPasswordVisible)
        }

        toggleKonfirmasiPasswordBaru.setOnClickListener {
            isKonfirmasiVisible = !isKonfirmasiVisible
            setTogglePasswordVisibility(edtKonfirmasiPasswordBaru, toggleKonfirmasiPasswordBaru, isKonfirmasiVisible)
        }

        // Ketika tombol "Ubah Kata Sandi" ditekan
        btnUbahKataSandi.setOnClickListener {
            val password = edtPasswordBaru.text.toString()
            val konfirmasiPassword = edtKonfirmasiPasswordBaru.text.toString()
            var isValid = true

            // Load animasi fade-in
            val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)

            // Reset error dulu
            layoutPasswordBaru.error = null
            layoutKonfirmasiPasswordBaru.error = null

            // Validasi password baru
            if (password.isEmpty()) {
                layoutPasswordBaru.error = getStyledError(
                    "Password tidak boleh kosong",
                    ErrorStyle.BOLD_RED
                )
                layoutPasswordBaru.startAnimation(anim)
                isValid = false
            } else if (!isPasswordValid(password)) {
                layoutPasswordBaru.error = getStyledError(
                    "Password harus minimal 8 karakter, mengandung huruf kapital dan angka/simbol",
                    ErrorStyle.BOLD_RED
                )
                layoutPasswordBaru.startAnimation(anim)
                isValid = false
            }

            // Validasi konfirmasi password
            if (konfirmasiPassword.isEmpty()) {
                layoutKonfirmasiPasswordBaru.error = getStyledError(
                    "Konfirmasi password tidak boleh kosong",
                    ErrorStyle.BOLD_RED
                )
                layoutKonfirmasiPasswordBaru.startAnimation(anim)
                isValid = false
            } else if (password != konfirmasiPassword) {
                layoutKonfirmasiPasswordBaru.error = getStyledError(
                    "Konfirmasi password tidak cocok",
                    ErrorStyle.BOLD_RED
                )
                layoutKonfirmasiPasswordBaru.startAnimation(anim)
                isValid = false
            }

            // Jika semua validasi lolos, lanjut ke halaman berikutnya
            if (isValid) {
                val intent = Intent(this, PasswordSuccessActivity::class.java)
                startActivity(intent)
            }
            val togglePasswordBaru = findViewById<ImageView>(R.id.password_toggle_reset_icon)
            val toggleKonfirmasiBaru = findViewById<ImageView>(R.id.password_toggle_reset_icon2)

            var isPasswordBaruVisible = false
            var isKonfirmasiVisible = false

            togglePasswordBaru.setOnClickListener {
                isPasswordBaruVisible = !isPasswordBaruVisible
                setTogglePasswordVisibility(
                    edtPasswordBaru,
                    togglePasswordBaru,
                    isPasswordBaruVisible
                )
            }
            toggleKonfirmasiBaru.setOnClickListener {
                isKonfirmasiVisible = !isKonfirmasiVisible
                setTogglePasswordVisibility(
                    edtKonfirmasiPasswordBaru,
                    toggleKonfirmasiBaru,
                    isKonfirmasiVisible
                )
            }
        }
    }

    private fun setTogglePasswordVisibility(
        editText: EditText,
        toggleIcon: ImageView,
        isVisible: Boolean
    ) {
        val selection = editText.selectionStart

        if (isVisible) {
            // Tampilkan password
            editText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            toggleIcon.setImageResource(R.drawable.ic_eye_invisible)
        } else {
            // Sembunyikan password
            editText.transformationMethod = PasswordTransformationMethod.getInstance()
            toggleIcon.setImageResource(R.drawable.ic_eye_visible)
        }

        editText.setSelection(selection)
    }



    // Enum untuk style error yang berbeda
    enum class ErrorStyle {
        NORMAL,
        BOLD,
        ITALIC,
        BOLD_ITALIC,
        BOLD_RED,
        ITALIC_RED,
        BOLD_ITALIC_RED
    }

    // Fungsi untuk membuat styled error message
    private fun getStyledError(message: String, style: ErrorStyle): SpannableString {
        val spannable = SpannableString(message)
        val length = message.length

        when (style) {
            ErrorStyle.NORMAL -> {
                // Tidak ada styling tambahan
            }
            ErrorStyle.BOLD -> {
                spannable.setSpan(StyleSpan(Typeface.BOLD), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
            ErrorStyle.ITALIC -> {
                spannable.setSpan(StyleSpan(Typeface.ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
            ErrorStyle.BOLD_ITALIC -> {
                spannable.setSpan(StyleSpan(Typeface.BOLD_ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
            ErrorStyle.BOLD_RED -> {
                spannable.setSpan(StyleSpan(Typeface.BOLD), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, android.R.color.holo_red_dark)),
                    0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            ErrorStyle.ITALIC_RED -> {
                spannable.setSpan(StyleSpan(Typeface.ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, android.R.color.holo_red_dark)),
                    0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            ErrorStyle.BOLD_ITALIC_RED -> {
                spannable.setSpan(StyleSpan(Typeface.BOLD_ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, android.R.color.holo_red_dark)),
                    0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
        }
        return spannable
    }

    override fun onBackPressed() {
        super.onBackPressed()
        // Tombol back dinonaktifkan agar tidak kembali ke halaman sebelumnya
        // Bisa juga ditambahkan Toast jika ingin beri feedback
        // Toast.makeText(this, "Tidak bisa kembali", Toast.LENGTH_SHORT).show()
    }
}