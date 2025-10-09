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
import androidx.compose.ui.unit.dp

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
            if (incorrectAnswer.isNotEmpty()){
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 150.dp)
                ) {
                    items(incorrectAnswer.size){ index ->
                        val answer = answers[index]
                        val correctAnswer = answer.question.options.first{ it.isCorrect}
                        Card(
                            modifier = Modifier
                                .width(300.dp)
                                .height(200.dp)
                                .padding(8.dp)
                                .shadow(
                                    elevation = 4.dp,
                                    shape = MaterialTheme.shapes.medium
                                )
                            , colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFD2B9BC)
                            )
                        ) {

                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Q${index + 1}: ${answer.question.text}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Your Answer: ${answer.selectedOption.text}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFE91E63)
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = "Correct Answer: ${correctAnswer.text}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF388E3C)
                                )
                            }

                        }
                    }
                }
                Text(
                    text = "Your Score: $score / $total",
                    style = MaterialTheme.typography.titleLarge
                )
            } else {
                Text(
                    text = "Perfect Score! $score / $total",
                    style = MaterialTheme.typography.titleLarge
                )
            }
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
