package com.ahmadkurnia.seminarapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // Handling Window Insets untuk UI Futuristic (Edge-to-Edge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi View
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Logika Login
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Data Hardcode untuk Simulasi
            val validUsername = "ahmad"
            val validPassword = "123"
            val namaPengguna = "Ahmad Kurnia"

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
            } else if (username == validUsername && password == validPassword) {
                // Login Berhasil
                Toast.makeText(this, "Selamat Datang, $namaPengguna!", Toast.LENGTH_SHORT).show()

                // Berpindah ke DashboardActivity dengan membawa Nama Pengguna
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("EXTRA_NAMA", namaPengguna)
                startActivity(intent)
                finish() // Menutup LoginActivity agar tidak bisa kembali dengan tombol back
            } else {
                // Login Gagal
                Toast.makeText(this, "Username atau Password Salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}