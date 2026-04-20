package com.ahmadkurnia.seminarapp // Tukar mengikut pakej aplikasi anda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HasilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        // 1. Kenal pasti View
        val tvNama = findViewById<TextView>(R.id.tvHasilNama)
        val tvSeminar = findViewById<TextView>(R.id.tvHasilSeminar)
        val tvEmailHp = findViewById<TextView>(R.id.tvHasilEmailHp)
        val tvGender = findViewById<TextView>(R.id.tvHasilGender)
        val btnReturn = findViewById<Button>(R.id.btnReturnDashboard)

        // 2. Dapatkan data daripada Intent (Halaman Borang)
        val nama = intent.getStringExtra("EXTRA_NAMA") ?: "Nama Tidak Ditemui"
        val email = intent.getStringExtra("EXTRA_EMAIL") ?: "-"
        val noHp = intent.getStringExtra("EXTRA_NOHP") ?: "-"
        val gender = intent.getStringExtra("EXTRA_GENDER") ?: "-"
        val seminar = intent.getStringExtra("EXTRA_SEMINAR") ?: "Belum Dipilih"

        // 3. Paparkan data ke dalam TextView
        tvNama.text = nama
        tvSeminar.text = seminar
        tvEmailHp.text = "$email • $noHp"
        tvGender.text = gender

        // 4. Logik Butang Kembali ke Dashboard
        btnReturn.setOnClickListener {
            // Membuka semula Dashboard dan memadamkan aktiviti sebelumnya daripada tindanan (stack)
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish() // Tutup halaman hasil ini
        }
    }
}