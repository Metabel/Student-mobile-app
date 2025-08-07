package com.mumbi.mobile2.ui.theme.screens.splash

import com.mumbi.mobile2.R
import androidx.compose.ui.unit.sp
import android.window.SplashScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.mumbi.mobile2.navigation.ROUTE_LOGIN
import com.mumbi.mobile2.navigation.ROUTE_SPLASH
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController)
{
    LaunchedEffect(true) {
        delay(2000)
        navController.navigate(ROUTE_LOGIN){
            popUpTo ( ROUTE_SPLASH ){inclusive =true}
        }
       // val popUpTo = Unit

}
    Box (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Magenta),
        contentAlignment = Alignment.Center
    ){
        Column (horizontalAlignment = Alignment.CenterHorizontally){
            Image(
                painter = painterResource(id=R.drawable.school),
                contentDescription = "App logo",
                modifier=Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text="Welcome to my app",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color=Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreen(){
    SplashScreen(rememberNavController())
}
