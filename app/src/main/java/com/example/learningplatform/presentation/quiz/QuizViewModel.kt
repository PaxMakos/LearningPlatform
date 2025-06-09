package com.example.learningplatform.presentation.quiz

import android.util.Log
import androidx.compose.runtime.remember
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Answer
import com.example.learningplatform.data.dataclasses.Question
import com.example.learningplatform.data.dataclasses.Quiz
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

@HiltViewModel
class QuizViewModel @Inject constructor(

) : ViewModel() {
    private val _quiz = MutableLiveData<Quiz?>()
    val quiz = _quiz

    private val _questions = mutableListOf<Question>()
    val questions = _questions

    private val _questionsAndAnswers = mutableMapOf<Question, String>()
    val questionsAndAnswers = _questionsAndAnswers

    private val _currentQuestion = MutableLiveData<Question?>()
    val currentQuestion = _currentQuestion

    private val placeholderQuiz = Quiz(
        quiz_ID = 1,
        quiz_name = "Sample Quiz",
        quiz_description = "This is a sample quiz description.",
        quiz_questions = 2,
        quiz_pass_mark = 1
    )

    private val placeholderQuestions: List<Question> = listOf(
        Question(
            question_ID = 1,
            quiz = 1,
            question_text = "What is the capital of France?",
            answer_choices = Answer(
                a = "Paris",
                b = "London",
                c = "Berlin",
                d = "Madrid"
            ),
            correct_answer = "A"
        ),
        Question(
            question_ID = 2,
            quiz = 1,
            question_text = "What is 2 + 2?",
            answer_choices = Answer(
                a = "3",
                b = "4",
                c = "5",
                d = "6"
            ),
            correct_answer = "B"
        ),
        Question(
            question_ID = 3,
            quiz = 1,
            question_text = "What is the largest planet in our solar system?",
            answer_choices = Answer(
                a = "Earth",
                b = "Mars",
                c = "Jupiter",
                d = "Saturn"
            ),
            correct_answer = "C"
        )
    )

    fun getQuizDetails(quizId: Int) {
        _quiz.value = placeholderQuiz
        _questions.clear()
        _questions.addAll(placeholderQuestions)
    }

    fun getNextQuestion() {
        if (_questions.isNotEmpty()) {
            val nextQuestion = Random.nextInt(questions.size)

            _currentQuestion.value = questions.removeAt(nextQuestion)
        }
    }

    fun submitAnswer(
        answer: String
    ) {
        _currentQuestion.value?.let { question ->
            _questionsAndAnswers[question] = answer
        }

        Log.d("QuizViewModel", "Submitted answer: $answer for question: ${_currentQuestion.value?.question_text}")
        Log.d("QuizViewModel", "Current answers: ${_questionsAndAnswers.size}")
    }

}