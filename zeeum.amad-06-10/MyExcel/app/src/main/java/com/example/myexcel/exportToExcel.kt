package com.example.myexcel

import android.content.Context
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.File
import java.io.FileOutputStream

fun exportToExcel(tableData: List<Map<String, String>>, context: Context) {
    if (tableData.isEmpty()) return

    val workbook = XSSFWorkbook()
    val sheet = workbook.createSheet("Sheet1")

    // Header
    val headerRow = sheet.createRow(0)
    tableData.first().keys.forEachIndexed { index, key ->
        headerRow.createCell(index).setCellValue(key)
    }

    // Data
    tableData.forEachIndexed { rowIndex, row ->
        val excelRow = sheet.createRow(rowIndex + 1)
        row.values.forEachIndexed { colIndex, value ->
            excelRow.createCell(colIndex).setCellValue(value)
        }
    }

    val file = File(context.getExternalFilesDir(null), "table.xlsx")
    FileOutputStream(file).use { workbook.write(it) }
    workbook.close()
}
