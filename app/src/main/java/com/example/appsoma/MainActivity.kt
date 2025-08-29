package com.example.appsoma

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSomar = findViewById<Button>(R.id.btn_somar)
        val btnSub = findViewById<Button>(R.id.btn_sub)
        val btnDiv = findViewById<Button>(R.id.btn_div)
        val btnMult = findViewById<Button>(R.id.btn_mult)

        btnSomar.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1+num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A soma é: $soma")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnSub.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val sub = num1 - num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A subtração é: $sub")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnDiv.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            if (num2 != 0) {
                val div = num1 / num2
                builder.setMessage("A divisão é: $div")
            } else {
                builder.setMessage("Não é possível dividir por zero nesse aplicativo.")
            }
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        btnMult.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val mult = num1 * num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A multiplicação é: $mult")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
    }
}