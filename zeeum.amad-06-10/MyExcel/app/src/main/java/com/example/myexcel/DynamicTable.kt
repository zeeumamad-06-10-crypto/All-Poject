package com.example.myexcel

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DynamicTableScreen(viewModel: TableViewModel) {
    // Provide initial value to fix collectAsState delegate error
    val tableData by viewModel.tableData.collectAsState(initial = mutableListOf())
    val context = LocalContext.current
    val scrollState = rememberScrollState() // single horizontal scroll for entire table

    Scaffold(
        topBar = { TopAppBar(title = { Text("Dynamic Excel Table") }) },
        content = { padding ->
            Column(modifier = Modifier.padding(padding).fillMaxSize()) {

                // Buttons
                Row(modifier = Modifier.padding(8.dp)) {
                    Button(onClick = { viewModel.addColumn() }) { Text("Add Column") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = { viewModel.addRow() }) { Text("Add Row") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        viewModel.saveToDatabase()   // Save first
                        exportToExcel(tableData, context) // then export Excel
                        Toast.makeText(context, "Excel Exported!", Toast.LENGTH_SHORT).show()
                    }) { Text("Export Excel") }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Table with single horizontal scroll
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .horizontalScroll(scrollState)
                ) {
                    // Header row
                    if (tableData.isNotEmpty()) {
                        Row(modifier = Modifier.background(Color.LightGray)) {
                            tableData[0].keys.forEach { key ->
                                Text(
                                    text = key,
                                    modifier = Modifier
                                        .padding(8.dp)
                                        .widthIn(min = 100.dp) // minimum column width
                                )
                            }
                        }
                    }

                    // Data rows
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(tableData) { row ->
                            Row(modifier = Modifier.padding(4.dp)) {
                                row.values.forEach { value ->
                                    Text(
                                        text = value,
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .widthIn(min = 100.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    )
}
