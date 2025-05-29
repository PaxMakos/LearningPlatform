package com.example.learningplatform.presentation.coursesPage

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ListItem
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment

@Composable
fun CoursesListPageScreen(navController: NavController, viewModel: CoursesPageViewModel = hiltViewModel()) {
    val courses = viewModel.courses

    Column (modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        viewModel.getCourses()

        LazyColumn {
            items(courses.size) { index ->
                val course = courses[index]

                if(course != null) {
                    ListItem(
                        headlineContent = {
                            Text(course.course_name)
                        },
                        supportingContent = {
                            Text(course.course_description ?: "No description available")
                        },
                        trailingContent = {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight(),
                            ) {
                                Button(
                                    onClick = {
                                        navController.navigate("courseDetail/${course.couse_ID}")
                                    },
                                    modifier = Modifier
                                        .padding(vertical = 8.dp)
                                ) {
                                    Text("Details")
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}