package com.nammakathey.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.nammakathey.app.model.QuizQuestion

class QuizActivity : AppCompatActivity() {

    private lateinit var questionText: TextView

    private lateinit var radioGroup: RadioGroup

    private lateinit var submitButton: Button

    private lateinit var scoreText: TextView

    private var currentQuestion = 0

    private var score = 0

    private val questionList = listOf(

        QuizQuestion(
            "Who founded Bengaluru?",
            listOf(
                "Kempegowda",
                "Basavanna",
                "Tipu Sultan",
                "Rajkumar"
            ),
            "Kempegowda"
        ),

        QuizQuestion(
            "Who is called Tiger of Mysore?",
            listOf(
                "Tipu Sultan",
                "Kuvempu",
                "Bose",
                "Ranna"
            ),
            "Tipu Sultan"
        ),

        QuizQuestion(
            "Who is the father of Carnatic music?",
            listOf(
                "Purandara Dasa",
                "Kanakadasa",
                "Pampa",
                "Sarvajna"
            ),
            "Purandara Dasa"
        ),

        QuizQuestion(
            "Who wrote Ramayana in Kannada?",
            listOf(
                "Pampa",
                "Ranna",
                "Kuvempu",
                "Bendre"
            ),
            "Pampa"
        ),

        QuizQuestion(
            "Who is known as National Poet of Karnataka?",
            listOf(
                "Kuvempu",
                "Basavanna",
                "Rajkumar",
                "Masti"
            ),
            "Kuvempu"
        ),

        QuizQuestion(
            "Who fought against the Portuguese?",
            listOf(
                "Rani Abbakka",
                "Akka Mahadevi",
                "Onake Obavva",
                "Sarvajna"
            ),
            "Rani Abbakka"
        ),

        QuizQuestion(
            "Who was a famous social reformer?",
            listOf(
                "Basavanna",
                "Tipu Sultan",
                "Bendre",
                "Ranna"
            ),
            "Basavanna"
        ),

        QuizQuestion(
            "Who is a legendary Kannada actor?",
            listOf(
                "Rajkumar",
                "Bose",
                "Savarkar",
                "Masti"
            ),
            "Rajkumar"
        ),

        QuizQuestion(
            "Who built modern Mysore development plans?",
            listOf(
                "Visvesvaraya",
                "Kempegowda",
                "Pampa",
                "Kanakadasa"
            ),
            "Visvesvaraya"
        ),

        QuizQuestion(
            "Who was a brave woman warrior?",
            listOf(
                "Onake Obavva",
                "Akka Mahadevi",
                "Rani Abbakka",
                "Sarvajna"
            ),
            "Onake Obavva"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_quiz)

        questionText =
            findViewById(R.id.questionText)

        radioGroup =
            findViewById(R.id.radioGroup)

        submitButton =
            findViewById(R.id.submitButton)

        scoreText =
            findViewById(R.id.scoreText)

        loadQuestion()

        submitButton.setOnClickListener {

            val selectedId =
                radioGroup.checkedRadioButtonId

            if (selectedId != -1) {

                val radioButton =
                    findViewById<RadioButton>(selectedId)

                val answer =
                    radioButton.text.toString()

                if (
                    answer ==
                    questionList[currentQuestion]
                        .correctAnswer
                ) {

                    score++
                }

                currentQuestion++

                if (
                    currentQuestion <
                    questionList.size
                ) {

                    loadQuestion()

                } else {

                    showScore()
                }
            }
        }
    }

    private fun loadQuestion() {

        radioGroup.removeAllViews()

        val question =
            questionList[currentQuestion]

        questionText.text =
            question.question

        for (option in question.options) {

            val radioButton =
                RadioButton(this)

            radioButton.text = option

            radioGroup.addView(radioButton)
        }
    }

    private fun showScore() {

        questionText.text =
            "🎉 Quiz Finished!"

        radioGroup.visibility =
            RadioGroup.GONE

        submitButton.visibility =
            Button.GONE

        scoreText.text =
            "Your Score: $score / ${questionList.size}"

        when {

            score >= 8 -> {

                scoreText.append(
                    "\n\nExcellent! 🌟"
                )
            }

            score >= 5 -> {

                scoreText.append(
                    "\n\nGood Job 👍"
                )
            }

            else -> {

                scoreText.append(
                    "\n\nKeep Learning 📚"
                )
            }
        }
    }
}