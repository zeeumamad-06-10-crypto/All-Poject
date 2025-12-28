package com.example.zeeumsiraji_10_userprofileregistrationapplication




import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zeeumsiraji_10_userprofileregistrationapplication.UserProfileViewModel

class SingleProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val profileId = intent.getIntExtra("profileId", 0)
        setContent {
            MaterialTheme {
                SingleProfileScreen(profileId)
            }
        }
    }
}


@Composable
fun SingleProfileScreen(profileId: Int, vm: UserProfileViewModel = viewModel()) {
    val profile by vm.getProfileById(profileId).observeAsState()

    profile?.let { user ->
        var name by remember { mutableStateOf(user.name) }
        var email by remember { mutableStateOf(user.email) }
        var dob by remember { mutableStateOf(user.dateOfBirth) }
        var district by remember { mutableStateOf(user.district) }
        var mobile by remember { mutableStateOf(user.mobile) }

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
            Row {
                Button(onClick = {
                    vm.update(user.copy(name = name, email = email, dateOfBirth = dob, district = district, mobile = mobile))
                }) {
                    Text("Update")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    onClick = { vm.delete(user) }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.onError)
                }
            }
        }
    }
}
