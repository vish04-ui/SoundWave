package com.example.soundwave

import android.content.Intent
import android.os.Bundle
import android.widget.*
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_register)
        
        val signupButton = findViewById<Button>(R.id.registerButton)
        val loginText = findViewById<TextView>(R.id.loginText)
        val nameField = findViewById<EditText>(R.id.etName)
        val userField = findViewById<EditText>(R.id.etUsername)
        val emailField = findViewById<EditText>(R.id.etEmail)
        val passField = findViewById<EditText>(R.id.etRegisterPassword)
        val confirmField = findViewById<EditText>(R.id.etConfirmPassword)

        fun validate(): Pair<Boolean, String> {
            var ok = true
            val problems = mutableListOf<String>()
            fun EditText.err(msg: String) { error = msg; ok = false; problems += "${hint}: $msg" }
            if (nameField.text.isNullOrBlank()) nameField.err("Required")
            if (userField.text.isNullOrBlank()) userField.err("Required")
            val email = emailField.text.toString()
            if (email.isBlank()) emailField.err("Required") else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) emailField.err("Invalid format")
            val p1 = passField.text.toString()
            if (p1.length < 6) passField.err("Min 6 chars")
            val p2 = confirmField.text.toString()
            if (p2 != p1) confirmField.err("Does not match")
            return ok to problems.joinToString("\n")
        }

        signupButton.setOnClickListener {
            val (passed, details) = validate()
            if (passed) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, details.ifBlank { "Fix errors" }, Toast.LENGTH_LONG).show()
            }
        }

        loginText.setOnClickListener { finish() }
    }
}
