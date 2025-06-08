package com.example.learningplatform.presentation.quiz

import android.inputmethodservice.Keyboard
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun QuizPage(
    quizId: Int,
    navController: NavController,
    viewModel: QuizViewModel = hiltViewModel()
) {
    viewModel.getQuizDetails(quizId)

    val quiz = viewModel.quiz.value ?: viewModel.quiz.value
    val questionsInQuiz = quiz?.quiz_questions ?: 0
    val passMark = quiz?.quiz_pass_mark ?: 0


    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Text(
            text = quiz?.quiz_name ?: "Loading quiz details...",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = quiz?.quiz_description ?: "No description available.",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = "Total Questions: $questionsInQuiz",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Pass Mark: $passMark",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        Button(
            onClick = {
                navController.navigate("quiz_questions/${quizId}")
            },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(text = "Start Quiz")
        }
    }
}

@Composable
fun QuestionPage (
    quizId: Int,
    navController: NavController,
    viewModel: QuizViewModel = hiltViewModel()
){
    viewModel.getQuizDetails(quizId)
    viewModel.getNextQuestion()

    val quiz = viewModel.quiz.value ?: viewModel.quiz.value
    val questionsInQuiz = quiz?.quiz_questions ?: 0

    val questionNumber = viewModel.questionsAndAnswers.size + 1

    val currentQuestion = viewModel.currentQuestion.value

    Column {
        Text(
            text = quiz?.quiz_name ?: "Loading quiz details...",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Text(
            text = "Question $questionNumber of $questionsInQuiz",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = currentQuestion?.question_text ?: "Loading question...",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        val a = currentQuestion?.answer_choices?.a ?: "A"
        val b = currentQuestion?.answer_choices?.b ?: "B"
        val c = currentQuestion?.answer_choices?.c ?: "C"
        val d = currentQuestion?.answer_choices?.d ?: "D"

        Row (
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(text = "A: $a", modifier = Modifier.padding(end = 8.dp))
            Button(
                onClick = {
                    viewModel.submitAnswer("A")
                    if (questionNumber < questionsInQuiz) {
                        viewModel.getNextQuestion()
                    } else {
                        navController.navigate("quiz_results/${quizId}")
                    }
                }
            ) {
                Text(text = "Select A")
            }
        }
        Row (
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(text = "B: $b", modifier = Modifier.padding(end = 8.dp))
            Button(
                onClick = {
                    viewModel.submitAnswer("B")
                    if (questionNumber < questionsInQuiz) {
                        viewModel.getNextQuestion()
                    } else {
                        navController.navigate("quiz_results/${quizId}")
                    }
                }
            ) {
                Text(text = "Select B")
            }
        }
        Row (
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(text = "C: $c", modifier = Modifier.padding(end = 8.dp))
            Button(
                onClick = {
                    viewModel.submitAnswer("C")
                    if (questionNumber < questionsInQuiz) {
                        viewModel.getNextQuestion()
                    } else {
                        navController.navigate("quiz_results/${quizId}")
                    }
                }
            ) {
                Text(text = "Select C")
            }
        }
        Row (
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(text = "D: $d", modifier = Modifier.padding(end = 8.dp))
            Button(
                onClick = {
                    viewModel.submitAnswer("D")
                    if (questionNumber < questionsInQuiz) {
                        viewModel.getNextQuestion()
                    } else {
                        navController.navigate("quiz_results/${quizId}")
                    }
                }
            ) {
                Text(text = "Select D")
            }
        }
    }
}