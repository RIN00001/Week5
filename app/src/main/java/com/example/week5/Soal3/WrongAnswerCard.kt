package com.example.week5.Soal3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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






@Preview(showBackground = true)
@Composable
fun resultScreenPreview() {
    val sampleAnswers = listOf(
        UserAnswer(
            question = Question(
                text = "What is 2+2?",
                options = listOf(
                    Options("3", false),
                    Options("4", true)
                )
            ),
            selectedOption = Options("3", false)
        )
    )
    val score = 0
    val total = 1
    val onRestart = {}

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Quiz Finished!", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))
        ResultCard(score = score, total = total, answers = sampleAnswers)
        Spacer(Modifier.height(24.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onRestart,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF485E93))
        ) {
            Text(text = "Restart Quiz", color = Color.White)
        }
    }
}

@Composable
fun ResultCard(score:Int,total:Int,answers: List<UserAnswer>){
    val  incorrectAnswer = answers.filter { !it.selectedOption.isCorrect }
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
                        containerColor = Color(0xFFFFFFFF)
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
}