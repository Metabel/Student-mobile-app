package com.mumbi.mobile2.ui.theme.screens.students

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.text.input.ImeAction
import com.mumbi.mobile2.ui.theme.StudentViewModel


import java.nio.file.WatchEvent


@Composable
fun AddStudentScreen(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var name by remember { mutableStateOf("") }
        var age by remember { mutableStateOf("") }
        var course by remember { mutableStateOf("") }
        val context= LocalContext.current
        val studentviewmodel= StudentViewModel(navController,context)

        Text(text = "Add student",
            color = Color.Magenta,
            fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = name,
            onValueChange = {name=it},
            label={Text("Enter Student name")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = age,
            onValueChange = {age=it},
            label={Text("Enter Student age")},
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions= KeyboardOptions(keyboardType= KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = course,
            onValueChange = {course=it},
            label={Text("Enter course")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            studentviewmodel.uploadStudent(
                name=name,
                age=age,
                course=course
            )
            name=""
            age=""
            course=""
        },
            modifier = Modifier.fillMaxSize())
        {

        }
    }

}
@Preview(showBackground = true)
@Composable
fun addstudentpreview(){
    AddStudentScreen(rememberNavController())
}
