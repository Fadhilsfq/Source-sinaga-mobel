package com.example.bismillahprojekbkd

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.util.Patterns
import android.view.animation.AnimationUtils
import android.widget.ImageView
import com.google.android.material.textfield.TextInputLayout
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod

class LoginActivity : AppCompatActivity() {
    private lateinit var passwordEditText: EditText
    private lateinit var passwordToggleIcon: ImageView
    private lateinit var passwordLayout: TextInputLayout
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Efek blur ---
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val blurRadius = 40f
            val blurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, Shader.TileMode.CLAMP)

            findViewById<View>(R.id.circle_biruatas).setRenderEffect(blurEffect)
            findViewById<View>(R.id.circle_birutengah).setRenderEffect(blurEffect)
            findViewById<View>(R.id.circle_birubawah).setRenderEffect(blurEffect)
        }
        // initialize views
        val emailEditText = findViewById<EditText>(R.id.input_email_loginpage)
        passwordEditText = findViewById<EditText>(R.id.input_password_loginpage)
        passwordToggleIcon = findViewById<ImageView>(R.id.password_toggle_icon)
        passwordLayout = findViewById<TextInputLayout>(R.id.kolompaswd)
        val btnMasuk = findViewById<TextView>(R.id.btn_login)
        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val layoutinputemail = findViewById<TextInputLayout>(R.id.layout_emailhomepage)

        // setup password toggle icon
        setupPasswordToggle()

        btnMasuk.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString()

            if (!isValidEmail(email)) {
                emailEditText.error = "Format Email tidak valid!"
                emailEditText.requestFocus()
                layoutinputemail.startAnimation(anim)
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                passwordEditText.error = "Password tidak boleh kosong!"
                passwordEditText.requestFocus()
                passwordLayout.startAnimation(anim)
                return@setOnClickListener
            }

            val intent = Intent(this, HomePageActivity::class.java)
            startActivity(intent)
        }

        val lupaPassword = findViewById<TextView>(R.id.btnLupaPassword)
        lupaPassword.setOnClickListener {
            val intent = Intent(this, LupaPasswordActivity::class.java)
            startActivity(intent)
        }
    }
    private fun setupPasswordToggle() {
        passwordToggleIcon.setOnClickListener {
            togglePasswordVisibility()
        }
    }

    private fun togglePasswordVisibility() {
        val cursorPosition = passwordEditText.selectionStart

        if (isPasswordVisible) {
            // Hide password
            passwordEditText.transformationMethod = PasswordTransformationMethod.getInstance()
            passwordToggleIcon.setImageResource(R.drawable.ic_eye_visible)
            isPasswordVisible = false
        } else {
            // Show password
            passwordEditText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            passwordToggleIcon.setImageResource(R.drawable.ic_eye_invisible)
            isPasswordVisible = true
        }

        // Restore cursor position
        passwordEditText.setSelection(cursorPosition)

        // Add subtle animation
        val fadeAnimation = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        passwordToggleIcon.startAnimation(fadeAnimation)
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    @Suppress("MissingSuperCall")
    override fun onBackPressed() {
        // Tombol back dinonaktifkan agar tidak kembali ke halaman sebelumnya
        // Bisa juga ditambahkan Toast jika ingin beri feedback
        // Toast.makeText(this, "Tidak bisa kembali", Toast.LENGTH_SHORT).show()
    }
}
