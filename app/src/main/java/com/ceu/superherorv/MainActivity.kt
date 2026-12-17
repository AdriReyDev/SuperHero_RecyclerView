package com.ceu.superherorv

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.ceu.superherorv.adapter.SuperheroAdapter
import com.ceu.superherorv.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding //lateinit = prometo darle valor pero más tarde (onCreate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        XML -> Con el objeto de todas las vistas
        binding = ActivityMainBinding.inflate(layoutInflater)
//        root = la vista raiz del XML (activity_main.xml)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    initRecyclerAdapter()
    }
    private fun initRecyclerAdapter(){
//        Buscar por id
        val recyclerView = binding.recyclerSuperHero
//        Colocador de filas
        recyclerView.layoutManager = LinearLayoutManager(this)
//        Colocamos nuestro adapter
        recyclerView.adapter = SuperheroAdapter(SuperheroProvider.superheroList)
    }
}