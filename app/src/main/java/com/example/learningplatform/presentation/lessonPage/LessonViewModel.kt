package com.example.learningplatform.presentation.lessonPage

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Lesson
import com.example.learningplatform.data.dataclasses.LessonPreProcessed
import com.example.learningplatform.data.repositories.LessonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.File
import javax.inject.Inject

@HiltViewModel
class LessonViewModel  @Inject constructor(
    private val lessonRepository: LessonRepository
) : ViewModel() {
    private val _lesson = MutableLiveData<LessonPreProcessed>()
    val lesson = _lesson

    fun getLessonDetails(lessonId: Int) {
        // Simulate fetching lesson details
        _lesson.value = lessonRepository.getLessonTest()
    }
}