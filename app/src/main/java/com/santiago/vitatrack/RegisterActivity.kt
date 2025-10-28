package com.santiago.vitatrack

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val nameInput = findViewById<EditText>(R.id.editName)
        val ageInput = findViewById<EditText>(R.id.editAge)
        val genderGroup = findViewById<RadioGroup>(R.id.radioGroupGender)
        val checkTerms = findViewById<CheckBox>(R.id.checkTerms)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val age = ageInput.text.toString().trim()
            val selectedId = genderGroup.checkedRadioButtonId
            val gender = if (selectedId != -1)
                findViewById<RadioButton>(selectedId).text.toString()
            else ""

            if (name.isNotEmpty() && age.isNotEmpty() && checkTerms.isChecked) {
                val i = Intent(this, ConfirmActivity::class.java).apply {
                    putExtra("name", name)
                    putExtra("age", age)
                    putExtra("gender", gender)
                }
                startActivity(i)
            } else {
                Toast.makeText(this, "Completa nombre, edad y acepta los términos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
