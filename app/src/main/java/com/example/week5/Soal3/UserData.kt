package com.example.week5.Soal3

data class Options(
    val text: String,
    val isCorrect: Boolean
)
data class Question(
    val text: String,
    var isAnswered: Boolean = false,
    val options: List<Options>
)
data class UserAnswer(
    val question: Question,
    val selectedOption: Options
)

data class User(
    val name: String,
    var score: Int = 0,
    val answers: MutableList<UserAnswer> = mutableListOf()
)
