package com.example.remediucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remediucp2.repository.RepositoryBuku
import com.example.remediucp2.view.route.DestinasiDetailBuku
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BukuEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryBuku: RepositoryBuku
) : ViewModel() {

    var uiStateBuku by mutableStateOf(UIStateBuku())
        private set

    private val idBuku: Int =
        checkNotNull(savedStateHandle[DestinasiDetailBuku.itemIdArg])

    init {
        viewModelScope.launch {
            uiStateBuku =
                repositoryBuku.getBuku(idBuku)
                    .filterNotNull()
                    .first()
                    .toUIStateBuku(true)
        }
    }

    fun updateUiState(detailBuku: DetailBuku) {
        uiStateBuku =
            UIStateBuku(
                detailBuku = detailBuku,
                isEntryValid = validasiInput(detailBuku)
            )
    }

    private fun validasiInput(detail: DetailBuku): Boolean {
        return detail.judul.isNotBlank() &&
                detail.kodeFisik.isNotBlank()
    }

    suspend fun updateBuku() {
        if (uiStateBuku.isEntryValid) {
            repositoryBuku.update(uiStateBuku.detailBuku.toBuku())
        }
    }
}
