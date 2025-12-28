package com.example.zeeumsiraji_10_rest01



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class ProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val vm: ProductViewModel = viewModel()
                ProductScreen(vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(vm: ProductViewModel) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { vm.loadProducts() },
                containerColor = androidx.compose.ui.graphics.Color.Black
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reload API",
                    tint = androidx.compose.ui.graphics.Color.White
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (val state = vm.uiState) {

                is ProductUiState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is ProductUiState.Success -> {
                    LazyColumn(
                        Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        items(state.products) { product ->
                            ProductItem(product)
                        }
                    }
                }

                is ProductUiState.Error -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(state.message)
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { vm.loadProducts() },
                                colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Black)
                            ) {
                                Text(
                                    "Retry",
                                    color = androidx.compose.ui.graphics.Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


