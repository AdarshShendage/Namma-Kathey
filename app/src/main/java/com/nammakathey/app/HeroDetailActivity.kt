package com.nammakathey.app

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class HeroDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_hero_detail)

        val heroImage =
            findViewById<ImageView>(
                R.id.detailImage
            )

        val heroName =
            findViewById<TextView>(
                R.id.detailName
            )

        val heroDescription =
            findViewById<TextView>(
                R.id.detailDescription
            )

        val image =
            intent.getIntExtra(
                "image",
                0
            )

        val name =
            intent.getStringExtra(
                "name"
            )

        heroImage.setImageResource(image)

        heroName.text = name

        val bioText =
            loadBiography(name)

        heroDescription.text =
            bioText
    }

    private fun loadBiography(
        heroName: String?
    ): String {

        return try {

            val fileName = when (heroName) {

                "Akka Mahadevi",
                "ಅಕ್ಕ ಮಹಾದೇವಿ" ->
                    R.raw.akka_mahadevi

                "Allama Prabhu",
                "ಅಲ್ಲಮ ಪ್ರಭು" ->
                    R.raw.allama_prabhu

                "Amoghavarsha",
                "ಅಮೋಘವರ್ಷ" ->
                    R.raw.amoghavarsha

                "Basavanna",
                "ಬಸವಣ್ಣ" ->
                    R.raw.basavanna

                "Bendre",
                "ಬೇಂದ್ರೆ" ->
                    R.raw.bendre

                "Bhagat Singh",
                "ಭಗತ್ ಸಿಂಗ್" ->
                    R.raw.bhagat_singh

                "Bose",
                "ಬೋಸ್" ->
                    R.raw.bose

                "Gandhi",
                "ಗಾಂಧೀಜಿ" ->
                    R.raw.gandhi

                "Kanakadasa",
                "ಕನಕದಾಸ" ->
                    R.raw.kanakadasa

                "Kempegowda",
                "ಕೆಂಪೇಗೌಡ" ->
                    R.raw.kempegowda

                "Kittur Chennamma",
                "ಕಿತ್ತೂರು ಚೆನ್ನಮ್ಮ" ->
                    R.raw.kittur_chennamma

                "Krishnadevaraya",
                "ಕೃಷ್ಣದೇವರಾಯ" ->
                    R.raw.krishnadevaraya

                "Kuvempu",
                "ಕುವೆಂಪು" ->
                    R.raw.kuvempu

                "Masti",
                "ಮಾಸ್ತಿ" ->
                    R.raw.masti

                "Onake Obavva",
                "ಒನಕೆ ಓಬವ್ವ" ->
                    R.raw.onake_obavva

                "Pampa",
                "ಪಂಪ" ->
                    R.raw.pampa

                "Purandara Dasa",
                "ಪುರಂದರ ದಾಸ" ->
                    R.raw.purandara_dasa

                "Rajkumar",
                "ರಾಜಕುಮಾರ್" ->
                    R.raw.rajkumar

                "Rani Abbakka",
                "ರಾಣಿ ಅಬ್ಬಕ್ಕ" ->
                    R.raw.rani_abbakka

                "Ranna",
                "ರನ್ನ" ->
                    R.raw.ranna

                "Sangolli Rayanna",
                "ಸಂಗೊಳ್ಳಿ ರಾಯಣ್ಣ" ->
                    R.raw.sangolli_rayanna

                "Sarvajna",
                "ಸರ್ವಜ್ಞ" ->
                    R.raw.sarvajna

                "Savarkar",
                "ಸಾವರ್ಕರ್" ->
                    R.raw.savarkar

                "Shivaram Karanth",
                "ಶಿವರಾಮ ಕಾರಂತ" ->
                    R.raw.shivaram_karanth

                "Tipu Sultan",
                "ಟಿಪ್ಪು ಸುಲ್ತಾನ್" ->
                    R.raw.tipu_sultan

                "Visvesvaraya",
                "ವಿಶ್ವೇಶ್ವರಯ್ಯ" ->
                    R.raw.visvesvaraya

                else -> 0
            }

            if (fileName == 0) {

                "Biography not available."

            } else {

                val inputStream =
                    resources.openRawResource(
                        fileName
                    )

                val reader =
                    BufferedReader(
                        InputStreamReader(
                            inputStream
                        )
                    )

                val text =
                    reader.readText()

                reader.close()

                text
            }

        } catch (e: Exception) {

            "Error loading biography."
        }
    }
}