package com.example.week5.Soal1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel


class ProfileViewModel : ViewModel(){
    var profile by mutableStateOf(
        Profile(
            name = "John Doe",
            height = 175,
            weight = 70,
            age = 25,
            workouts = listOf(
                Workout("Running"),
                Workout("Swimming"),
            ),
            isFriended = false
        )
    )
        private set
    var availableWorkouts by mutableStateOf(
        listOf(
            Workout("Morning Yoga"),
            Workout("Cardio Blast"),
            Workout("Strength Training"),
            Workout("Evening Run"),
            Workout("Cycling")
        )
    )
        private set

    var friends = listOf(
        Profile("Evan M.", 180, 75, 29, emptyList()),
        Profile("Tanjung D.", 168, 60, 21, emptyList()),
        Profile("RudiTak", 170, 65, 18, emptyList())
    )

    fun addFriend(friendName: String){
        friends = friends.map {
            if(it.name == friendName) it.copy(isFriended = true) else it

        }
    }

    fun toggleWorkout(name: String){
            availableWorkouts = availableWorkouts.map {
                if(it.name == name) it.copy(selected = !it.selected) else it
            }
        val selectedWorkouts = availableWorkouts.filter {it.selected}
        profile = profile.copy(workouts = selectedWorkouts)
    }
}