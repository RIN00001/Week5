package com.example.week5.Soal3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuizScreen(viewModel: QuizViewModel = viewModel()) {
    if (viewModel.isFinished) {
        ResultScreen(
            score = viewModel.user.score,
            total = viewModel.totalQuestions(),
            answers = viewModel.user.answers,
            onRestart = { viewModel.restartQuiz() }
        )
    } else {
        QuestionScreen(
            question = viewModel.currentQuestion,
            selectedOption = viewModel.selectedOption,
            onSelect = { viewModel.selectOption(it) },
            onNext = { viewModel.nextQuestion() }
        )
    }
}



@Composable
fun QuestionScreen(
    question: Question,
    selectedOption: Options?,
    onSelect: (Options) -> Unit,
    onNext: () -> Unit,
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = question.text, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))

        question.options.forEach { option ->
            Button(
                onClick = { onSelect(option) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedOption == option) Color(0xFFE91E63)
                    else Color(0xFFC9D4DC)
                )

            ) {
                Text(text = option.text)
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onNext,
            modifier = Modifier.align (Alignment.End)
                .fillMaxWidth()
            ,
            enabled = selectedOption != null,
            colors = ButtonDefaults.buttonColors(Color(0xFF4894D2))
        ){
            Text("Next")
        }
    }
}