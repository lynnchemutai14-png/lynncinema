package com.lynn.cinemaxx.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.lynn.cinemaxx.models.User
import com.lynn.cinemaxx.navigations.ROUTE_HOME
import com.lynn.cinemaxx.navigations.ROUTE_LOGIN

class AuthViewModel(var navController: NavHostController, var context: Context) {
    var mAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(fullname: String, email: String, password: String) {
        if (fullname.isBlank() || email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please enter all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = mAuth.currentUser?.uid ?: ""
                        val userdata = User(fullname, email, password, userId)
                        val regRef = FirebaseDatabase.getInstance().getReference().child("Users/" + userId)
                        regRef.setValue(userdata).addOnCompleteListener { regTask ->
                            if (regTask.isSuccessful) {
                                Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
                                navController.navigate(ROUTE_LOGIN)
                            } else {
                                Toast.makeText(context, "Registration Failed: " + regTask.exception?.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        Toast.makeText(context, "Signup Failed: " + task.exception?.message, Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please enter all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_HOME)
                } else {
                    Toast.makeText(context, "Login Failed: " + task.exception?.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN)
    }

    fun isloggedin(): Boolean {
        return mAuth.currentUser != null
    }
}
