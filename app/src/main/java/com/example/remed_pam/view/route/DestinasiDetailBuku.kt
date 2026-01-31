package com.example.remed_pam.view.route

import com.example.remed_pam.R

object DestinasiDetailBuku : DestinasiNavigasi {

    override val route = "detail_buku"
    override val titleRes = R.string.detail_buku

    const val ID_ARG = "idBuku"

    val routeWithArg = "$route/{$ID_ARG}"

    fun createRoute(id: Int) = "$route/$id"
}

