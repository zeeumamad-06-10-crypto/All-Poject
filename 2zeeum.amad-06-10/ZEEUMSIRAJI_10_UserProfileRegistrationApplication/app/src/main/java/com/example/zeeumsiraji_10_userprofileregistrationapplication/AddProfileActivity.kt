package com.example.zeeumsiraji_10_userprofileregistrationapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zeeumsiraji_10_userprofileregistrationapplication.Database.UserProfile

class AddProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AddProfileScreen()
            }
        }
    }
}

@Composable
fun AddProfileScreen(vm: UserProfileViewModel = viewModel()) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("Date of Birth") })
        OutlinedTextField(value = district, onValueChange = { district = it }, label = { Text("District") })
        OutlinedTextField(value = mobile, onValueChange = { mobile = it }, label = { Text("Mobile") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val profile = UserProfile(
                name = name,
                email = email,
                dateOfBirth = dob,
                district = district,
                mobile = mobile
            )
            vm.insert(profile)
        }) {
            Text("Save Profile")
        }
    }
}

