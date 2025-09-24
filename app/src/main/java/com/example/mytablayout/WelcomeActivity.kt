package com.example.mytablayout

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val tvWelcome = findViewById<TextView>(R.id.tv_welcome)
        val ivExit = findViewById<ImageView>(R.id.iv_exit)

        val prefs = getSharedPreferences("my_app_prefs", MODE_PRIVATE)
        val username = prefs.getString("username", "User")
        tvWelcome.text = "Welcome, $username!"

        ivExit.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}

