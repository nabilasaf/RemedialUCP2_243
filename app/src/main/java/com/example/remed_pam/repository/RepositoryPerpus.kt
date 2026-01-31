package com.example.remed_pam.repository

import androidx.room.Transaction
import com.example.remed_pam.room.AuditLog
import com.example.remed_pam.room.Buku
import com.example.remed_pam.room.DatabasePerpus

class RepositoriPerpus(
    private val db: DatabasePerpus
) {

    private val bukuDao = db.bukuDao()
    private val kategoriDao = db.kategoriDao()
    private val auditDao = db.auditDao()

    fun getSemuaBuku() = bukuDao.getAll()

    suspend fun tambahBuku(b: Buku) {
        val id = bukuDao.insert(b)

        auditDao.insert(
            AuditLog(
                tableName = "buku",
                recordId = id.toInt(),
                action = "INSERT",
                oldData = null,
                newData = b.toString()
            )
        )
    }
    suspend fun getAllSubKategoriIds(root: Int): List<Int> {
        val hasil = mutableListOf<Int>()

        suspend fun loop(id: Int) {
            hasil.add(id)
            kategoriDao.getChild(id).forEach {
                loop(it.id)
            }
        }

        loop(root)
        return hasil
    }

    suspend fun validateNoCycle(
        kategoriId: Int,
        newParent: Int
    ) {
        val children = getAllSubKategoriIds(kategoriId)
        require(newParent !in children) {
            "Cyclic kategori terdeteksi"
        }
    }


    @Transaction
    suspend fun hapusKategori(
        kategoriId: Int,
        mode: String
    ) {

        val dipinjam = bukuDao.countDipinjamDiKategori(kategoriId)

        if (dipinjam > 0) {
            throw IllegalStateException(
                "Ada buku sedang dipinjam — rollback"
            )
        }

        val now = System.currentTimeMillis()

        if (mode == "hapus_semua") {
            bukuDao.softDeleteByKategori(kategoriId, now)
        } else {
            bukuDao.lepasKategori(kategoriId)
        }

        kategoriDao.softDelete(kategoriId, now)

        auditDao.insert(
            AuditLog(
                tableName = "kategori",
                recordId = kategoriId,
                action = "SOFT_DELETE",
                oldData = "kategoriId=$kategoriId",
                newData = "mode=$mode"
            )
        )

    }
    suspend fun softDeleteBuku(id: Int) {
        val now = System.currentTimeMillis()

        bukuDao.softDeleteById(id, now)

        auditDao.insert(
            AuditLog(
                tableName = "buku",
                recordId = id,
                action = "SOFT_DELETE",
                oldData = "id=$id",
                newData = null
            )
        )
    }


}

