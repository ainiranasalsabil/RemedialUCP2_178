package com.example.remediucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.remediucp2.repository.RepositoryBuku
import com.example.remediucp2.room.Buku

class BukuEntryViewModel(
    private val repositoryBuku: RepositoryBuku
) : ViewModel() {

    var uiStateBuku by mutableStateOf(UIStateBuku())
        private set

    private fun validasiInput(
        detail: DetailBuku = uiStateBuku.detailBuku
    ): Boolean {
        return with(detail) {
            judul.isNotBlank() &&
                    kodeFisik.isNotBlank() &&
                    status.isNotBlank()
        }
    }

    fun updateUiState(detailBuku: DetailBuku) {
        uiStateBuku =
            UIStateBuku(
                detailBuku = detailBuku,
                isEntryValid = validasiInput(detailBuku)
            )
    }

    suspend fun saveBuku() {
        if (validasiInput()) {
            repositoryBuku.insert(uiStateBuku.detailBuku.toBuku())
        }
    }
}

data class UIStateBuku(
    val detailBuku: DetailBuku = DetailBuku(),
    val isEntryValid: Boolean = false
)

data class DetailBuku(
    val idBuku: Int = 0,
    val judul: String = "",
    val kodeFisik: String = "",
    val status: String = "tersedia",
    val kategoriId: Int? = null
)

fun DetailBuku.toBuku(): Buku =
    Buku(
        idBuku = idBuku,
        judul = judul,
        kodeFisik = kodeFisik,
        status = status,
        kategoriId = kategoriId
    )

fun Buku.toDetailBuku(): DetailBuku =
    DetailBuku(
        idBuku = idBuku,
        judul = judul,
        kodeFisik = kodeFisik,
        status = status,
        kategoriId = kategoriId
    )

fun Buku.toUIStateBuku(isEntryValid: Boolean = false): UIStateBuku =
    UIStateBuku(
        detailBuku = this.toDetailBuku(),
        isEntryValid = isEntryValid
    )
