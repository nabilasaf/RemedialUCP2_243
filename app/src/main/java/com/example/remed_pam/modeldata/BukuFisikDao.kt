package com.example.remed_pam.modeldata

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface BukuFisikDao {
    @Insert
    suspend fun insert(bukuFisik: BukuFisik)

    @Query("SELECT * FROM buku_fisik WHERE bukuId = :bukuId AND deletedAt IS NULL")
    suspend fun getByBukuId(bukuId: Int): List<BukuFisik>

    @Query("SELECT COUNT(*) FROM buku_fisik WHERE bukuId = :bukuId AND statusPinjam = 1 AND deletedAt IS NULL")
    suspend fun countDipinjam(bukuId: Int): Int

    @Query("""
        SELECT COUNT(*) FROM buku_fisik 
        INNER JOIN buku ON buku_fisik.bukuId = buku.id 
        WHERE buku.kategoriId = :kategoriId AND buku_fisik.statusPinjam = 1 AND buku_fisik.deletedAt IS NULL
    """)
    suspend fun countDipinjamByKategori(kategoriId: Int): Int

    @Query("""
        UPDATE buku_fisik SET deletedAt = :timestamp 
        WHERE bukuId IN (SELECT id FROM buku WHERE kategoriId = :kategoriId)
    """)
    suspend fun softDeleteByKategori(kategoriId: Int, timestamp: Long)

    @Query("UPDATE buku_fisik SET deletedAt = :timestamp WHERE id = :id")
    suspend fun softDeleteById(id: Int, timestamp: Long)
}
