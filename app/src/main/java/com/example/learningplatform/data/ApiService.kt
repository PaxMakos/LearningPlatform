package com.example.learningplatform.data

import com.example.learningplatform.data.dataclasses.*
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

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
    suspend fun getCourseDetails(@Path("courseId") courseId: Int): Response<CourseResponse>

    @GET("course/{courseId}/elements/")
    suspend fun getCourseElements(@Path("courseId") courseId: Int): Response<CourseElementsResponse>
}

interface ModuleService {
    @GET("modules/")
    suspend fun getModules(): Response<ModulesResponse>

    @GET("module/{moduleId}/")
    suspend fun getModuleDetails(@Path("moduleId") moduleId: Int): Response<ModuleResponse>

    @GET("module/{moduleId}/lessons/")
    suspend fun getModuleLessons(@Path("moduleId")moduleId: Int): Response<ModuleLessonsResponse>
}

interface QuizService {
    @GET("quizzes/")
    suspend fun getQuizzes(): Response<QuizzesResponse>

    @GET("quiz/{quizId}/")
    suspend fun getQuizDetails(@Path("quizId") quizId: Int): Response<QuizResponse>

    @GET("quiz/{quizId}/questions/")
    suspend fun getQuizQuestions(@Path("quizId") quizId: Int): Response<QuestionsResponse>
}

interface LessonService {
    @GET("lessons/")
    suspend fun getLessons(): Response<LessonsResponse>

    @GET("lesson/{lessonId}/")
    suspend fun getLessonDetails(@Path("lessonId") lessonId: Int): Response<LessonResponse>
}