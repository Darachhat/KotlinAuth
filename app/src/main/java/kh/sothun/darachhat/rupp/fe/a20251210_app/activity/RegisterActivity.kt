package kh.sothun.darachhat.rupp.fe.a20251210_app.activity


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kh.sothun.darachhat.rupp.fe.a20251210_app.R

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val edtFirst = findViewById<EditText>(R.id.edtFirstName)
        val edtLast = findViewById<EditText>(R.id.edtLastName)
        val edtEmail = findViewById<EditText>(R.id.edtRegisterEmail)
        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtBirthday = findViewById<EditText>(R.id.edtBirthday)
        val edtPassword = findViewById<EditText>(R.id.edtRegisterPassword)
        val cbAgree = findViewById<CheckBox>(R.id.cbAgree)
        val btnCreate = findViewById<Button>(R.id.btnCreateAccount)
        val btnBack = findViewById<Button>(R.id.btnBackToLogin)

        btnCreate.setOnClickListener {
            val first = edtFirst.text.toString().trim()
            val last = edtLast.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val username = edtUsername.text.toString().trim()
            val birthday = edtBirthday.text.toString().trim()
            val password = edtPassword.text.toString()

            // Basic validation
            if (first.isEmpty() || last.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Invalid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!cbAgree.isChecked) {
                Toast.makeText(this, "You must agree to the terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check duplicate email
            if (UserRepository.findByEmail(email) != null) {
                Toast.makeText(this, "Email already registered", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(first, last, email, username, birthday, password)
            UserRepository.addUser(user)

            Toast.makeText(this, "Registered successfully", Toast.LENGTH_SHORT).show()

            // After register, navigate back to login
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnBack.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
