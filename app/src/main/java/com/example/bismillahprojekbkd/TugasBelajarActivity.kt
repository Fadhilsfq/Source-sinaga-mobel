package com.example.bismillahprojekbkd

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.animation.AnimationUtils
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView
import com.google.android.material.textfield.TextInputLayout
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod

class TugasBelajarActivity : AppCompatActivity() {
    private lateinit var passwordEditText: EditText
    private lateinit var passwordToggleIcon: ImageView
    private lateinit var passwordLayout: TextInputLayout
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tugas_belajar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val emailEditText = findViewById<EditText>(R.id.input_email_tugasbelajar)
        passwordEditText = findViewById<EditText>(R.id.input_password_tugasbelajar)
        passwordToggleIcon = findViewById<ImageView>(R.id.password_toggle_icon)
        passwordLayout = findViewById<TextInputLayout>(R.id.kolompaswdtugasbelajar)
        val btnMasuk = findViewById<TextView>(R.id.btn_logintugasbelajar)
        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val layoutinputemail = findViewById<TextInputLayout>(R.id.layout_emailtugasbelajar)

        //setup password toggle icon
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

            val intent = Intent(this, TugasBelajarKeduaActivity::class.java)
            startActivity(intent)
        }
        val tombolleft = findViewById<ImageView>(R.id.tombolleft)
        tombolleft.setOnClickListener {
            val intent = Intent(this, HomePageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
        }
    }

    private fun setupPasswordToggle(){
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
}