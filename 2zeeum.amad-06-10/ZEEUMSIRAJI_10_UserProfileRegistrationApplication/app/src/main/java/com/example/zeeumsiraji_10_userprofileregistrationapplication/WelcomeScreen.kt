package com.example.zeeumsiraji_10_userprofileregistrationapplication

import android.content.Intent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext


@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current // ✅ Access context here

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = {
            // Use the context inside lambda
            context.startActivity(Intent(context, ProfileListActivity::class.java))
        }) {
            Text("Profile List")
        }
    }
}
