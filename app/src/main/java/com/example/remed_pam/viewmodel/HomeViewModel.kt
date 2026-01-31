package com.example.remed_pam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remed_pam.repositori.RepositoriPerpus
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repo: RepositoriPerpus
) : ViewModel() {

    val daftarBuku = repo.getSemuaBuku()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun hapusKategori(id: Int, mode: String) {
        viewModelScope.launch {
            try {
                repo.hapusKategoriSafely(id, mode)
            } catch (e: Exception) {
                println("ERROR: ${e.message}")
            }
        }
    }
}
