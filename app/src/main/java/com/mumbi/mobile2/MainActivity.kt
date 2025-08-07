package com.mumbi.mobile2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mumbi.mobile2.navigation.AppNavHost
import com.mumbi.mobile2.ui.theme.Mobile2Theme
import com.mumbi.mobile2.ui.theme.screens.login.LoginScreen
import com.mumbi.mobile2.ui.theme.screens.register.RegisterScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mobile2Theme {
                AppNavHost()

                }
            }
        }
    }

@Composable
fun demo(){
    Column {
        Text(
            text="welcome to jetpack compose"
        )
        Text(
            text="This is a text field inside a column"
        )
    }
}



@Preview(showBackground = true)
@Composable
fun demoPreview() {
    Mobile2Theme {
        demo()
    }
}