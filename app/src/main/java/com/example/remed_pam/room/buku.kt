package com.example.remed_pam.room

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "buku",
    indices = [Index("kategoriId")]
)
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val judul: String,
    val penulis: String,
    val tahun: Int,

    val kategoriId: Int?,

    // status copy / agregat
    val statusPinjam: Boolean = false,

    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
