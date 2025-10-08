package com.example.week5.Soal1
data class Workout(
    val name: String,
    val selected: Boolean = false
)

data class Profile(
    val name: String,
    val height: Int,
    val weight: Int,
    val age: Int,
    var workouts: List<Workout>,
    var isFriended: Boolean = false
)