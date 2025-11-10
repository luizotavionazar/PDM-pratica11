package com.luizotavio.eleventhapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var tabLayout = findViewById<TabLayout>(R.id.layout)
        var paginas = findViewById<ViewPager2>(R.id.paginas)

        val adaptador = VisualizarPagina(this)
        paginas.adapter = adaptador

        TabLayoutMediator(tabLayout, paginas) { tab, posicao ->
            when (posicao) {
                0 -> tab.text = "Cadastrar"
                1 -> tab.text = "Consultar"
            }
        }.attach()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}