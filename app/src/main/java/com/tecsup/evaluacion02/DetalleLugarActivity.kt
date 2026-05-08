package com.tecsup.evaluacion02

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleLugarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_lugar)

        // Que no se pegue arriba
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val barrasSistema = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barrasSistema.left, barrasSistema.top, barrasSistema.right, barrasSistema.bottom)
            insets
        }

        // Recuperamos el objeto Lugar que nos pasaron
        val lugar = intent.getSerializableExtra("OBJETO_LUGAR") as? Lugar

        // Referencias del layout
        val btnAtras = findViewById<ImageView>(R.id.btn_atras)
        val tvTitulo = findViewById<TextView>(R.id.tv_detalle_titulo)
        val ivImagen = findViewById<ImageView>(R.id.iv_detalle_imagen)
        val tvDesc = findViewById<TextView>(R.id.tv_detalle_descripcion)
        val tvExtra = findViewById<TextView>(R.id.tv_detalle_extra)
        val ivMapa = findViewById<ImageView>(R.id.iv_detalle_mapa)

        // Llenamos la info si es que llego bien
        lugar?.let {
            tvTitulo.text = it.nombre
            ivImagen.setImageResource(it.imagenId)
            tvDesc.text = it.descripcionLarga
            tvExtra.text = it.descripcionExtra
            // Esta línea es la clave: si mapaId no es 0, carga la imagen personalizada
            if (it.mapaId != 0) ivMapa.setImageResource(it.mapaId)
        }

        // El botoncito para volver a la lista
        btnAtras.setOnClickListener {
            finish()
        }
    }
}