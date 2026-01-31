package com.example.remed_pam.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.remed_pam.view.route.DestinasiEntry
import com.example.remed_pam.viewmodel.EntryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEntry(
    viewModel: EntryViewModel,
    navigateBack: () -> Unit
) {

    var judul by remember { mutableStateOf("") }
    var penulis by remember { mutableStateOf("") }
    var tahun by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            BukuTopAppBar(
                DestinasiEntry.titleRes,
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

            OutlinedTextField(judul, { judul = it }, label = { Text("Judul") })
            OutlinedTextField(penulis, { penulis = it }, label = { Text("Penulis (pisahkan koma)") })
            OutlinedTextField(tahun, { tahun = it }, label = { Text("Tahun") })

            Button(
                onClick = {
                    viewModel.simpanBuku(
                        judul, penulis, tahun, null
                    )
                    navigateBack()
                }
            ) {
                Text("Simpan")
            }
        }
    }
}
