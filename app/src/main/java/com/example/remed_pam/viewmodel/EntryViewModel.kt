package com.example.remed_pam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remed_pam.repositori.RepositoriPerpus
import com.example.remed_pam.modeldata.Buku
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EntryViewModel(
    private val repo: RepositoriPerpus
) : ViewModel() {

    fun simpanBuku(
        judul: String,
        penulis: String,
        tahun: String,
        kategoriId: Int?
    ) {

        require(judul.isNotBlank())
        val th = tahun.toIntOrNull()
            ?: throw IllegalArgumentException("Tahun harus angka")

        viewModelScope.launch(Dispatchers.IO) {
            repo.tambahBukuLengkap(
                judul = judul,
                tahun = th,
                kategoriId = kategoriId,
                namaPengarangs = penulis.split(",").map { it.trim() }
            )
        }
    }
}
