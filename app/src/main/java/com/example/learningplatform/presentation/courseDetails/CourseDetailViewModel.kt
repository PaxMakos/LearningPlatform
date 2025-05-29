package com.example.learningplatform.presentation.courseDetails

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.learningplatform.data.dataclasses.Course
import com.example.learningplatform.data.dataclasses.CourseElement
import com.example.learningplatform.data.dataclasses.CourseModule
import com.example.learningplatform.data.dataclasses.CourseQuiz
import com.example.learningplatform.presentation.titleBar.TitleBarViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CourseDetailViewModel @Inject constructor(

) : ViewModel() {
    private val _course = MutableLiveData<Course>()
    val course = _course

    private val _courseModules = mutableListOf<CourseModule?>()
    val courseModules: List<CourseModule?> = _courseModules

    private val _courseQuizes = mutableListOf<CourseQuiz?>()
    val courseQuizes: List<CourseQuiz?> = _courseQuizes

    private val _courseElements = mutableListOf<CourseElement?>()
    val courseElements: List<CourseElement?> = _courseElements

    val placeholderCourse: Course = Course(
        1,
        "course 1",
        "Description of course 1 Description of course 1 Description of course 1 Description of course 1 Description of course 1 Description of course 1",
        100.0f,
        true,
        "Location 1"
    )

    val placeholderModules: List<CourseModule> = listOf(
        CourseModule(1, "Module 1",  1),
        CourseModule(2, "Module 2",  2),
        CourseModule(3, "Module 3",  4)
    )

    val placeholderQuizes: List<CourseQuiz> = listOf(
        CourseQuiz(1, "Quiz 1", 3),
        CourseQuiz(2, "Quiz 2", 5)
    )

    fun getCourseDetails(courseId: Int) {
        // Simulate fetching course details
        _course.value = placeholderCourse

        // Simulate fetching course modules
        _courseModules.clear()
        _courseModules.addAll(placeholderModules)

        // Simulate fetching course quizzes
        _courseQuizes.clear()
        _courseQuizes.addAll(placeholderQuizes)

        _courseElements.clear()

        for (module in _courseModules) {
            if (module != null) {
                val id = module.module_ID
                val name = module.module_name
                val orderNumber = module.order_number
                var added = false

                for (i in _courseElements.indices) {
                    val element = _courseElements[i]
                    if (element == null || element.order_number > orderNumber) {
                        _courseElements.add(i, CourseElement(id, name, false, orderNumber))
                        added = true
                        break
                    }
                }

                if (!added) {
                    _courseElements.add(CourseElement(id, name, false, orderNumber))
                }
            }
        }

        for (quiz in _courseQuizes) {
            if (quiz != null) {
                val id = quiz.quiz_ID
                val name = quiz.quiz_name
                val orderNumber = quiz.order_number
                var added = false

                for (i in _courseElements.indices) {
                    val element = _courseElements[i]
                    if (element == null || element.order_number > orderNumber) {
                        _courseElements.add(i, CourseElement(id, name, true, orderNumber))
                        added = true
                        break
                    }
                }

                if (!added) {
                    _courseElements.add(CourseElement(id, name, true, orderNumber))
                }
            }
        }
    }
}