package com.example.remed_pam.room

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface AuditLogDao {

    @Insert
    suspend fun insert(log: AuditLog)
}
