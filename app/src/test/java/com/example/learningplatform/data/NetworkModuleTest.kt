package com.example.learningplatform.data

import com.example.learningplatform.data.repositories.AssignmentRepository
import com.example.learningplatform.data.repositories.AuthRepository
import com.example.learningplatform.data.repositories.CourseRepository
import com.example.learningplatform.data.repositories.ModuleRepository
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test

class AuthRepositoryTest {
    private lateinit var authService: AuthService
    private lateinit var authRepository: AuthRepository
    private lateinit var networkModule: NetworkModule

    @Before
    fun setUp() {
        networkModule = NetworkModule()
        authService = networkModule.provideAuthService(
            networkModule.provideRetrofit(networkModule.provideOkHttpClient())
        )
        authRepository = AuthRepository(authService)
    }

    @Test
    fun login() {
        runBlocking {
            val username = "user1"
            val password = "password1"

            val response = authRepository.login(username, password)

            assert(response)
        }
    }

    @Test
    fun loginWithWrongCredentials() {
        runBlocking {
            val username = "user1"
            val password = "password2"

            val response = authRepository.login(username, password)

            assert(!response)
        }
    }
}

class CourseRepositoryTest {
    private lateinit var courseService: CourseService
    private lateinit var courseRepository: CourseRepository
    private lateinit var networkModule: NetworkModule

    @Before
    fun setUp() {
        networkModule = NetworkModule()
        courseService = networkModule.provideCourseService(
            networkModule.provideRetrofit(networkModule.provideOkHttpClient())
        )
        courseRepository = CourseRepository(courseService)
    }

    @Test
    fun fetchCourses() {
        runBlocking {
            val response = courseRepository.fetchCourses()

            assert(response.isNotEmpty()) { "Course list should not be empty" }
        }
    }

    @Test
    fun fetchCourseDetails() {
        runBlocking {
            val courseId = 1
            val response = courseRepository.fetchCourseDetails(courseId)

            val course_id = response.course_ID
            val course_name = response.course_name
            assert(course_id == courseId) { "Course ID should match the requested ID" }
            assert(course_name.isNotEmpty()) { "Course name should not be empty" }
        }
    }
}

class ModuleRepositoryTest {
    private lateinit var moduleService: ModuleService
    private lateinit var moduleRepository: ModuleRepository
    private lateinit var networkModule: NetworkModule

    @Before
    fun setUp() {
        networkModule = NetworkModule()
        moduleService = networkModule.provideModuleService(
            networkModule.provideRetrofit(networkModule.provideOkHttpClient())
        )
        moduleRepository = ModuleRepository(moduleService)
    }

    @Test
    fun fetchModules() {
        runBlocking {
            val response = moduleRepository.fetchModules()

            assert(response.isNotEmpty()) { "Module list should not be empty" }
        }
    }

    @Test
    fun fetchModuleDetails() {
        runBlocking {
            val moduleId = 1
            val response = moduleRepository.fetchModule(moduleId)

            assert(response.module_ID == moduleId) { "Module ID should match the requested ID" }
            assert(response.module_name.isNotEmpty()) { "Module name should not be empty" }
        }
    }
}

class AssignmentRepositoryTest {
    private lateinit var courseService: CourseService
    private lateinit var moduleService: ModuleService
    private lateinit var assignmentRepository: AssignmentRepository
    private lateinit var networkModule: NetworkModule

    @Before
    fun setUp() {
        networkModule = NetworkModule()
        courseService = networkModule.provideCourseService(
            networkModule.provideRetrofit(networkModule.provideOkHttpClient())
        )
        moduleService = networkModule.provideModuleService(
            networkModule.provideRetrofit(networkModule.provideOkHttpClient())
        )
        assignmentRepository = AssignmentRepository(courseService, moduleService)
    }

    @Test
    fun fetchCourseContent() {
        runBlocking {
            val courseId = 1
            val response = assignmentRepository.fetchCourseContent(courseId)

            assert(response.isNotEmpty()) { "Course content should not be empty" }
        }
    }

    @Test
    fun fetchModuleLessons() {
        runBlocking {
            val moduleId = 1
            val response = assignmentRepository.fetchModuleLessons(moduleId)

            assert(response.isNotEmpty()) { "Module lessons should not be empty" }
        }
    }
}