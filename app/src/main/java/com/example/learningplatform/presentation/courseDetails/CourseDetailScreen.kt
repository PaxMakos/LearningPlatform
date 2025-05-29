package com.example.learningplatform.presentation.courseDetails

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.learningplatform.data.dataclasses.Course

@Composable
fun CourseDetailScreen(courseId: Int, navController: NavController, viewModel: CourseDetailViewModel= hiltViewModel()) {
    viewModel.getCourseDetails(courseId)

    Text(
        "Course Detail for ID: $courseId" +
                "\nName: ${viewModel.course.value?.course_name}" +
                "\nDescription: ${viewModel.course.value?.course_description}" +
                "\nPrice: ${viewModel.course.value?.course_price}" +
                "\nPractical: ${viewModel.course.value?.course_practical}" +
                "\nLocation: ${viewModel.course.value?.course_practical_location}"
    )
}
