package com.example.remed_pam.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.remed_pam.view.route.DestinasiDetailBuku
import com.example.remed_pam.viewmodel.DetailViewModel
import com.example.remed_pam.modeldata.Buku

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDetail(
    id: Int,
    viewModel: DetailViewModel,
    navigateBack: () -> Unit,
    navigateToEdit: (Int) -> Unit
) {

    val buku by viewModel.getDetail(id)
        .collectAsState(initial = null)

    buku ?: return

    val daftarFisik by viewModel.getBukuFisik(id).collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            BukuTopAppBar(
                DestinasiDetailBuku.titleRes,
                true,
                navigateBack
            )
        }
    ) { pad ->

        Column(
            Modifier
                .padding(pad)
                .padding(16.dp)
        ) {

            Text(
                text = buku!!.judul,
                style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
            )
            Text("Tahun: ${buku!!.tahun}")
            
            Text(
                text = "Ketersediaan Fisik:",
                style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp)
            )

            if (daftarFisik.isEmpty()) {
                Text("Belum ada data fisik aset.")
            } else {
                androidx.compose.foundation.lazy.LazyColumn {
                    items(daftarFisik) { fisik ->
                        androidx.compose.material3.Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Column(Modifier.padding(8.dp)) {
                                Text("Kode Inv: ${fisik.kodeInv}")
                                Text("Kondisi: ${fisik.kondisi}")
                                Text(
                                    "Status: ${if (fisik.statusPinjam) "Dipinjam" else "Tersedia"}",
                                    color = if (fisik.statusPinjam) androidx.compose.ui.graphics.Color.Red else androidx.compose.ui.graphics.Color.Green
                                )
                            }
                        }
                    }
                }
            }

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { navigateToEdit(id) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Edit Info Buku")
            }

            Button(
                onClick = {
                    viewModel.softDeleteBuku(id)
                    navigateBack()
                },
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = androidx.compose.material3.MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Hapus Buku (Soft Delete)")
            }
        }
    }
}
