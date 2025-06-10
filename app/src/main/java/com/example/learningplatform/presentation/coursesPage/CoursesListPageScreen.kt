package com.example.learningplatform.presentation.coursesPage

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Course

@Composable
fun CoursesListPageScreen(navController: NavController, viewModel: CoursesPageViewModel = hiltViewModel()) {
    val coursesState = viewModel.courses.observeAsState(ApiState.Loading)

    LaunchedEffect(Unit) {
        viewModel.getCourses()
    }

    when (coursesState.value){
        is ApiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is ApiState.Success<*> -> {
            val courses = (coursesState.value as ApiState.Success<List<Course>>).data

            Column (modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                viewModel.getCourses()

                LazyColumn {
                    items(courses.size) { index ->
                        val course = courses[index]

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
        is ApiState.Error -> {
            val error = (coursesState.value as ApiState.Error).message ?: "Unknown error"

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Failed to fetch courses: $error")
            }

            Log.d("CoursesListPageScreen", "Error fetching courses: $error")
        }
    }
}