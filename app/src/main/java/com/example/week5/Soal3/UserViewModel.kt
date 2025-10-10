package com.example.week5.Soal3

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel(){
    var user by mutableStateOf(User(name = "Guest"))
        private set

    var currentIndex by mutableStateOf(0)
        private set

    var selectedOption by mutableStateOf<Options?>(null)
        private set

    var isFinished by mutableStateOf(false)
        private set

    val currentQuestion: Question
        get() = questions[currentIndex]

    private val questions: List<Question> = listOf(
        Question(
            text = "What is the capital of France?",
            options = listOf(
                Options("Berlin", false),
                Options("Madrid", false),
                Options("Paris", true),
                Options("Rome", false)
            )
        ),
        Question(
            text = "Which planet is known as the Red Planet?",
            options = listOf(
                Options("Earth", false),
                Options("Mars", true),
                Options("Jupiter", false),
                Options("Saturn", false)
            )
        ),
        Question(
            text = "Who wrote 'Hamlet'?",
            options = listOf(
                Options("Charles Dickens", false),
                Options("Mark Twain", false),
                Options("William Shakespeare", true),
                Options("Jane Austen", false)
            )
        ),
        Question(
            text = "What is the largest ocean on Earth?",
            options = listOf(
                Options("Atlantic Ocean", false),
                Options("Indian Ocean", false),
                Options("Arctic Ocean", false),
                Options("Pacific Ocean", true)
            )
        ),
        Question(
            text = "What is the chemical symbol for gold?",
            options = listOf(
                Options("Ag", false),
                Options("Au", true),
                Options("Gd", false),
                Options("Pb", false)
            )
        ),
        Question(
            text = "Which hiragana character represents the sound 'ka'?",
            options = listOf(
                Options("き", false),
                Options("か", true),
                Options("く", false),
                Options("こ", false)
            )
        ),
        Question(
            text = "What is the Japanese word for 'thank you'?",
            options = listOf(
                Options("こんにちは", false),
                Options("ありがとう", true),
                Options("さようなら", false),
                Options("すみません", false)
            )
        ),
        Question(
            text = "Which city is famous for its cherry blossoms in Japan?",
            options = listOf(
                Options("Osaka", false),
                Options("Kyoto", true),
                Options("Sapporo", false),
                Options("Nagoya", false)
            )
        ),
        Question(
            text = "Who is the legendary samurai known for his duels?",
            options = listOf(
                Options("Oda Nobunaga", false),
                Options("Miyamoto Musashi", true),
                Options("Toyotomi Hideyoshi", false),
                Options("Tokugawa Ieyasu", false)
            )
        ),
        Question(
            text = "What is the traditional Japanese garment called?",
            options = listOf(
                Options("Hanbok", false),
                Options("Kimono", true),
                Options("Cheongsam", false),
                Options("Sari", false)
            )
        ),
        Question(
            text = "Which dish consists of raw fish served over rice?",
            options = listOf(
                Options("Tempura", false),
                Options("Sushi", true),
                Options("Ramen", false),
                Options("Okonomiyaki", false)
            )
        )
    )

    fun selectOption(option: Options){
        selectedOption = option
    }

    fun nextQuestion() {
        selectedOption?.let { selected ->
            val answer = UserAnswer(
                question = currentQuestion,
                selectedOption = selected
            )
            user.answers.add(answer)
            currentQuestion.isAnswered = true

            if (selected.isCorrect) {
                user = user.copy(score = user.score + 1)
            }

            val next = getRandomUnansweredQuestion()
            if (next == null) {
                isFinished = true
            } else {
                selectedOption = null
                currentIndex = questions.indexOf(next)
            }
        }
    }


    fun getRandomUnansweredQuestion(): Question? {
        val unanswered = questions.filter { !it.isAnswered }
        return if (unanswered.isNotEmpty()) unanswered.random() else null
    }

    fun restartQuiz() {
        user = User(name = user.name)
        selectedOption = null
        isFinished = false
        questions.forEach { it.isAnswered = false }
        val first = getRandomUnansweredQuestion()
        currentIndex = if (first != null) questions.indexOf(first) else 0
    }


    fun totalQuestions(): Int = questions.size
}