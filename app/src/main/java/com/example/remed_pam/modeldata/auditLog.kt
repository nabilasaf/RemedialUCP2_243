package com.example.remed_pam.modeldata

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_log")
data class AuditLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tableName: String,
    val recordId: Int,
    val action: String,
    val oldData: String?,
    val newData: String?,
    val waktu: Long = System.currentTimeMillis()
)
