package com.example.myexcel.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TableRowDao {
    @Insert
    suspend fun insert(row: TableRowEntity)

    @Query("SELECT * FROM table_rows")
    suspend fun getAllRows(): List<TableRowEntity>
}
