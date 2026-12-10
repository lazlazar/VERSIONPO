package com.example.xstich.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {

    @Insert
    suspend fun insertProject(project: ProjectEntity)

    @Query("SELECT * FROM projects WHERE userId = :userId ORDER BY id DESC")
    fun getAllProjects(userId: String): Flow<List<ProjectEntity>>

    @Update
    suspend fun updateProject(project: ProjectEntity)

    @Query("DELETE FROM projects WHERE id = :projectId AND userId = :userId")
    suspend fun deleteProject(projectId: Int, userId: String)
}