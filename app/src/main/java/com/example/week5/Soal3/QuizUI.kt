package com.example.week5.Soal3


import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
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











