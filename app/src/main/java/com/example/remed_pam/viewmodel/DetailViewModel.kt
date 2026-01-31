package com.example.remed_pam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remed_pam.repositori.RepositoriPerpus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DetailViewModel(
    private val repo: RepositoriPerpus
) : ViewModel() {

    fun getDetail(id: Int) = repo.getSemuaBukuDetail(id)

    fun getBukuFisik(id: Int): Flow<List<com.example.remed_pam.modeldata.BukuFisik>> = flow {
         emit(repo.getBukuFisikByBukuId(id))
    }

    fun softDeleteBuku(id: Int) {
        viewModelScope.launch {
            repo.softDeleteBuku(id)
        }
    }
}