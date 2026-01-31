package com.example.remed_pam.viewmodel.provider

import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remed_pam.repositori.ContainerApp
import com.example.remed_pam.viewmodel.DetailViewModel
import com.example.remed_pam.viewmodel.EntryViewModel
import com.example.remed_pam.viewmodel.HomeViewModel

object PenyediaViewModel {

    fun homeFactory(container: ContainerApp) =
        viewModelFactory {
            initializer {
                HomeViewModel(container.repo)
            }
        }

    fun entryFactory(container: ContainerApp) =
        viewModelFactory {
            initializer {
                EntryViewModel(container.repo)
            }
        }

    fun detailFactory(container: ContainerApp) =
        viewModelFactory {
            initializer {
                DetailViewModel(container.repo)
            }
        }
}
