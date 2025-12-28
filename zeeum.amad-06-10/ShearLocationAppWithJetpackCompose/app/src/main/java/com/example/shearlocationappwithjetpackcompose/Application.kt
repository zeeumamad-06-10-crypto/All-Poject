package com.example.shearlocationappwithjetpackcompose


import android.Manifest
import android.app.Activity
import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AddressComponent
import com.google.android.libraries.places.api.model.AddressComponents
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.model.TypeFilter
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.google.maps.android.SphericalUtil
import com.google.maps.android.compose.*
import kotlinx.coroutines.launch
import java.util.*

// Main Composable for the Address Autocomplete Screen
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun AutocompleteAddressScreen() {
    val context = LocalContext.current
    val placesClient = remember { Places.createClient(context) }

    // State for address fields
    var address1 by remember { mutableStateOf("") }
    var address2 by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var state by remember { mutableStateOf("") }
    var postalCode by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var selectedLatLng by remember { mutableStateOf<LatLng?>(null) }
    var showMapPanel by remember { mutableStateOf(false) }
    var checkProximity by remember { mutableStateOf(false) }

    // Constants
    val TAG = "ADDRESS_AUTOCOMPLETE_COMPOSE"
    val acceptedProximity = 150.0 // meters

    // Launcher for Places Autocomplete Intent
    val startAutocompleteLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                val place = Autocomplete.getPlaceFromIntent(intent)
                Log.d(TAG, "Place: ${place.addressComponents}")
                fillInAddress(place) { a1, a2_val, c, s, p, co ->
                    address1 = a1
                    address2 = a2_val // address2 is typically manually entered, but if you had it...
                    city = c
                    state = s
                    postalCode = p
                    country = co
                    selectedLatLng = place.latLng
                    showMapPanel = true
                }
            }
        } else if (result.resultCode == Activity.RESULT_CANCELED) {
            Log.i(TAG, "User canceled autocomplete")
        }
    }

    // Function to launch Autocomplete
    val launchAutocomplete = {
        val fields = listOf(Place.Field.ADDRESS_COMPONENTS, Place.Field.LAT_LNG, Place.Field.VIEWPORT)
        val intent = Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, fields)
            .setCountries(listOf("US"))
            .setTypesFilter(listOf(TypeFilter.ADDRESS.toString().lowercase(Locale.getDefault())))
            .build(context)
        startAutocompleteLauncher.launch(intent)
    }

    // Location Permission State and Launcher
    val locationPermissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    val coroutineScope = rememberCoroutineScope()

    // Function to get device location and compare
    val getAndCompareLocations: () -> Unit = {
        coroutineScope.launch {
            if (locationPermissionState.status.isGranted) {
                val fusedLocationClient: FusedLocationProviderClient =
                    LocationServices.getFusedLocationProviderClient(context)
                try {
                    fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                        if (location != null && selectedLatLng != null) {
                            val deviceLatLng = LatLng(location.latitude, location.longitude)
                            val distance = SphericalUtil.computeDistanceBetween(deviceLatLng, selectedLatLng!!)

                            if (distance <= acceptedProximity) {
                                Toast.makeText(context, "Location matched! Distance: ${distance.toInt()}m", Toast.LENGTH_SHORT).show()
                                Log.d(TAG, "Location matched! Distance: ${distance.toInt()}m")
                            } else {
                                Toast.makeText(context, "Location NOT matched. Distance: ${distance.toInt()}m", Toast.LENGTH_SHORT).show()
                                Log.d(TAG, "Location NOT matched. Distance: ${distance.toInt()}m")
                            }
                        } else {
                            Toast.makeText(context, "Could not get device location or selected address.", Toast.LENGTH_SHORT).show()
                        }
                    }
                } catch (e: SecurityException) {
                    Log.e(TAG, "Location permission not granted.", e)
                    Toast.makeText(context, "Location permission not granted.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Location permission not granted.", Toast.LENGTH_SHORT).show()
                Log.d(TAG, "Location permission not granted.")
            }
        }
    }

    // UI Layout
    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Address Autocomplete Form", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = address1,
            onValueChange = { address1 = it },
            label = { Text("Address Line 1") },
            readOnly = true, // Make it read-only as it's filled by autocomplete
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { launchAutocomplete() }) {
                    Icon(Icons.Default.Search, contentDescription = "Search Address")
                }
            }
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = address2,
            onValueChange = { address2 = it },
            label = { Text("Address Line 2 (Apt, Suite, etc.)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("City") },
                readOnly = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            OutlinedTextField(
                value = state,
                onValueChange = { state = it },
                label = { Text("State") },
                readOnly = true,
                modifier = Modifier.weight(0.5f)
            )
        }
        Spacer(Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedTextField(
                value = postalCode,
                onValueChange = { postalCode = it },
                label = { Text("Postal Code") },
                readOnly = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            OutlinedTextField(
                value = country,
                onValueChange = { country = it },
                label = { Text("Country") },
                readOnly = true,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checkProximity,
                onCheckedChange = { checkProximity = it }
            )
            Text("Check proximity to current location")
        }
        Spacer(Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            Button(onClick = {
                // Save logic
                if (checkProximity) {
                    if (locationPermissionState.status.isGranted) {
                        getAndCompareLocations()
                    } else {
                        locationPermissionState.launchPermissionRequest()
                    }
                } else {
                    Toast.makeText(context, "Address saved (proximity check skipped).", Toast.LENGTH_SHORT).show()
                }
                Log.d(TAG, "Save button clicked")
            }) {
                Text("Save")
            }

            Button(onClick = {
                address1 = ""
                address2 = ""
                city = ""
                state = ""
                postalCode = ""
                country = ""
                selectedLatLng = null
                showMapPanel = false
                Log.d(TAG, "Form cleared")
            }) {
                Text("Clear")
            }
        }
        Spacer(Modifier.height(16.dp))

        // Map Panel
        if (showMapPanel && selectedLatLng != null) {
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(selectedLatLng!!, 15f)
            }
            GoogleMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(zoomControlsEnabled = false, mapToolbarEnabled = false)
            ) {
                Marker(state = MarkerState(position = selectedLatLng!!))
            }
        }
    }
}

// Helper function to fill address fields (similar logic to Java version)
private fun fillInAddress(
    place: Place,
    updateFields: (String, String, String, String, String, String) -> Unit
) {
    val components: AddressComponents? = place.addressComponents
    val address1Builder = StringBuilder()
    val postcodeBuilder = StringBuilder()

    var city = ""
    var state = ""
    var country = ""

    if (components != null) {
        for (component: AddressComponent in components.asList()) {
            val type = component.types[0]
            when (type) {
                "street_number" -> address1Builder.insert(0, component.name)
                "route" -> {
                    if (address1Builder.isNotEmpty()) address1Builder.append(" ")
                    address1Builder.append(component.shortName)
                }
                "postal_code" -> postcodeBuilder.insert(0, component.name)
                "postal_code_suffix" -> postcodeBuilder.append("-").append(component.name)
                "locality" -> city = component.name
                "administrative_area_level_1" -> state = component.shortName ?: ""
                "country" -> country = component.name
            }
        }
    }
    updateFields(
        address1Builder.toString(),
        "", // Address2 is typically user-entered and not from Autocomplete
        city,
        state,
        postcodeBuilder.toString(),
        country
    )
}
