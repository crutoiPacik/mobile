package com.example.mobileapp.ui.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mobileapp.data.model.Course
import com.example.mobileapp.data.model.EducationCenter
import com.example.mobileapp.data.model.EducationCenterRepository
import com.example.mobileapp.ui.screens.CoursesScreen
import com.example.mobileapp.ui.screens.EducationCenterScreen
import com.example.mobileapp.ui.screens.HomeScreen
import com.example.mobileapp.ui.screens.LoginScreen
import com.example.mobileapp.ui.screens.RegistrationScreen
import com.example.mobileapp.ui.screens.SplashScreen
import com.example.mobileapp.ui.screens.TestScreen
import com.example.mobileapp.utils.MapUtils
import kotlinx.coroutines.delay

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen()
            
            // Автоматический переход на экран входа через 3 секунды
            LaunchedEffect(Unit) {
                delay(3000)
                navController.navigate("login") {
                    popUpTo("splash") { inclusive = true }
                }
            }
        }
        
        composable("login") {
            LoginScreen(
                onLoginClick = {
                    navController.navigate("courses") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onRegistrationClick = {
                    navController.navigate("registration")
                }
            )
        }
        
        composable("registration") {
            RegistrationScreen(
                onRegistrationClick = {
                    navController.navigate("courses") {
                        popUpTo("registration") { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("courses") {
            CoursesScreen(
                onCourseClick = { course ->
                    navController.navigate("test/${course.id}")
                },
                onMapClick = {
                    // Открываем карту с образовательными центрами
                    MapUtils.openYandexMapsWithEducationCenters(context)
                    // Показываем первый центр как пример
                    val firstCenter = EducationCenterRepository.getAllCenters().first()
                    navController.navigate("education_center/${firstCenter.id}")
                }
            )
        }
        
        composable("education_center/{centerId}") { backStackEntry ->
            val centerId = backStackEntry.arguments?.getString("centerId")?.toIntOrNull() ?: 1
            val center = EducationCenterRepository.getCenterById(centerId) 
                ?: EducationCenterRepository.getAllCenters().first()
            
            EducationCenterScreen(
                center = center,
                onBackClick = {
                    navController.popBackStack()
                },
                onCallClick = { phone ->
                    MapUtils.makePhoneCall(context, phone)
                },
                onEmailClick = { email ->
                    MapUtils.sendEmail(context, email)
                },
                onWebsiteClick = { website ->
                    MapUtils.openWebsite(context, website)
                }
            )
        }
        
        composable("test/{courseId}") { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId")?.toIntOrNull() ?: 1
            val course = com.example.mobileapp.data.model.CourseRepository.getAllCourses()
                .find { it.id == courseId } ?: com.example.mobileapp.data.model.CourseRepository.getAllCourses().first()
            
            TestScreen(
                course = course,
                onBackClick = {
                    navController.popBackStack()
                },
                onTestComplete = {
                    navController.navigate("courses") {
                        popUpTo("courses") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen()
        }
    }
}
