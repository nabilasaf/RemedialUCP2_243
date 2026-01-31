package com.example.remed_pam.modeldata

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PengarangDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(pengarang: Pengarang): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCrossRef(ref: BukuPengarangCrossRef)

    @Query("SELECT * FROM pengarang WHERE nama = :nama LIMIT 1")
    suspend fun getByName(nama: String): Pengarang?
}
