package com.example.remed_pam.modeldata

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {

    @Query("SELECT * FROM kategori WHERE deletedAt IS NULL")
    fun getAll(): Flow<List<Kategori>>

    @Query("""
        SELECT * FROM kategori 
        WHERE parentId = :parentId 
        AND deletedAt IS NULL
    """)
    suspend fun getChild(parentId: Int): List<Kategori>

    @Insert
    suspend fun insert(k: Kategori): Long

    @Query("""
        UPDATE kategori 
        SET deletedAt = :time 
        WHERE id = :id
    """)
    suspend fun softDelete(id: Int, time: Long)
}

