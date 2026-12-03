package com.example.delacruz

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Connect buttons from activity_main.xml
        val btnCreateSpace = findViewById<Button>(R.id.btnCreateSpace)
        val btnLearnMore = findViewById<Button>(R.id.btnLearnMore)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // WORKING BUTTON 3: CREATE SECURE SPACE
        btnCreateSpace.setOnClickListener {
            val userEmail = auth.currentUser?.email ?: "User"
            Toast.makeText(this, "Secure Space active for $userEmail!", Toast.LENGTH_LONG).show()
        }

        // WORKING BUTTON 4: LEARN MORE ABOUT US
        btnLearnMore.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("About HASH")
                .setMessage("HASH protects, organizes, and manages your important information in one secure place.")
                .setPositiveButton("Close", null)
                .show()
        }

        // WORKING BUTTON 5: LOGOUT
        btnLogout.setOnClickListener {
            auth.signOut()
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}