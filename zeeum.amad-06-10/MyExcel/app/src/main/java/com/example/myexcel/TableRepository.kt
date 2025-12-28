package com.example.myexcel

import com.example.myexcel.data.TableRowDao
import com.example.myexcel.data.TableRowEntity

class TableRepository(private val dao: TableRowDao) {

    suspend fun insertRow(row: TableRowEntity) = dao.insert(row)

    suspend fun getAllRows(): List<TableRowEntity> = dao.getAllRows()
}
