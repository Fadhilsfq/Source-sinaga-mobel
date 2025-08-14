package com.example.bismillahprojekbkd

import android.content.Intent
import android.graphics.RenderEffect
import android.graphics.Shader
import android.graphics.Typeface
import android.text.style.StyleSpan
import android.text.SpannableString
import android.text.Spannable
import android.text.style.ForegroundColorSpan
import android.util.Patterns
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
import com.google.android.material.textfield.TextInputLayout

class LupaPasswordActivity : AppCompatActivity() {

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

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun hasCommonTypo(email: String): Boolean {
        val commonTypos = listOf(
            "gmoil.com", "gmal.com", "gmai.com",
            "yaho.com", "yahho.com", "yaoo.com",
            ".c", ".x", ".j", ".idn", ".cnm"
        )
        val domainPart = email.substringAfter("@").lowercase()
        return commonTypos.any { typo ->
            // Cocokkan langsung dengan domain (bukan hanya contains)
            domainPart == typo || domainPart.endsWith(typo)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lupa_password)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Setup blur effects
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val blurRadius = 60f
            val blurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, Shader.TileMode.CLAMP)
            findViewById<View>(R.id.circle_biruatas).setRenderEffect(blurEffect)
            findViewById<View>(R.id.circle_birutengah).setRenderEffect(blurEffect)
            findViewById<View>(R.id.circle_birubawah).setRenderEffect(blurEffect)
        }

        val btnKirimSekarang = findViewById<Button>(R.id.btn_KirimSekarang)
        val inputEmail = findViewById<EditText>(R.id.input_email_reset)
        val layoutInputEmailReset = findViewById<TextInputLayout>(R.id.layout_inputemailreset)
        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        btnKirimSekarang.setOnClickListener {
            val email = inputEmail.text.toString().trim()
            layoutInputEmailReset.error = null // Reset error

            when {
                email.isEmpty() -> {
                    layoutInputEmailReset.error = getStyledError(
                        "Email tidak boleh kosong!",
                        ErrorStyle.BOLD_RED
                    )
                    layoutInputEmailReset.startAnimation(anim)
                }
                !isValidEmail(email) -> {
                    layoutInputEmailReset.error = getStyledError(
                        "Format email tidak valid!",
                        ErrorStyle.BOLD_RED
                    )
                    layoutInputEmailReset.startAnimation(anim)
                }
                hasCommonTypo(email) -> {
                    layoutInputEmailReset.error = getStyledError(
                        "⚠Periksa kembali domain email, kemungkinan ada typo!",
                        ErrorStyle.BOLD_ITALIC_RED
                    )
                    layoutInputEmailReset.startAnimation(anim)
                }
                else -> {
                    val intent = Intent(this, CekEmailActivity::class.java)
                    intent.putExtra("EMAIL_USER", email)
                    startActivity(intent)
                }
            }
        }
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

    // Fungsi alternatif dengan parameter terpisah untuk lebih fleksibel
    private fun createStyledError(
        message: String,
        isBold: Boolean = false,
        isItalic: Boolean = false,
        textColor: Int? = null
    ): SpannableString {
        val spannable = SpannableString(message)
        val length = message.length

        // Apply bold styling
        if (isBold && isItalic) {
            spannable.setSpan(StyleSpan(Typeface.BOLD_ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        } else if (isBold) {
            spannable.setSpan(StyleSpan(Typeface.BOLD), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        } else if (isItalic) {
            spannable.setSpan(StyleSpan(Typeface.ITALIC), 0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }

        // Apply color if specified
        textColor?.let { color ->
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, color)),
                0, length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        return spannable
    }
}