package com.mumbi.mobile2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mumbi.mobile2.ui.theme.screens.login.LoginScreen
import com.mumbi.mobile2.ui.theme.screens.register.RegisterScreen
import com.mumbi.mobile2.ui.theme.screens.homescreen.HomeScreen
import com.mumbi.mobile2.ui.theme.screens.splash.SplashScreen
import com.mumbi.mobile2.ui.theme.screens.students.AddStudentScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH // Usually start with Splash
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_REGISTER) { RegisterScreen(navController) }
        composable(ROUTE_LOGIN) { LoginScreen(navController) }
        composable(ROUTE_HOME) { HomeScreen(navController) }
        composable(ROUTE_SPLASH) { SplashScreen(navController) }
        composable(ROUTE_ADDSTUDENT) { AddStudentScreen(navController) }
       // composable(ROUTE_LISTSTUDENT) { SplashScreen(navController) }
    }

}


