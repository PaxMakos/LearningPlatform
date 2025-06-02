package com.example.learningplatform.presentation.lessonPage

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Lesson
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.File
import javax.inject.Inject

@HiltViewModel
class LessonViewModel  @Inject constructor(

) : ViewModel() {
    private val _lesson = MutableLiveData<Lesson>()
    val lesson = _lesson

    val placeholder: Lesson = Lesson(
        1,
        "lesson 1",
        File("")
    )

    fun getLessonDetails(lessonId: Int) {
        // Simulate fetching lesson details
        _lesson.value = placeholder
    }
}