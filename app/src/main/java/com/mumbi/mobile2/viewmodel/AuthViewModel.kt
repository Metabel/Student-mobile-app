package com.mumbi.mobile2.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.mumbi.mobile2.models.User
import com.mumbi.mobile2.navigation.ROUTE_HOME

class AuthViewModel (var navController: NavController,
                     var context: Context)
{
    var mAuth: FirebaseAuth
    init{
        mAuth= FirebaseAuth.getInstance()
    }

fun signup(fullname: String,email: String,pass:String,confirmpassword:String){
    if (email.isBlank()|| pass.isBlank()|| confirmpassword.isBlank()){
        val context = null
        Toast.makeText(
            context, "Please email and password cannot be blank",
            Toast.LENGTH_LONG
        ).show()
        return

}else{
    mAuth.createUserWithEmailAndPassword(email,pass)
        .addOnCompleteListener {
            if(it.isSuccessful){
                val userData=User(email,pass,mAuth.currentUser!!.uid)
            }
        }
}

}
fun login(email: String,pass: String) {
    if (email.isBlank() || pass.isBlank()) {
        Toast.makeText(context, "Please email and password cannot be blank", Toast.LENGTH_LONG)
            .show()
    } else {
        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener() {
            if (it.isSuccessful) {
                Toast.makeText(this.context, "Successfully logged in", Toast.LENGTH_SHORT).show()
                navController.navigate(ROUTE_HOME)
            } else {
                Toast.makeText(this.context, "Error logging in", Toast.LENGTH_SHORT).show()
            }
        }
    }


}
    fun logout(){
    mAuth.signOut()
    Toast.makeText(context, "Logged out successfully", Toast.LENGTH_SHORT).show()
}
    fun isLoggedIn(): Boolean=mAuth.currentUser!=null
}
