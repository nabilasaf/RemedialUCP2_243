package com.example.remed_pam.modeldata

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Buku::class,
        Kategori::class,
        AuditLog::class,
        BukuFisik::class,
        Pengarang::class,
        BukuPengarangCrossRef::class
    ],
    version = 3
)
abstract class DatabasePerpus : RoomDatabase() {

    abstract fun bukuDao(): BukuDao
    abstract fun kategoriDao(): KategoriDao
    abstract fun auditDao(): AuditLogDao
    abstract fun bukuFisikDao(): BukuFisikDao
    abstract fun pengarangDao(): PengarangDao

    companion object {

        @Volatile
        private var INSTANCE: DatabasePerpus? = null

        fun getDatabase(context: Context): DatabasePerpus {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    DatabasePerpus::class.java,
                    "perpus.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

