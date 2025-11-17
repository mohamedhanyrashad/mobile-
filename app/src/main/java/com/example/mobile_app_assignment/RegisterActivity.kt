package com.example.mobile_app_assignment

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var sharedPrefs: SharedPreferences

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var btnRestore: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitiy_register)

        // Initialize views
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)
        btnRegister = findViewById(R.id.btnRegister)
        btnRestore = findViewById(R.id.btnRestore)

        sharedPrefs = getSharedPreferences("UserPrefs", MODE_PRIVATE)

        btnRegister.setOnClickListener { registerUser() }
        btnRestore.setOnClickListener { restoreUserData() }
    }

    private fun registerUser() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (!validateInputs(name, email, phone, password)) return

        saveUserData(name, email, phone, password)

        val intent = Intent(this, WelcomeActivity::class.java)
        intent.putExtra("name", name)
        intent.putExtra("email", email)
        intent.putExtra("phone", phone)
        intent.putExtra("password", password)
        startActivity(intent)
    }

    private fun validateInputs(name: String, email: String, phone: String, password: String): Boolean {
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Invalid email format!", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun saveUserData(name: String, email: String, phone: String, password: String) {
        val editor = sharedPrefs.edit()
        editor.putString("name", name)
        editor.putString("email", email)
        editor.putString("phone", phone)
        editor.putString("password", password)
        editor.apply()
        Toast.makeText(this, "Data saved successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun restoreUserData() {
        etName.setText(sharedPrefs.getString("name", ""))
        etEmail.setText(sharedPrefs.getString("email", ""))
        etPhone.setText(sharedPrefs.getString("phone", ""))
        etPassword.setText(sharedPrefs.getString("password", ""))
        Toast.makeText(this, "Data restored!", Toast.LENGTH_SHORT).show()
    }
}
