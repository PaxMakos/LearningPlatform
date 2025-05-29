package com.example.learningplatform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.learningplatform.presentation.courseDetails.CourseDetailScreen
import com.example.learningplatform.presentation.courseDetails.CourseDetailViewModel
import com.example.learningplatform.presentation.coursesPage.CoursesListPageScreen
import com.example.learningplatform.presentation.coursesPage.CoursesPageViewModel
import com.example.learningplatform.ui.theme.LearningPlatformTheme
import com.example.learningplatform.presentation.loginPage.LoginPageViewModel
import com.example.learningplatform.presentation.loginPage.LoginPageScreen
import com.example.learningplatform.presentation.titleBar.TitleBar
import com.example.learningplatform.presentation.titleBar.TitleBarViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningPlatformTheme {
                val navController = rememberNavController()
                val navBackStackEntry = navController.currentBackStackEntryAsState().value
                val currentRoute = navBackStackEntry?.destination?.route

                val titleBarViewModel: TitleBarViewModel by viewModels()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        if (currentRoute != "login") {
                            TitleBar(
                                viewModel = titleBarViewModel,
                                navController = navController
                            )
                        }
                    }

                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            val viewModel: LoginPageViewModel by viewModels()
                            LoginPageScreen(navController, viewModel= viewModel)

                        }
                        composable("courses") {
                            val viewModel: CoursesPageViewModel by viewModels()
                            CoursesListPageScreen(navController, viewModel = viewModel)
                            titleBarViewModel.updateTitle("Courses")
                        }
                        composable(
                            "courseDetail/{courseId}",
                            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val courseId = backStackEntry.arguments?.getString("courseId")?.toInt() ?: 0
                            val viewModel: CourseDetailViewModel by viewModels()
                            CourseDetailScreen(courseId, navController, viewModel = viewModel)
                            titleBarViewModel.updateTitle("Course Detail")
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearningPlatformTheme {
        Greeting("Android")
    }
}