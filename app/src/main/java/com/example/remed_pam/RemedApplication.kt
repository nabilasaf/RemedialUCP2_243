package com.example.remed_pam

import android.app.Application
import com.example.remed_pam.repositori.ContainerApp
import com.example.remed_pam.repositori.ContainerData

class RemedApplication : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerData(this)
    }
}
