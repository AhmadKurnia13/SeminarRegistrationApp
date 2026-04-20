package com.ahmadkurnia.seminarapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FormPendaftaranActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etEmail: EditText
    private lateinit var etHp: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var spSeminar: Spinner
    private lateinit var cbSetuju: CheckBox
    private lateinit var btnSubmit: Button
    private lateinit var tvErrorEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_pendaftaran)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        setupSpinner()
        setupValidation()

        btnSubmit.setOnClickListener {
            showCustomConfirmationDialog()
        }
    }

    private fun initViews() {
        etNama = findViewById(R.id.etNama)
        etEmail = findViewById(R.id.etEmail)
        etHp = findViewById(R.id.etNomorHp)
        rgGender = findViewById(R.id.rgGender)
        spSeminar = findViewById(R.id.spinnerSeminar)
        cbSetuju = findViewById(R.id.cbPersetujuan)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvErrorEmail = findViewById(R.id.tvEmailError)
        
        btnSubmit.isEnabled = false
        btnSubmit.alpha = 0.5f
    }

    private fun setupSpinner() {
        val seminars = arrayOf(
            "Seminar Nasional Teknologi",
            "Workshop Kotlin Android",
            "Cyber Security Fundamentals",
            "Cloud Computing 101",
            "AI Generative Design"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, seminars)
        spSeminar.adapter = adapter
    }

    private fun setupValidation() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateForm()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        etNama.addTextChangedListener(watcher)
        etEmail.addTextChangedListener(watcher)
        etHp.addTextChangedListener(watcher)
        cbSetuju.setOnCheckedChangeListener { _, _ -> validateForm() }
        rgGender.setOnCheckedChangeListener { _, _ -> validateForm() }
    }

    private fun validateForm() {
        val nama = etNama.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val hp = etHp.text.toString().trim()
        val isGenderSelected = rgGender.checkedRadioButtonId != -1

        val isEmailValid = email.contains("@")
        val isHpValid = hp.startsWith("08") && hp.length >= 10 && hp.length <= 13

        // Feedback Visual untuk Email dan HP
        if (email.isNotEmpty() && !isEmailValid) {
            tvErrorEmail.visibility = android.view.View.VISIBLE
            etEmail.setBackgroundResource(R.drawable.bg_input_error)
        } else {
            tvErrorEmail.visibility = android.view.View.GONE
            etEmail.setBackgroundResource(R.drawable.bg_input_dark)
        }

        if (hp.isNotEmpty() && !isHpValid) {
            etHp.setBackgroundResource(R.drawable.bg_input_error)
        } else {
            etHp.setBackgroundResource(R.drawable.bg_input_dark)
        }

        val isValid = nama.isNotEmpty() && isEmailValid && isHpValid && isGenderSelected && cbSetuju.isChecked

        btnSubmit.isEnabled = isValid
        btnSubmit.alpha = if (isValid) 1.0f else 0.5f
    }

    private fun showCustomConfirmationDialog() {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_konfirmasi, null)
        val builder = AlertDialog.Builder(this)
        builder.setView(view)
        
        val dialog = builder.create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        view.findViewById<Button>(R.id.btnYa).setOnClickListener {
            dialog.dismiss()
            sendData()
        }

        view.findViewById<Button>(R.id.btnTidak).setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun sendData() {
        val selectedGenderId = rgGender.checkedRadioButtonId
        val gender = findViewById<RadioButton>(selectedGenderId).text.toString()

        val intent = Intent(this, HasilActivity::class.java).apply {
            putExtra("EXTRA_NAMA", etNama.text.toString())
            putExtra("EXTRA_EMAIL", etEmail.text.toString())
            putExtra("EXTRA_HP", etHp.text.toString())
            putExtra("EXTRA_GENDER", gender)
            putExtra("EXTRA_SEMINAR", spSeminar.selectedItem.toString())
        }
        startActivity(intent)
    }
}