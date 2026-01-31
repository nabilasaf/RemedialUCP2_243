package com.example.remed_pam.repositori

import androidx.room.Transaction
import com.example.remed_pam.modeldata.AuditLog
import com.example.remed_pam.modeldata.Buku
import com.example.remed_pam.modeldata.BukuFisik
import com.example.remed_pam.modeldata.BukuPengarangCrossRef
import com.example.remed_pam.modeldata.DatabasePerpus
import com.example.remed_pam.modeldata.Pengarang
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class RepositoriPerpus(
    private val db: DatabasePerpus
) {

    private val bukuDao = db.bukuDao()
    private val kategoriDao = db.kategoriDao()
    private val auditDao = db.auditDao()
    private val bukuFisikDao = db.bukuFisikDao()
    private val pengarangDao = db.pengarangDao()

    fun getSemuaBuku() = bukuDao.getAll()

    @Transaction
    suspend fun tambahBukuLengkap(
        judul: String,
        tahun: Int,
        kategoriId: Int?,
        namaPengarangs: List<String>
    ) {
        require(judul.isNotBlank()) { "Judul tidak boleh kosong" }
        require(tahun > 1800) { "Tahun tidak valid" }

        val buku = Buku(
            judul = judul,
            tahun = tahun,
            kategoriId = kategoriId
        )
        val bukuId = bukuDao.insert(buku).toInt()

        namaPengarangs.forEach { nama ->
            val pengarangId = getOrCreatePengarang(nama)
            pengarangDao.insertCrossRef(
                BukuPengarangCrossRef(bukuId = bukuId, pengarangId = pengarangId)
            )
        }

        logAudit("buku", bukuId, "INSERT", null, "judul=$judul")
    }

    private suspend fun getOrCreatePengarang(nama: String): Int {
        val existing = pengarangDao.getByName(nama)
        return existing?.id ?: pengarangDao.insert(Pengarang(nama = nama)).toInt()
    }

    suspend fun getAllSubKategoriIds(root: Int): List<Int> {
        val hasil = mutableListOf<Int>()
        suspend fun loop(id: Int) {
            hasil.add(id)
            kategoriDao.getChild(id).forEach { loop(it.id) }
        }
        loop(root)
        return hasil
    }

    suspend fun searchBukuAggregate(rootKategoriId: Int): List<Buku> {
        val allKatIds = getAllSubKategoriIds(rootKategoriId)
        if (allKatIds.isEmpty()) return emptyList()
        return bukuDao.getByKategoriIds(allKatIds)
    }

    suspend fun validateNoCycle(kategoriId: Int, newParent: Int?) {
        if (newParent == null) return
        val children = getAllSubKategoriIds(kategoriId)
        require(newParent !in children) { "Cyclic reference terdeteksi!" }
    }

    @Transaction
    suspend fun hapusKategoriSafely(kategoriId: Int, mode: String) {
        val allKatIds = getAllSubKategoriIds(kategoriId)
        
        var totalDipinjam = 0
        for (kid in allKatIds) {
            totalDipinjam += bukuFisikDao.countDipinjamByKategori(kid)
        }

        if (totalDipinjam > 0) {
            throw IllegalStateException(
                "GAGAL: Ditemukan buku dengan status 'Dipinjam' dalam hierarki kategori. Operasi dibatalkan."
            )
        }

        val now = System.currentTimeMillis()

        for (kid in allKatIds) {
            if (mode == "hapus_semua") {
                bukuDao.softDeleteByKategori(kid, now)
                bukuFisikDao.softDeleteByKategori(kid, now)
            } else {
                bukuDao.lepasKategori(kid)
            }
            kategoriDao.softDelete(kid, now)
        }

        logAudit("kategori", kategoriId, "SOFT_DELETE_RECURSIVE", "ids=$allKatIds", "mode=$mode")
    }

    private suspend fun logAudit(table: String, id: Int, action: String, old: String?, new: String?) {
        auditDao.insert(
            AuditLog(
                tableName = table,
                recordId = id,
                action = action,
                oldData = old,
                newData = new
            )
        )
    }
    suspend fun getBukuFisikByBukuId(bukuId: Int): List<BukuFisik> {
        return bukuFisikDao.getByBukuId(bukuId)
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


    fun getBukuById(id: Int): Flow<Buku?> {
        return bukuDao.getById(id)
    }

    suspend fun updateBuku(id: Int, judul: String, tahun: Int) {
        val oldBuku = bukuDao.getOne(id) ?: throw IllegalArgumentException("Buku tidak ditemukan")
        val newBuku = oldBuku.copy(
            judul = judul,
            tahun = tahun,
            updatedAt = System.currentTimeMillis()
        )
        bukuDao.update(newBuku)

        auditDao.insert(
            AuditLog(
                tableName = "buku",
                recordId = id,
                action = "UPDATE",
                oldData = "judul=${oldBuku.judul}, tahun=${oldBuku.tahun}",
                newData = "judul=$judul, tahun=$tahun"
            )
        )
    }
}
