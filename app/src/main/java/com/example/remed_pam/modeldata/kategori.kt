package com.example.remed_pam.modeldata

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "kategori",
    indices = [Index("parentId")]
)
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val parentId: Int?,
    val deletedAt: Long? = null
)
