package com.example.remed_pam.modeldata

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pengarang")
data class Pengarang(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val createdAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
