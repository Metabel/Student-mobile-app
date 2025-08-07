package com.mumbi.mobile2.ui.theme.screens.homescreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mumbi.mobile2.viewmodel.AuthViewModel
import com.mumbi.mobile2.navigation.ROUTE_ADDSTUDENT
import com.mumbi.mobile2.navigation.ROUTE_HOME

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val navItems = listOf("Home", "Add Students", "Grades", "Notifications")
    val navIcons = listOf(Icons.Default.Home,Icons.Default.Person,Icons.Default.Menu,Icons.Default.Notifications)
    val navRoutes=listOf(ROUTE_HOME, ROUTE_ADDSTUDENT,)
    var selectedIndex by remember { mutableStateOf(0) } // ✅ FIXED
    val context= LocalContext.current
    val authViewModel= AuthViewModel(navController,context)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Homescreen") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Magenta,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "Search icon")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Person, contentDescription = "Person icon")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings icon")
                    }
                    TextButton(onClick =  {
                        authViewModel.logout()
                    }){
                        Text(
                            text="Logout",
                            color=Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(navIcons[index], contentDescription = item) },
                        label = { Text(item) },
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                        navController.navigate(navRoutes[index]){
                            popUpTo(navController.graph.startDestinationId){
                                saveState=true
                            }
                            launchSingleTop=true
                            restoreState=true
                        }

                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HomeCard(
                    title = "Add Students",
                    description = "Click to add a new student",
                    backgroundColor = Color.Magenta,
                    onclick = {}
                )

                HomeCard(
                    title = "View Students",
                    description = "See all students",
                    backgroundColor = Color.DarkGray,
                    onclick = {}
                )

                HomeCard(
                    title = "Update Students",
                    description = "Modify existing student",
                    backgroundColor = Color.Magenta,
                    onclick = {}
                )

                HomeCard(
                    title = "Delete Student",
                    description = "Remove an existing student",
                    backgroundColor = Color.DarkGray,
                    onclick = {}
                )
            }
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    description: String,
    backgroundColor: Color,
    onclick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onclick() },
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = Color.White
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
