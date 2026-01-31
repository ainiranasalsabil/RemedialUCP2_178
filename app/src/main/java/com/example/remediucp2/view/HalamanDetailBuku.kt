package com.example.remediucp2.view.uicontroller

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remediucp2.R
import com.example.remediucp2.view.route.DestinasiDetailBuku
import com.example.remediucp2.viewmodel.BukuDetailViewModel
import com.example.remediucp2.viewmodel.provider.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDetailBuku(
    navigateBack: () -> Unit,
    navigateToEdit: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BukuDetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val uiState = viewModel.uiStateBuku
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            BukuTopAppBar(
                title = stringResource(DestinasiDetailBuku.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navigateToEdit(uiState.detailBuku.idBuku) },
                modifier = Modifier.padding(dimensionResource(R.dimen.padding_large))
            ) {
                Text(stringResource(R.string.update))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Text("${stringResource(R.string.judul1)} ${uiState.detailBuku.judul}")
            Text("${stringResource(R.string.kode1)} ${uiState.detailBuku.kodeFisik}")
            Text("${stringResource(R.string.status1)} ${uiState.detailBuku.status}")

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_large)))

            OutlinedButton(
                onClick = {
                    coroutineScope.launch {
                        viewModel.deleteBuku()
                        navigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.delete))
            }
        }
    }
}
