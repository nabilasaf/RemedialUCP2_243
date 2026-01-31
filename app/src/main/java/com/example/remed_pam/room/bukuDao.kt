package com.example.remed_pam.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {

    @Query("SELECT * FROM buku WHERE deletedAt IS NULL")
    fun getAll(): Flow<List<Buku>>

    @Insert
    suspend fun insert(buku: Buku): Long

    @Update
    suspend fun update(buku: Buku)

    @Query("""
        SELECT COUNT(*) FROM buku 
        WHERE kategoriId = :katId 
        AND statusPinjam = 1
        AND deletedAt IS NULL
    """)
    suspend fun countDipinjamDiKategori(katId: Int): Int

    @Query("""
        UPDATE buku 
        SET deletedAt = :time 
        WHERE kategoriId = :katId
    """)
    suspend fun softDeleteByKategori(katId: Int, time: Long)

    @Query("""
        UPDATE buku 
        SET kategoriId = NULL 
        WHERE kategoriId = :katId
    """)
    suspend fun lepasKategori(katId: Int)
    @Query("""
        UPDATE buku 
        SET deletedAt = :time 
        WHERE id = :id
    """)
    suspend fun softDeleteById(id: Int, time: Long)
}
