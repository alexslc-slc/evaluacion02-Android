package com.tecsup.evaluacion02

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        // Ajuste de paddings para que TODO el contenedor respete la status bar
        val contenedorPrincipal = findViewById<LinearLayout>(R.id.contenedor_lista)
        ViewCompat.setOnApplyWindowInsetsListener(contenedorPrincipal) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvLugares = findViewById<RecyclerView>(R.id.rv_lista_lugares)
        val iconoUsuario = findViewById<ImageView>(R.id.iv_icono_usuario)
        val fabCompartir = findViewById<FloatingActionButton>(R.id.fab_compartir)

        // Cargamos los datos, ahora incluyendo el ID del recurso del mapa
        val listaDatos = listOf(
            Lugar(
                getString(R.string.lugar_mcway_titulo),
                R.drawable.lugar_01,
                getString(R.string.lugar_mcway_desc_corta),
                getString(R.string.lugar_mcway_desc_larga),
                getString(R.string.lugar_mcway_desc_extra),
                R.drawable.mapa_mcway_falls
            ),
            Lugar(
                getString(R.string.lugar_pfeiffer_titulo),
                R.drawable.lugar_02,
                getString(R.string.lugar_pfeiffer_desc_corta),
                getString(R.string.lugar_mcway_desc_larga),
                getString(R.string.lugar_mcway_desc_extra),
                R.drawable.mapa_pfeiffer_beach
            ),
            Lugar(
                getString(R.string.lugar_mcway_titulo),
                R.drawable.lugar_01,
                getString(R.string.lugar_mcway_desc_corta),
                getString(R.string.lugar_mcway_desc_larga),
                getString(R.string.lugar_mcway_desc_extra),
                R.drawable.mapa_mcway_falls
            )
        )

        rvLugares.layoutManager = LinearLayoutManager(this)
        rvLugares.adapter = LugarAdapter(listaDatos) { lugarSeleccionado ->
            val intent = Intent(this, DetalleLugarActivity::class.java)
            intent.putExtra("OBJETO_LUGAR", lugarSeleccionado)
            startActivity(intent)
        }

        iconoUsuario.setOnClickListener {
            val intent = Intent(this, PerfilActivity::class.java)
            startActivity(intent)
        }
        fabCompartir.setOnClickListener {
            val intentCompartir = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, getString(R.string.msg_compartir))
                type = "text/plain"
            }
            startActivity(Intent.createChooser(intentCompartir, null))
        }
    }
}