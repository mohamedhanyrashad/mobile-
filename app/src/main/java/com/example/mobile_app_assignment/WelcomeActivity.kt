package com.example.mobile_app_assignment

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvDetails: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Connect XML views by ID
        tvWelcome = findViewById(R.id.tvWelcome)
        tvDetails = findViewById(R.id.tvDetails)

        // Get data passed from RegisterActivity
        val name = intent.getStringExtra("name") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val password = intent.getStringExtra("password") ?: ""

        // Show the user info
        tvWelcome.text = "Welcome, $name!"
        tvDetails.text = """
            Email: $email
            Phone: $phone
            Password: $password
        """.trimIndent()
    }
}
