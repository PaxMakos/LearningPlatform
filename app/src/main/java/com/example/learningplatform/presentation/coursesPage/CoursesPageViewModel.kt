package com.example.learningplatform.presentation.coursesPage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningplatform.data.dataclasses.Course
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoursesPageViewModel @Inject constructor(
    //to do
) : ViewModel() {
    private val _courses = mutableListOf<Course?>()
    val courses: List<Course?> = _courses

    val placeholderCourses : List<Course> = listOf(
        Course(1, "course 1", "Description of course 1 Description of course 1 Description of course 1 Description of course 1 Description of course 1 Description of course 1 Description of course 1", 100.0f, true, "Location 1"),
        Course(2, "course 2", "Description of course 2", 150.0f, false, null),
        Course(3, "course 3", "Description of course 3", 200.0f, true, "Location 2"),
        Course(4, "course 4", "Description of course 4", 250.0f, false, null),
        Course(5, "course 5", "Description of course 5", 300.0f, true, "Location 3"),
        Course(6, "course 6", "Description of course 6", 350.0f, false, null),
        Course(7, "course 7", "Description of course 7", 400.0f, true, "Location 4"),
        Course(8, "course 8", "Description of course 8", 450.0f, false, null),
        Course(9, "course 9", "Description of course 9", 500.0f, true, "Location 5"),
        Course(10, "course 10", "Description of course 10", 550.0f, false, null)
    )

    fun getCourses(filter: String? = null) {
        viewModelScope.launch {
            if (filter.isNullOrEmpty()) {
                _courses.clear()
                _courses.addAll(placeholderCourses)
            } else if (filter.isNotEmpty()) {
                _courses.clear()
                _courses.addAll(placeholderCourses.filter { it.couse_ID % 2 == 0 })
            } else {
                _courses.clear()
            }
        }
    }
}