package com.example.learningplatform

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.learningplatform.presentation.courseDetails.CourseDetailScreen
import com.example.learningplatform.presentation.coursesPage.CoursesListPageScreen
import com.example.learningplatform.presentation.coursesPage.CoursesPageViewModel
import com.example.learningplatform.presentation.lessonPage.LessonPageScreen
import com.example.learningplatform.presentation.loginPage.LoginPageScreen
import com.example.learningplatform.presentation.loginPage.LoginPageViewModel
import com.example.learningplatform.presentation.modulePage.ModuleScreen
import com.example.learningplatform.presentation.quiz.QuestionPage
import com.example.learningplatform.presentation.quiz.QuizPage
import com.example.learningplatform.presentation.quiz.QuizResultsPage
import com.example.learningplatform.presentation.quiz.QuizViewModel
import com.example.learningplatform.presentation.titleBar.TitleBar
import com.example.learningplatform.presentation.titleBar.TitleBarViewModel
import com.example.learningplatform.ui.theme.LearningPlatformTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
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
                            CourseDetailScreen(courseId, navController)
                            titleBarViewModel.updateTitle("Course Detail")

                            Log.d("MainActivity", "Navigated to CourseDetail with courseId: $courseId")
                        }
                        composable(
                            "module/{moduleId}",
                            arguments = listOf(navArgument("moduleId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val moduleId = backStackEntry.arguments?.getInt("moduleId") ?: 0
                            ModuleScreen(moduleId, navController)
                            titleBarViewModel.updateTitle("Module")
                        }
                        composable(
                            "lesson/{lessonId}",
                            arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 0
                            LessonPageScreen(lessonId)
                            titleBarViewModel.updateTitle("Lesson")
                        }
                        composable(
                            "quiz/{quizId}",
                            arguments = listOf(navArgument("quizId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val quizId = backStackEntry.arguments?.getInt("quizId") ?: 0
                            QuizPage(quizId, navController)
                            titleBarViewModel.updateTitle("Quiz")
                        }
                        composable(
                            "quiz_questions/{quizId}",
                            arguments = listOf(navArgument("quizId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val quizId = backStackEntry.arguments?.getInt("quizId") ?: 0
                            val parentEntry = remember(backStackEntry) {
                                navController.getBackStackEntry("quiz/{quizId}")
                            }
                            val viewModel: QuizViewModel = hiltViewModel(parentEntry)
                            QuestionPage(quizId, navController, viewModel)
                            titleBarViewModel.updateTitle("Quiz")
                        }
                        composable(
                            "quiz_results/{quizId}",
                            arguments = listOf(navArgument("quizId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val quizId = backStackEntry.arguments?.getInt("quizId") ?: 0
                            val parentEntry = remember(backStackEntry) {
                                navController.getBackStackEntry("quiz/{quizId}")
                            }
                            val viewModel: QuizViewModel = hiltViewModel(parentEntry)
                            QuizResultsPage(quizId, navController, viewModel)
                            titleBarViewModel.updateTitle("Quiz Results")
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