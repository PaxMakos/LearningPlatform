package com.example.learningplatform.presentation.quiz

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Question
import com.example.learningplatform.data.dataclasses.Quiz
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(

) : ViewModel(){
    private val _quiz = MutableLiveData<Quiz?>()
    val quiz = _quiz

    private val _questions = mutableListOf<Question>()
    val questions: List<Question>
        get() = _questions

    private val _usedQuestions = mutableListOf<Question>()

    private val _currentQuestionIndex = MutableLiveData<Int>(0)
    val currentQuestionIndex = _currentQuestionIndex


}