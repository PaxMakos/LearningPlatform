package com.example.learningplatform.data

import com.example.learningplatform.data.dataclasses.*
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface AuthService {
    @Multipart
    @POST("login/")
    suspend fun login(
        @Part("username") username: RequestBody,
        @Part("password") password: RequestBody
    ): Response<AuthResponse>
}

interface CourseService {
    @GET("courses/")
    suspend fun getCourses(): Response<CoursesResponse>

    @GET("course/{courseId}/")
    suspend fun getCourseDetails(courseId: Int): Response<CourseResponse>

    @GET("course/{courseId}/elements/")
    suspend fun getCourseElements(courseId: Int): Response<CourseElementsResponse>
}

interface ModuleService {
    @GET("modules/")
    suspend fun getModules(): Response<ModulesResponse>

    @GET("module/{moduleId}/")
    suspend fun getModuleDetails(moduleId: Int): Response<ModuleResponse>

    @GET("module/{moduleId}/lessons/")
    suspend fun getModuleLessons(moduleId: Int): Response<ModuleLessonsResponse>
}

interface QuizService {
    @GET("quizzes/")
    suspend fun getQuizzes(): Response<QuizzesResponse>

    @GET("quiz/{quizId}/")
    suspend fun getQuizDetails(quizId: Int): Response<QuizResponse>

    @GET("quiz/{quizId}/questions/")
    suspend fun getQuizQuestions(quizId: Int): Response<QuestionsResponse>
}

interface LessonService {
    @GET("lessons/")
    suspend fun getLessons(): Response<LessonsResponse>

    @GET("lesson/{lessonId}/")
    suspend fun getLessonDetails(lessonId: Int): Response<LessonResponse>
}