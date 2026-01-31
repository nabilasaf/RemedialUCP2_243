package com.example.remed_pam.view.controlNavigasi

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.remed_pam.view.HalamanDetail
import com.example.remed_pam.view.HalamanEntry
import com.example.remed_pam.view.HalamanEdit
import com.example.remed_pam.view.HalamanHome
import com.example.remed_pam.view.route.DestinasiDetailBuku
import com.example.remed_pam.view.route.DestinasiEdit
import com.example.remed_pam.view.route.DestinasiEntry
import com.example.remed_pam.view.route.DestinasiHome
import com.example.remed_pam.viewmodel.HomeViewModel
import com.example.remed_pam.viewmodel.EntryViewModel
import com.example.remed_pam.viewmodel.DetailViewModel
import com.example.remed_pam.viewmodel.EditViewModel
import com.example.remed_pam.viewmodel.PenyediaViewModel

@Composable
fun PetaNavigasi(nav: NavHostController) {

    NavHost(
        navController = nav,
        startDestination = DestinasiHome.route
    ) {

        composable(DestinasiHome.route) {

            val vm: HomeViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            HalamanHome(
                viewModel = vm,

                navigateToEntry = {
                    nav.navigate(DestinasiEntry.route)
                },

                navigateToDetail = { id ->
                    nav.navigate(
                        DestinasiDetailBuku.createRoute(id)
                    )
                }
            )
        }

        composable(DestinasiEntry.route) {

            val vm: EntryViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            HalamanEntry(
                viewModel = vm,
                navigateBack = { nav.popBackStack() }
            )
        }

        composable(
            DestinasiDetailBuku.routeWithArg,
            arguments = listOf(
                navArgument(DestinasiDetailBuku.ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {

            val id = it.arguments!!
                .getInt(DestinasiDetailBuku.ID_ARG)

            val vm: DetailViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            HalamanDetail(
                id = id,
                viewModel = vm,

                navigateBack = { nav.popBackStack() },

                navigateToEdit = { bukuId ->
                    nav.navigate(
                        DestinasiEdit.createRoute(bukuId)
                    )
                }
            )
        }

        composable(
            DestinasiEdit.routeWithArg,
            arguments = listOf(
                navArgument(DestinasiEdit.ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) {

            val id = it.arguments!!
                .getInt(DestinasiEdit.ID_ARG)

            val vm: EditViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            HalamanEdit(
                id = id,
                viewModel = vm,
                navigateBack = { nav.popBackStack() }
            )
        }
    }
}
