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

    )

    fun selectOption(option: Options){
        selectedOption = option
    }

    fun nextQuestion(){
        selectedOption?.let { selected ->
            val answer = UserAnswer(
                question = currentQuestion,
                selectedOption = selected
            )
            user.answers.add(answer)

            if(selected.isCorrect){
                user = user.copy(score = user.score + 1)
            }

            if(currentIndex < questions.size - 1){
                currentIndex++
                selectedOption = null
            } else {
                isFinished = true
            }
        }




}

    fun restartQuiz(){
        user = User(name = user.name)
        currentIndex = 0
        selectedOption = null
        isFinished = false
    }
    fun totalQuestions(): Int = questions.size
}