package com.example.learningplatform.presentation.courseDetails

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Course
import com.example.learningplatform.data.dataclasses.CourseElement

@Composable
fun CourseDetailScreen(courseId: Int, navController: NavController, viewModel: CourseDetailViewModel = hiltViewModel()) {
    val courseState = viewModel.course.observeAsState(ApiState.Loading)
    val contentState = viewModel.courseElements.observeAsState(ApiState.Loading)

    LaunchedEffect(Unit) {
        viewModel.getCourseDetails(courseId)
        viewModel.getCourseElements(courseId)
    }

    when (courseState.value) {
        is ApiState.Loading -> {
            Text(
                text = "Loading course details...",
                modifier = Modifier.padding(16.dp),
                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
            )
        }
        is ApiState.Success<*> -> {
            val course = (courseState.value as ApiState.Success<Course>).data

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = course.course_name,
                    modifier = Modifier.padding(bottom = 16.dp),
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            LazyColumn (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .padding(bottom = 24.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Text(
                            text = "Price:\n${course.course_price} EUR",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = {
                                Log.d(
                                    "CourseDetailScreen",
                                    "Enroll button clicked for course ID: ${course.course_ID}"
                                )
                            }
                        ) {
                            Text(text = "Enroll")
                        }
                    }

                    Text(
                        text = course.course_description ?: "No description available",
                        modifier = Modifier
                            .padding(bottom = 24.dp)
                            .fillMaxWidth(),
                    )

                    if (course.course_practical == true) {
                        Text(
                            text = "This course includes practical sessions.",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "Practical Location: ${course.course_practical_location ?: "N/A"}",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    } else {
                        Text(
                            text = "This course does not include practical sessions.",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }
                }

                when(contentState.value) {
                    is ApiState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "Loading course content...")
                            }
                        }
                    }
                    is ApiState.Success<*> -> {
                        val elements = (contentState.value as ApiState.Success<List<CourseElement>>).data

                        items(elements.size) { index ->
                            val element = elements[index]
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 2.dp, end = 2.dp)
                                    .border(
                                        width = 0.5.dp,
                                        color = Color.Black
                                    ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = element.name,
                                    style = TextStyle(
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    modifier = Modifier.padding(start = 16.dp)
                                )
                                Button(
                                    onClick = {
                                        if (element.quiz) {
                                            //Log.d("CourseDetailScreen", "Quiz details clicked for element ${index + 1}")
                                            navController.navigate("quiz/${element.id}")
                                        } else {
                                            // Log.d("CourseDetailScreen", "Module details clicked for element ${index + 1}")
                                            navController.navigate("module/${element.id}")
                                        }
                                    },
                                    modifier = Modifier.padding(
                                        end = 16.dp,
                                        top = 4.dp,
                                        bottom = 4.dp
                                    )
                                ) {
                                    Text(text = "Details")
                                }
                            }
                        }
                    }

                    is ApiState.Error -> {
                        item {
                            val error = (contentState.value as ApiState.Error).message
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "Failed to fetch course content: $error")
                            }
                        }
                    }
                }
            }
        }
        is ApiState.Error -> {
            val error = (courseState.value as ApiState.Error).message

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Failed to fetch courses: $error")
            }

            Log.d("CoursesDetailsScreen", "Error fetching courses: $error")
        }
    }
}
