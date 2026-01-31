package com.example.remed_pam.modeldata

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "buku_fisik",
    foreignKeys = [
        ForeignKey(
            entity = Buku::class,
            parentColumns = ["id"],
            childColumns = ["bukuId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("bukuId"), Index(value = ["kodeInv"], unique = true)]
)
data class BukuFisik(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val bukuId: Int,
    val kodeInv: String, // ID unik fisik
    val kondisi: String, // "Baik", "Rusak", dll
    val statusPinjam: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
