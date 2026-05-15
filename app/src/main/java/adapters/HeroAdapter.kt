package com.nammakathey.app.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nammakathey.app.FavoriteManager
import com.nammakathey.app.HeroDetailActivity
import com.nammakathey.app.R
import com.nammakathey.app.model.Hero

class HeroAdapter(
    private val heroList: List<Hero>
) : RecyclerView.Adapter<HeroAdapter.HeroViewHolder>() {

    private val favoriteList =
        mutableSetOf<String>()

    class HeroViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val heroImage =
            itemView.findViewById<ImageView>(R.id.heroImage)

        val heroName =
            itemView.findViewById<TextView>(R.id.heroName)

        val favoriteIcon =
            itemView.findViewById<ImageView>(R.id.favoriteIcon)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HeroViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hero, parent, false)

        return HeroViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: HeroViewHolder,
        position: Int
    ) {

        val hero = heroList[position]

        holder.heroName.text = hero.name

        holder.heroImage.setImageResource(hero.image)

        // Favorite State

        if (
            FavoriteManager.favoriteHeroes.contains(hero.name)
        ) {

            holder.favoriteIcon.setImageResource(
                android.R.drawable.btn_star_big_on
            )

        } else {

            holder.favoriteIcon.setImageResource(
                android.R.drawable.btn_star_big_off
            )
        }

        // Favorite Click

        holder.favoriteIcon.setOnClickListener {

            if (
                FavoriteManager.favoriteHeroes.contains(hero.name)
            ) {

                FavoriteManager.favoriteHeroes.remove(
                    hero.name
                )

                holder.favoriteIcon.setImageResource(
                    android.R.drawable.btn_star_big_off
                )

            } else {

                FavoriteManager.favoriteHeroes.add(
                    hero.name
                )

                holder.favoriteIcon.setImageResource(
                    android.R.drawable.btn_star_big_on
                )
            }
        }

        // Open Detail Page

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    HeroDetailActivity::class.java
                )

            intent.putExtra(
                "name",
                hero.name
            )

            intent.putExtra(
                "image",
                hero.image
            )

            intent.putExtra(
                "description",
                hero.description
            )

            holder.itemView.context
                .startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return heroList.size
    }
}