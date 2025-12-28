package com.example.myexcel.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.myexcel.Converters

@Entity(tableName = "table_rows")
@TypeConverters(Converters::class)
data class TableRowEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val rowData: Map<String, String>
)
