package com.nammakathey.app

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nammakathey.app.adapters.HeroAdapter
import com.nammakathey.app.model.Hero

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerView)

        val searchBox =
            findViewById<EditText>(R.id.searchBox)

        val languageButton =
            findViewById<Button>(
                R.id.languageButton
            )

        val titleText =
            findViewById<TextView>(
                R.id.titleText
            )

        val bottomNavigation =
            findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        val heroList = listOf(

            Hero("Akka Mahadevi",
                R.drawable.akka_mahadevi,
                "Kannada saint poetess"),

            Hero("Allama Prabhu",
                R.drawable.allama_prabhu,
                "Great Vachana writer"),

            Hero("Amoghavarsha",
                R.drawable.amoghavarsha,
                "Famous Rashtrakuta king"),

            Hero("Basavanna",
                R.drawable.basavanna,
                "Social reformer"),

            Hero("Bendre",
                R.drawable.bendre,
                "Kannada poet"),

            Hero("Bhagat Singh",
                R.drawable.bhagat_singh,
                "Freedom fighter"),

            Hero("Bose",
                R.drawable.bose,
                "Indian leader"),

            Hero("Gandhi",
                R.drawable.gandhi,
                "Father of Nation"),

            Hero("Kanakadasa",
                R.drawable.kanakadasa,
                "Saint and poet"),

            Hero("Kempegowda",
                R.drawable.kempegowda,
                "Founder of Bengaluru"),

            Hero("Kittur Chennamma",
                R.drawable.kittur_chennamma,
                "Queen of Kittur"),

            Hero("Krishnadevaraya",
                R.drawable.krishnadevaraya,
                "Vijayanagara emperor"),

            Hero("Kuvempu",
                R.drawable.kuvempu,
                "National poet"),

            Hero("Masti",
                R.drawable.masti,
                "Jnanpith winner"),

            Hero("Onake Obavva",
                R.drawable.onake_obavva,
                "Brave warrior"),

            Hero("Pampa",
                R.drawable.pampa,
                "Ancient poet"),

            Hero("Purandara Dasa",
                R.drawable.purandara_dasa,
                "Father of Carnatic music"),

            Hero("Rajkumar",
                R.drawable.rajkumar,
                "Legendary actor"),

            Hero("Rani Abbakka",
                R.drawable.rani_abbakka,
                "Queen warrior"),

            Hero("Ranna",
                R.drawable.ranna,
                "Kannada poet"),

            Hero("Sangolli Rayanna",
                R.drawable.sangolli_rayanna,
                "Freedom fighter"),

            Hero("Sarvajna",
                R.drawable.sarvajna,
                "Philosopher poet"),

            Hero("Savarkar",
                R.drawable.savarkar,
                "Freedom activist"),

            Hero("Shivaram Karanth",
                R.drawable.shivaram_karanth,
                "Writer"),

            Hero("Tipu Sultan",
                R.drawable.tipu_sultan,
                "Tiger of Mysore"),

            Hero("Visvesvaraya",
                R.drawable.visvesvaraya,
                "Great engineer")
        )

        var isKannada = false

        recyclerView.layoutManager =
            GridLayoutManager(this, 2)

        recyclerView.adapter =
            HeroAdapter(heroList)

        searchBox.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                val filteredList =
                    heroList.filter {

                        it.name.contains(
                            s.toString(),
                            ignoreCase = true
                        )
                    }

                recyclerView.adapter =
                    HeroAdapter(filteredList)
            }

            override fun afterTextChanged(
                s: Editable?
            ) {
            }
        })

        bottomNavigation.selectedItemId =
            R.id.nav_home

        bottomNavigation.menu.findItem(
            R.id.nav_home
        ).title = "Home"

        bottomNavigation.menu.findItem(
            R.id.nav_quiz
        ).title = "Quiz"

        bottomNavigation.menu.findItem(
            R.id.nav_favorite
        ).title = "Favorite"

        languageButton.setOnClickListener {

            if (!isKannada) {

                languageButton.text = "English"

                searchBox.hint =
                    "ವೀರರನ್ನು ಹುಡುಕಿ..."

                titleText.text =
                    "ನಮ್ಮ ಕಥೆ"

                bottomNavigation.menu.findItem(
                    R.id.nav_home
                ).title = "ಮುಖಪುಟ"

                bottomNavigation.menu.findItem(
                    R.id.nav_quiz
                ).title = "ಪ್ರಶ್ನೋತ್ತರ"

                bottomNavigation.menu.findItem(
                    R.id.nav_favorite
                ).title = "ಮೆಚ್ಚಿನವು"

                val kannadaHeroList = listOf(

                    Hero("ಅಕ್ಕ ಮಹಾದೇವಿ",
                        R.drawable.akka_mahadevi,
                        "ಕನ್ನಡದ ಸಂತ ಕವಯತ್ರಿ"),

                    Hero("ಅಲ್ಲಮ ಪ್ರಭು",
                        R.drawable.allama_prabhu,
                        "ವಚನಕಾರ"),

                    Hero("ಅಮೋಘವರ್ಷ",
                        R.drawable.amoghavarsha,
                        "ರಾಷ್ಟ್ರಕೂಟ ರಾಜ"),

                    Hero("ಬಸವಣ್ಣ",
                        R.drawable.basavanna,
                        "ಸಾಮಾಜಿಕ ಸುಧಾರಕ"),

                    Hero("ಬೇಂದ್ರೆ",
                        R.drawable.bendre,
                        "ಕನ್ನಡ ಕವಿ"),

                    Hero("ಭಗತ್ ಸಿಂಗ್",
                        R.drawable.bhagat_singh,
                        "ಸ್ವಾತಂತ್ರ್ಯ ಹೋರಾಟಗಾರ"),

                    Hero("ಬೋಸ್",
                        R.drawable.bose,
                        "ಭಾರತೀಯ ನಾಯಕ"),

                    Hero("ಗಾಂಧೀಜಿ",
                        R.drawable.gandhi,
                        "ರಾಷ್ಟ್ರಪಿತ"),

                    Hero("ಕನಕದಾಸ",
                        R.drawable.kanakadasa,
                        "ಸಂತ ಮತ್ತು ಕವಿ"),

                    Hero("ಕೆಂಪೇಗೌಡ",
                        R.drawable.kempegowda,
                        "ಬೆಂಗಳೂರು ಸ್ಥಾಪಕ"),

                    Hero("ಕಿತ್ತೂರು ಚೆನ್ನಮ್ಮ",
                        R.drawable.kittur_chennamma,
                        "ಕಿತ್ತೂರಿನ ರಾಣಿ"),

                    Hero("ಕೃಷ್ಣದೇವರಾಯ",
                        R.drawable.krishnadevaraya,
                        "ವಿಜಯನಗರ ಸಾಮ್ರಾಟ್"),

                    Hero("ಕುವೆಂಪು",
                        R.drawable.kuvempu,
                        "ರಾಷ್ಟ್ರಕವಿ"),

                    Hero("ಮಾಸ್ತಿ",
                        R.drawable.masti,
                        "ಜ್ಞಾನಪೀಠ ಪ್ರಶಸ್ತಿ ಪುರಸ್ಕೃತ"),

                    Hero("ಒನಕೆ ಓಬವ್ವ",
                        R.drawable.onake_obavva,
                        "ಧೈರ್ಯಶಾಲಿ ಯೋಧೆ"),

                    Hero("ಪಂಪ",
                        R.drawable.pampa,
                        "ಪ್ರಾಚೀನ ಕವಿ"),

                    Hero("ಪುರಂದರ ದಾಸ",
                        R.drawable.purandara_dasa,
                        "ಕರ್ಣಾಟಕ ಸಂಗೀತ ಪಿತಾಮಹ"),

                    Hero("ರಾಜಕುಮಾರ್",
                        R.drawable.rajkumar,
                        "ಖ್ಯಾತ ನಟ"),

                    Hero("ರಾಣಿ ಅಬ್ಬಕ್ಕ",
                        R.drawable.rani_abbakka,
                        "ಧೈರ್ಯಶಾಲಿ ರಾಣಿ"),

                    Hero("ರನ್ನ",
                        R.drawable.ranna,
                        "ಕನ್ನಡ ಕವಿ"),

                    Hero("ಸಂಗೊಳ್ಳಿ ರಾಯಣ್ಣ",
                        R.drawable.sangolli_rayanna,
                        "ಸ್ವಾತಂತ್ರ್ಯ ಹೋರಾಟಗಾರ"),

                    Hero("ಸರ್ವಜ್ಞ",
                        R.drawable.sarvajna,
                        "ತತ್ವಜ್ಞಾನಿ ಕವಿ"),

                    Hero("ಸಾವರ್ಕರ್",
                        R.drawable.savarkar,
                        "ಸ್ವಾತಂತ್ರ್ಯ ಚಳುವಳಿ ನಾಯಕ"),

                    Hero("ಶಿವರಾಮ ಕಾರಂತ",
                        R.drawable.shivaram_karanth,
                        "ಲೇಖಕ"),

                    Hero("ಟಿಪ್ಪು ಸುಲ್ತಾನ್",
                        R.drawable.tipu_sultan,
                        "ಮೈಸೂರು ಹುಲಿ"),

                    Hero("ವಿಶ್ವೇಶ್ವರಯ್ಯ",
                        R.drawable.visvesvaraya,
                        "ಮಹಾನ್ ಇಂಜಿನಿಯರ್")
                )

                recyclerView.adapter =
                    HeroAdapter(kannadaHeroList)

                isKannada = true

            } else {

                languageButton.text = "ಕನ್ನಡ"

                searchBox.hint =
                    "Search Heroes..."

                titleText.text =
                    "Namma Kathey"

                bottomNavigation.menu.findItem(
                    R.id.nav_home
                ).title = "Home"

                bottomNavigation.menu.findItem(
                    R.id.nav_quiz
                ).title = "Quiz"

                bottomNavigation.menu.findItem(
                    R.id.nav_favorite
                ).title = "Favorite"

                recyclerView.adapter =
                    HeroAdapter(heroList)

                isKannada = false
            }
        }

        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {

                    true
                }

                R.id.nav_quiz -> {

                    startActivity(
                        Intent(
                            this,
                            QuizActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_favorite -> {

                    startActivity(
                        Intent(
                            this,
                            FavoriteActivity::class.java
                        )
                    )

                    true
                }

                else -> false
            }
        }
    }
}