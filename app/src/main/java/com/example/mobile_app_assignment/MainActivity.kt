package com.example.mobile_app_assignment

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Launch the RegisterActivity (XML-based)
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)

        // Close this activity so the user doesn’t come back to it
        finish()
    }
}
