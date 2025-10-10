package com.example.week5.Soal3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ResultScreenPreview(){
    val sampleAnswers = listOf(
        UserAnswer(
            question = Question(
                text = "What is the capital of France?",
                options = listOf(
                    Options("Berlin", false),
                    Options("Madrid", false),
                    Options("Paris", true),
                    Options("Rome", false)
                )
            ),
            selectedOption = Options("Berlin", false)
        ),
        UserAnswer(
            question = Question(
                text = "What is 2 + 2?",
                options = listOf(
                    Options("3", false),
                    Options("4", true),
                    Options("5", false),
                    Options("6", false)
                )
            ),
            selectedOption = Options("4", true)
        )
    )
    ResultScreen(score = 1, total = 2, onRestart = {}, answers = sampleAnswers)
}

@Composable
fun ResultScreen(score: Int, total: Int, onRestart: () -> Unit, answers: List<UserAnswer>){
    val  incorrectAnswer = answers.filter { !it.selectedOption.isCorrect }
    Box(modifier = Modifier.fillMaxSize()
        , contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) { Text(
            text = "Quiz Finished!",
            style = MaterialTheme.typography.headlineMedium
        )
            Spacer(Modifier.height(24.dp))
            ResultCard(score = score, total = total, answers = answers)
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onRestart,
                colors = ButtonDefaults.buttonColors(Color(0xFF21A1DE))
            ) {
                Text("Restart Quiz")
            }

        }
    }
}
