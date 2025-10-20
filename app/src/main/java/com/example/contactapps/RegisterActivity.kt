package com.example.contactapps

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.contactapps.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var dbHelper: DatabaseHelper
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)
        prefManager = PrefManager.getInstance(this)

        with(binding) {
            btnRegister.setOnClickListener {
                val username = edtUsername.text.toString().trim()
                val password = edtPassword.text.toString().trim()
                val confirm = edtPasswordConfirm.text.toString().trim()

                when {
                    username.isEmpty() || password.isEmpty() || confirm.isEmpty() -> {
                        showToast("Mohon isi semua data")
                    }
                    password != confirm -> {
                        showToast("Password tidak sama")
                    }
                    dbHelper.checkUsernameExists(username) -> {
                        showToast("Username sudah terdaftar")
                    }
                    else -> {
                        val success = dbHelper.insertUser(username, password)
                        if (success) {
                            prefManager.saveUsername(username)
                            prefManager.setLoggedIn(true)
                            showToast("Registrasi berhasil")
                            startActivity(Intent(this@RegisterActivity, MainActivity::class.java))
                            finish()
                        } else {
                            showToast("Registrasi gagal")
                        }
                    }
                }
            }

            txtLogin.setOnClickListener {
                startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
            }
        }
    }

    private fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
