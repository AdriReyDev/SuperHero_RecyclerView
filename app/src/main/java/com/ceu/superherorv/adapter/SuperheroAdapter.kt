package com.ceu.superherorv.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ceu.superherorv.R
import com.ceu.superherorv.SuperHero

class SuperheroAdapter (val superheroList: List<SuperHero>): RecyclerView.Adapter<SuperheroViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuperheroViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return SuperheroViewHolder(layoutInflater.inflate(R.layout.item_superhero, parent,false))
    }

    override fun onBindViewHolder(
        holder: SuperheroViewHolder,
        position: Int
    ) {
        holder.render(superheroList[position])
    }

    override fun getItemCount(): Int {
        return superheroList.size
    }

}