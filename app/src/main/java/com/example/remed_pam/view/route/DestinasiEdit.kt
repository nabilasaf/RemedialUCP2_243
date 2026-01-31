package com.example.remed_pam.view.route

import com.example.remed_pam.R

object DestinasiEdit : DestinasiNavigasi {

    override val route = "edit_buku"
    override val titleRes = R.string.title_edit_buku

    const val ID_ARG = "idBuku"

    val routeWithArg = "$route/{$ID_ARG}"

    fun createRoute(id: Int) = "$route/$id"
}

