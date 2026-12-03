package com.example.xstich.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val startDate: String,
    val stitchedCount: Int,
    val photoUri: String? = null
)