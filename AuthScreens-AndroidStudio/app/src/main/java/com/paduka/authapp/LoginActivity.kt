package com.paduka.authapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE)

        val etUser = findViewById<EditText>(R.id.etUsername)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvToRegister = findViewById<TextView>(R.id.tvToRegister)
        val tvForgot = findViewById<TextView>(R.id.tvForgot)

        tvForgot.movementMethod = LinkMovementMethod.getInstance()
        tvToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        if (prefs.getBoolean("remember_me", false) && prefs.contains("username")) {
            goHome()
        }

        btnLogin.setOnClickListener {
            val inputUser = etUser.text.toString().trim()
            val inputPass = etPass.text.toString().trim()

            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                Toast.makeText(this, "Username dan Password wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val savedUser = prefs.getString("username", null)
            val savedPass = prefs.getString("password", null)

            if (savedUser == null || savedPass == null) {
                Toast.makeText(this, "Belum ada akun. Silakan Register.", Toast.LENGTH_SHORT).show()
            } else if (savedUser == inputUser && savedPass == inputPass) {
                prefs.edit().putBoolean("remember_me", cbRemember.isChecked).apply()
                goHome()
            } else {
                Toast.makeText(this, "Username atau Password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goHome() {
        val i = Intent(this, HomeActivity::class.java)
        i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(i)
    }
}