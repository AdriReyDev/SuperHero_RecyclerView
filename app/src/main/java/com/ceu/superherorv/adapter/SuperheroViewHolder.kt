package com.ceu.superherorv.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ceu.superherorv.SuperHero
import com.ceu.superherorv.databinding.ItemSuperheroBinding

class SuperheroViewHolder (view: View): RecyclerView.ViewHolder(view) {
    val binding = ItemSuperheroBinding.bind(view) // Hace eñ trabajo del resto de variables que teniamos
//    val superHero = view.findViewById<TextView>(R.id.tvSuperHeroName)
//    val realName = view.findViewById<TextView>(R.id.tvRealName)
//    val publisher = view.findViewById<TextView>(R.id.tvPublisher)
//    val photo = view.findViewById<ImageView>(R.id.ivSuperHero)

    fun render(superHeroModel: SuperHero){
        binding.tvSuperHeroName.text = superHeroModel.superhero
        binding.tvRealName.text = superHeroModel.realName
        binding.tvPublisher.text = superHeroModel.publisher
//        centerCrop() = rellena todo el cuadrado y recorta lo que sobre por los lados
        Glide.with(binding.ivSuperHero.context).load(superHeroModel.photo).centerCrop().into(binding.ivSuperHero) // Descarga y pinta la foto
    }
}