package com.example.remed_pam.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.remed_pam.view.route.DestinasiHome
import com.example.remed_pam.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHome(
    viewModel: HomeViewModel,
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit
) {

    val data by viewModel.daftarBuku.collectAsState()

    Scaffold(
        topBar = {
            BukuTopAppBar(DestinasiHome.titleRes)
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToEntry) {
                Icon(Icons.Default.Add, null)
            }
        }
    ) { pad ->

        LazyColumn(
            modifier = Modifier.padding(pad)
        ) {

            items(data) { buku ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            navigateToDetail(buku.id)
                        }
                ) {

                    Column(Modifier.padding(16.dp)) {
                        Text(buku.judul)
                        Text("Tahun ${buku.tahun}")
                    }
                }
            }
        }
    }
}
