package com.santiago.vitatrack

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirm)

        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        val btnExit = findViewById<Button>(R.id.btnExit)

        val name = intent.getStringExtra("name") ?: ""
        val age = intent.getStringExtra("age") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""

        txtInfo.text = "Nombre: $name\nEdad: $age\nGénero: $gender"

        btnExit.setOnClickListener { finishAffinity() }
    }
}
