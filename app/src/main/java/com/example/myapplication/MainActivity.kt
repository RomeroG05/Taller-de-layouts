package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        IrVentanaHome()
        IrEjercicio1()
        IrEjercicio2()
        IrEjercicio3()
        IrEjercicio4()
        IrEjercicio5()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun IrVentanaHome() {
        val btnHome2 = findViewById<Button>(R.id.btn_home2)
        btnHome2.setOnClickListener {
            val irHome = Intent(this, HOME2::class.java)
            startActivity(irHome)
        }
    }

    fun IrEjercicio1() {
        val btnEjercicio1 = findViewById<Button>(R.id.btn_ejercicio1)
        btnEjercicio1.setOnClickListener {
            val irEjercicio1 = Intent(this, Ejercicio1::class.java)
            startActivity(irEjercicio1)
        }
    }

    fun IrEjercicio2() {
        val btnEjercicio2 = findViewById<Button>(R.id.btn_ejercicio2)
        btnEjercicio2.setOnClickListener {
            val irEjercicio2 = Intent(this, Ejercicio2::class.java)
            startActivity(irEjercicio2)
        }
    }

    fun IrEjercicio3() {
        val btnEjercicio3 = findViewById<Button>(R.id.btn_ejercicio3)
        btnEjercicio3.setOnClickListener {
            val irEjercicio3 = Intent(this, Ejercicio3::class.java)
            startActivity(irEjercicio3)
        }
    }

    fun IrEjercicio4() {
        val btnEjercicio4 = findViewById<Button>(R.id.btn_ejercicio4)
        btnEjercicio4.setOnClickListener {
            val irEjercicio4 = Intent(this, Ejercicio4::class.java)
            startActivity(irEjercicio4)
        }
    }

    fun IrEjercicio5() {
        val btnEjercicio5 = findViewById<Button>(R.id.btn_ejercicio5)
        btnEjercicio5.setOnClickListener {
            val irEjercicio5 = Intent(this, Ejercicio5::class.java)
            startActivity(irEjercicio5)
        }
    }
}
