package com.example.zeeumsiraji_10_userprofileregistrationapplication




import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

import androidx.lifecycle.viewmodel.compose.viewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent provides a Composable context
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val context = LocalContext.current          // ✅ OK
    val viewModel: UserProfileViewModel = viewModel() // ✅ OK

    WelcomeScreen(context, viewModel)
}

@Composable
fun WelcomeScreen(context: android.content.Context, viewModel: UserProfileViewModel) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = {
            // Use context to start activity
            context.startActivity(
                Intent(context, ProfileListActivity::class.java)
            )
        }) {
            Text("Profile List")
        }
    }
}












