package com.paduka.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUser = findViewById<EditText>(R.id.etRegUsername)
        val etEmail = findViewById<EditText>(R.id.etRegEmail)
        val etPhone = findViewById<EditText>(R.id.etRegPhone)
        val etPass = findViewById<EditText>(R.id.etRegPassword)
        val cbTerms = findViewById<CheckBox>(R.id.cbTerms)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvToLogin = findViewById<TextView>(R.id.tvToLogin)

        tvToLogin.setOnClickListener {
            finish()
        }

        btnRegister.setOnClickListener {
            val u = etUser.text.toString().trim()
            val e = etEmail.text.toString().trim()
            val p = etPhone.text.toString().trim()
            val pw = etPass.text.toString().trim()

            if (u.isEmpty() || e.isEmpty() || p.isEmpty() || pw.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!cbTerms.isChecked) {
                Toast.makeText(this, "Anda harus menyetujui Terms & Conditions", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            getSharedPreferences("auth_prefs", MODE_PRIVATE).edit()
                .putString("username", u)
                .putString("email", e)
                .putString("phone", p)
                .putString("password", pw)
                .apply()

            Toast.makeText(this, "Registrasi berhasil. Silakan login.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}