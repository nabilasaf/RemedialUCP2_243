package com.example.remed_pam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remed_pam.repositori.RepositoriPerpus
import kotlinx.coroutines.launch

class EditViewModel(
    private val repo: RepositoriPerpus
) : ViewModel() {

    fun getDetail(id: Int) = repo.getBukuById(id)

    fun updateBuku(id: Int, judul: String, tahun: Int) {
        viewModelScope.launch {
            repo.updateBuku(id, judul, tahun)
        }
    }
}
