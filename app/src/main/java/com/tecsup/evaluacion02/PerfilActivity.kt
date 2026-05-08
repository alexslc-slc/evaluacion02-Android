package com.tecsup.evaluacion02

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PerfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Habilitamos el modo pantalla completa
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)

        // Ajuste de paddings para que la Status Bar no tape el encabezado "Perfil"
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.contenedor_perfil)) { vista, insets ->
            val barrasSistema = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barrasSistema.left, barrasSistema.top, barrasSistema.right, barrasSistema.bottom)
            insets
        }

        // Botón de flecha para regresar
        val btnAtras = findViewById<ImageView>(R.id.btn_perfil_atras)
        btnAtras.setOnClickListener {
            finish()
        }
    }
}
