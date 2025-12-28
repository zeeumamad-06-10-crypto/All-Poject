package com.example.myexcel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myexcel.data.TableRowEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TableViewModel(private val repository: TableRepository) : ViewModel() {

    private val _tableData = MutableStateFlow(mutableListOf<MutableMap<String, String>>())
    val tableData: StateFlow<MutableList<MutableMap<String, String>>> = _tableData

    fun addColumn() {
        val colName = "Col${_tableData.value.firstOrNull()?.size?.plus(1) ?: 1}"
        _tableData.value.forEach { it[colName] = "" }
        _tableData.value = _tableData.value // notify Compose
    }

    fun addRow() {
        val newRow = mutableMapOf<String, String>()
        val colCount = _tableData.value.firstOrNull()?.size ?: 1
        repeat(colCount) { index -> newRow["Col${index + 1}"] = "" }
        _tableData.value.add(newRow)
        _tableData.value = _tableData.value // notify Compose
    }

    fun saveToDatabase() {
        viewModelScope.launch {
            _tableData.value.forEach { row ->
                repository.insertRow(TableRowEntity(rowData = row))

            }
        }
    }
}

