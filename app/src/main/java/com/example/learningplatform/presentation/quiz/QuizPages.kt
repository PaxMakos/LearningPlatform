package com.example.learningplatform.presentation.quiz

import android.inputmethodservice.Keyboard
import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.RecomposeScope
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.learningplatform.data.dataclasses.Question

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
    LaunchedEffect(quizId) {
        viewModel.getQuizDetails(quizId)
        viewModel.getNextQuestion()
        Log.d("Question", viewModel.currentQuestion.value?.question_text ?: "No question loaded")
    }

    Log.d("Question", viewModel.currentQuestion.value?.question_text ?: "No question loaded")

    val quiz = viewModel.quiz
    val questionsInQuiz = quiz.value?.quiz_questions ?: 0

    val questionNumber = viewModel.questionsAndAnswers.size + 1
    val currentQuestion = viewModel.currentQuestion.observeAsState()

    Column {
        Text(
            text = quiz.value?.quiz_name ?: "Loading quiz details...",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Text(
            text = "Question $questionNumber of $questionsInQuiz",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = currentQuestion.value?.question_text ?: "Loading question...",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        val a = currentQuestion.value?.answer_choices?.a ?: "A"
        val b = currentQuestion.value?.answer_choices?.b ?: "B"
        val c = currentQuestion.value?.answer_choices?.c ?: "C"
        val d = currentQuestion.value?.answer_choices?.d ?: "D"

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

    Log.d("Question Number", "Current question number: $questionNumber, Questions in quiz: $questionsInQuiz")
}

@Composable
fun QuizResultsPage(
    quizId: Int,
    navController: NavController,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val quiz = viewModel.quiz.value
    val questionsAndAnswers = viewModel.questionsAndAnswers

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        var score = 0

        questionsAndAnswers.forEach { (question, answer) ->
            if (question.correct_answer == answer) {
                score++
            }
        }

        Text(
            text = "Quiz Results",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Quiz: ${quiz?.quiz_name ?: "Loading..."}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Your Score: $score out of ${questionsAndAnswers.size}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Questions and Answers:",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        questionsAndAnswers.forEach { (question, answer) ->
            var correctAnswer = question.correct_answer ?: "No correct answer"
            var answerText = when (answer) {
                "A" -> question.answer_choices.a ?: "No answer"
                "B" -> question.answer_choices.b ?: "No answer"
                "C" -> question.answer_choices.c ?: "No answer"
                "D" -> question.answer_choices.d ?: "No answer"
                else -> "Invalid answer"
            }

            if (correctAnswer == answer) {
                correctAnswer = "Correct"
            } else {
                correctAnswer = "Incorrect (Correct answer: $correctAnswer)"
            }

            Text(
                text = "Q: ${question.question_text}\nYour Answer: $answerText\n$correctAnswer",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Button(
            onClick = {
                navController.navigate("quiz/${quizId}")
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Back to Quiz")
        }
    }
}