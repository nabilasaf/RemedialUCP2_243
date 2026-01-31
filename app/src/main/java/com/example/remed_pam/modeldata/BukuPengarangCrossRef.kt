package com.example.remed_pam.modeldata

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "buku_pengarang_cross_ref",
    primaryKeys = ["bukuId", "pengarangId"],
    indices = [Index("pengarangId")]
)
data class BukuPengarangCrossRef(
    val bukuId: Int,
    val pengarangId: Int
)
