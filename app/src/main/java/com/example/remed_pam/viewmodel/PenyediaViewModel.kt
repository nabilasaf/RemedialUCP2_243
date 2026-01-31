package com.example.remed_pam.viewmodel

import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remed_pam.RemedApplication
import com.example.remed_pam.repositori.ContainerApp
import com.example.remed_pam.viewmodel.DetailViewModel
import com.example.remed_pam.viewmodel.EntryViewModel
import com.example.remed_pam.viewmodel.HomeViewModel

object PenyediaViewModel {

    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(remedApp().repo)
        }
        initializer {
            EntryViewModel(remedApp().repo)
        }
        initializer {
            DetailViewModel(remedApp().repo)
        }
        initializer {
            EditViewModel(remedApp().repo)
        }
    }
}

fun androidx.lifecycle.viewmodel.CreationExtras.remedApp(): ContainerApp =
    (this[androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RemedApplication).container
// Note: ContainerData is not Application. Application likely holds ContainerData.
// Usually: (this[...APPLICATION_KEY] as TheApplication).container
// I need to check how ContainerApp is stored. 
// Step 17 showed ContainerData(context).
// I need to see the Application class.

