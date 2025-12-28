package com.example.zeeumsiraji_10_userprofileregistrationapplication




import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zeeumsiraji_10_userprofileregistrationapplication.Database.UserProfile


@OptIn(ExperimentalMaterial3Api::class)
class ProfileListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val vm: UserProfileViewModel = viewModel()
                ProfileListScreen(vm)
            }
        }
    }
}
@Composable
fun ProfileListScreen(vm: UserProfileViewModel) {
    val profiles = vm.allProfiles.observeAsState(listOf())
    val count = vm.profileCount.observeAsState(0)
    val context = LocalContext.current // ✅ Move context here

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Use the already retrieved context
                context.startActivity(Intent(context, AddProfileActivity::class.java))
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add Profile")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(8.dp)
        ) {
            Text("Total Profiles: ${count.value}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn {
                items(profiles.value) { profile ->
                    ProfileRow(profile, vm)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun ProfileRow(profile: UserProfile, vm: UserProfileViewModel) {
    val context = LocalContext.current // ✅ Composable scope

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(profile.name, style = MaterialTheme.typography.titleMedium)
                Text(profile.email)
            }
            Row {
                // Edit button
                Button(onClick = {
                    val intent = Intent(context, SingleProfileActivity::class.java)
                    intent.putExtra("profileId", profile.id)
                    context.startActivity(intent)
                }) {
                    Text("Edit")
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Delete button
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    onClick = { vm.delete(profile) }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.onError)
                }
            }
        }
    }
}




