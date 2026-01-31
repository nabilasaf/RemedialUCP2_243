package com.example.remed_pam.modeldata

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

    @Query("""
    SELECT * FROM buku 
    WHERE id = :id 
    AND deletedAt IS NULL
""")
    fun getById(id: Int): Flow<Buku?>

    @Query("SELECT * FROM buku WHERE id = :id")
    suspend fun getOne(id: Int): Buku?

    @Query("""
        SELECT * FROM buku 
        WHERE kategoriId IN (:kategoriIds) 
        AND deletedAt IS NULL
    """)
    suspend fun getByKategoriIds(kategoriIds: List<Int>): List<Buku>
}
