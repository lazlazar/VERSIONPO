package com.example.xstich.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "projects")
data class ProjectEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(defaultValue = "''")
    val userId: String,

    val name: String,
    val startDate: String,
    val stitchedCount: Int,
    val photoUri: String? = null
)