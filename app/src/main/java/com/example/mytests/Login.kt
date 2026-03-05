package com.example.mytests

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    private lateinit var boton: Button
    private lateinit var botonRegistro: Button
    private lateinit var campo_correo: EditText
    private lateinit var campo_contra: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        boton = findViewById<Button>(R.id.btnIngresar)
        botonRegistro = findViewById<Button>(R.id.btnRegistrarse)
        campo_correo = findViewById<EditText>(R.id.editTextTextEmailAddress)
        campo_contra = findViewById<EditText>(R.id.editTextNumberPassword)

        boton.setOnClickListener {
            var correo = campo_correo.text.toString()
            var contra = campo_contra.text.toString()

            if(correo == "admin" && contra == "12345"){
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }else{
                Toast.makeText(this, "Usuario incorrcto", Toast.LENGTH_SHORT).show()
            }



        }

        botonRegistro.setOnClickListener {
            Toast.makeText(this, "REGISTRO - TO-DO", Toast.LENGTH_SHORT).show()
        }
    }


}