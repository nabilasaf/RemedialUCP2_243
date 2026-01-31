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
import com.example.remed_pam.view.route.DestinasiEdit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    id: Int,
    viewModel: EditViewModel,
    navigateBack: () -> Unit
) {

    val buku by viewModel.getDetail(id)
        .collectAsState(initial = null)

    buku ?: return

    var judul by remember { mutableStateOf(buku!!.judul) }

    var tahun by remember { mutableStateOf(buku!!.tahun.toString()) }

    Scaffold(
        topBar = {
            AppBar(
                DestinasiEdit.titleRes,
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

            OutlinedTextField(judul, { judul = it })
            OutlinedTextField(judul, { judul = it })
            OutlinedTextField(tahun, { tahun = it })

            Button(
                onClick = {
                    /*
                    viewModel.updateBuku(
                        id, judul, penulis, tahun
                    )
                    */
                    navigateBack()
                }
            ) {
                Text("Update")
            }
        }
    }
}
