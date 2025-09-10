package com.paduka.authapp

import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.UnderlineSpan
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE)
        val username = prefs.getString("username", "User")
        val email = prefs.getString("email", "email@example.com")
        val phone = prefs.getString("phone", "08xxxxxxxxxx")

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)

        tvWelcome.text = "Welcome $username"

        val emailLine = "Your email has been activated"
        val s1 = SpannableString(emailLine)
        // underline the word "email"
        val emailIndex = emailLine.indexOf("email")
        if (emailIndex >= 0) {
            s1.setSpan(UnderlineSpan(), emailIndex, emailIndex + "email".length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        tvEmail.text = s1
        tvEmail.movementMethod = LinkMovementMethod.getInstance()

        val phoneLine = "Your phone has been registered"
        val s2 = SpannableString(phoneLine)
        val phoneIndex = phoneLine.indexOf("phone")
        if (phoneIndex >= 0) {
            s2.setSpan(UnderlineSpan(), phoneIndex, phoneIndex + "phone".length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        tvPhone.text = s2
        tvPhone.movementMethod = LinkMovementMethod.getInstance()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add(0, 1, 0, "Logout")
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == 1) {
            // simple logout: clear remember flag and go back to login
            val prefs = getSharedPreferences("auth_prefs", MODE_PRIVATE)
            prefs.edit().putBoolean("remember_me", false).apply()
            val i = Intent(this, LoginActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}