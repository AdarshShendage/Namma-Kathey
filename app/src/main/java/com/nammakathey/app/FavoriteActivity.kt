package com.nammakathey.app

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FavoriteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_favorite)

        val listView =
            findViewById<ListView>(
                R.id.favoriteListView
            )

        val adapter =
            object : ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                FavoriteManager.favoriteHeroes
            ) {

                override fun getView(
                    position: Int,
                    convertView: View?,
                    parent: ViewGroup
                ): View {

                    val view = super.getView(
                        position,
                        convertView,
                        parent
                    )

                    val textView =
                        view.findViewById<TextView>(
                            android.R.id.text1
                        )

                    textView.setTextColor(Color.WHITE)
                    textView.textSize = 20f

                    return view
                }
            }

        listView.adapter = adapter
    }
}