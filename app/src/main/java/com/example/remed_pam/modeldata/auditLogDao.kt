package com.example.remed_pam.modeldata

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface AuditLogDao {

    @Insert
    suspend fun insert(log: AuditLog)
}
