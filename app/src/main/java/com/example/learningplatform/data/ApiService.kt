package com.example.learningplatform.data

import com.example.learningplatform.data.dataclasses.AuthResponse
import com.example.learningplatform.data.dataclasses.CourseElementsResponse
import com.example.learningplatform.data.dataclasses.CourseResponse
import com.example.learningplatform.data.dataclasses.CoursesResponse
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

    @GET("courses/{courseId}/")
    suspend fun getCourseDetails(courseId: Int): Response<CourseResponse>

    @GET("courses/{courseId}/elements/")
    suspend fun getCourseElements(courseId: Int): Response<CourseElementsResponse>
}

