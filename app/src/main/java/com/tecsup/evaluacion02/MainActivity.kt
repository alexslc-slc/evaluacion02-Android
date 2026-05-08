package com.tecsup.evaluacion02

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
        // habilitamos el diseño de pantalla completa
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Arreglamos el padding para que NO se vea expandido a los bordes
        // Sumamos el padding de 32dp a los insets del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.contenedor_principal)) { v, insets ->
            val barrasSistema = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            
            val densidad = resources.displayMetrics.density
            val paddingBase = (32 * densidad).toInt()
            
            v.setPadding(
                barrasSistema.left + paddingBase,
                barrasSistema.top + paddingBase,
                barrasSistema.right + paddingBase,
                barrasSistema.bottom + paddingBase
            )
            insets
        }

        val campoCorreo = findViewById<EditText>(R.id.et_correo_input)
        val botonIngresar = findViewById<Button>(R.id.btn_ingresar_login)
        val botonRegistrar = findViewById<Button>(R.id.btn_registrar_login)

        // Acción de Ingresar: Sin restricciones, pasamos de frente a la lista
        botonIngresar.setOnClickListener {
            val correo = campoCorreo.text.toString()
            
            Toast.makeText(this, "Entrando...", Toast.LENGTH_SHORT).show()
            val intento = Intent(this, ListaActivity::class.java)
            startActivity(intento)
        }

        // Acción del botón Registrar
        botonRegistrar.setOnClickListener {
            Toast.makeText(this, "no estaba programado xd", Toast.LENGTH_SHORT).show()
        }
    }
}
