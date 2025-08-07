package com.mumbi.mobile2.ui.theme

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.mumbi.mobile2.models.Student

class StudentViewModel(var navController: NavHostController, var context: Context) {

    fun uploadStudent(name: String, age: String, course: String, context: Context) {
        val studentId = System.currentTimeMillis().toString()
        val studentRef = FirebaseDatabase.getInstance().getReference("Students/$studentId")

        val currentUser = FirebaseAuth.getInstance().currentUser
        val userId = currentUser?.uid ?: ""

        val studentData =
            Student(name = name, age = age, course = course, id = studentId, userid = userId)

        studentRef.setValue(studentData).addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(context, "Student added successfully", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(context, "Error: ${it.exception?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}