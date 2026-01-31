package com.example.remed_pam.repositori

import android.content.Context
import com.example.remed_pam.modeldata.DatabasePerpus

interface ContainerApp {
    val repo: RepositoriPerpus
}

class ContainerData(context: Context) : ContainerApp {

    private val db = DatabasePerpus.getDatabase(context)

    override val repo =
        RepositoriPerpus(db)
}
