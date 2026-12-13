package com.ceu.superherorv.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ceu.superherorv.R
import com.ceu.superherorv.SuperHero

//Adapter: recibe la lista y crea/rellenafilas
class SuperheroAdapter(private val superheroList: List<SuperHero>) :
    RecyclerView.Adapter<SuperheroViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuperheroViewHolder {
//        Coge el inflador
        val layoutInflater = LayoutInflater.from(parent.context)
//        Usamos el inflador en nuestro XML
       return SuperheroViewHolder (layoutInflater.inflate(R.layout.item_superhero, parent,false))

    }

    //Rellena la fila de una posición
    override fun onBindViewHolder(
        holder: SuperheroViewHolder,
        position: Int
    ) {
        val item = superheroList[position] // Heroe de esa posición
        holder.render(item) // Lo pinta en la fila
    }

    //Cuantas filas hay
    override fun getItemCount(): Int = superheroList.size //Tamaño de la lista


}