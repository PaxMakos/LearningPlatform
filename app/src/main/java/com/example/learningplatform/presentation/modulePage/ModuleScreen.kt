package com.example.learningplatform.presentation.modulePage

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.learningplatform.data.ApiState
import com.example.learningplatform.data.dataclasses.Module
import com.example.learningplatform.data.dataclasses.ModuleLesson

@Composable
fun ModuleScreen(moduleId: Int, navController: NavController, viewModel: ModuleViewModel = hiltViewModel())
{
    val moduleState = viewModel.module.observeAsState(ApiState.Loading)
    val lessonsState = viewModel.lessons.observeAsState(ApiState.Loading)

    LaunchedEffect(Unit) {
        viewModel.getModuleDetails(moduleId)
        viewModel.getModuleLessons(moduleId)
    }

    when (moduleState.value) {
        is ApiState.Loading -> {
            Text(
                text = "Loading module details...",
                modifier = Modifier.padding(16.dp),
                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
            )
        }
        is ApiState.Success<*> -> {
            val module = (moduleState.value as ApiState.Success<Module>).data

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = module.module_name ,
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                when (lessonsState.value) {
                    is ApiState.Loading -> {
                        Text(
                            text = "Loading lessons...",
                            modifier = Modifier.padding(16.dp),
                            style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
                        )
                    }
                    is ApiState.Success<*> -> {
                        val lessons = (lessonsState.value as ApiState.Success<List<ModuleLesson>>).data

                        LazyColumn {
                            items(lessons.size) { index ->
                                val element = lessons[index]
                                Row (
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
                                        text = element.lesson_name,
                                        style = TextStyle(
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        modifier = Modifier.padding(start = 16.dp)
                                    )
                                    Button (
                                        onClick = {
                                            navController.navigate("lesson/${element.lesson_ID}")
                                        },
                                        modifier = Modifier.padding(end = 16.dp, top =4.dp, bottom = 4.dp)
                                    ) {
                                        Text(text = "Details")
                                    }
                                }
                            }
                        }
                    }
                    is ApiState.Error -> {
                        val errorMessage = (lessonsState.value as ApiState.Error).message
                        Text(
                            text = "Error: $errorMessage",
                            modifier = Modifier.padding(16.dp),
                            style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
                        )
                    }
                }
            }
        }
        is ApiState.Error -> {
            val errorMessage = (moduleState.value as ApiState.Error).message
            Text(
                text = "Error: $errorMessage",
                modifier = Modifier.padding(16.dp),
                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium)
            )
        }
    }


}