package com.example.remediucp2.viewmodel

import androidx.lifecycle.ViewModel
import com.example.remediucp2.repository.RepositoryKategori
import com.example.remediucp2.room.Kategori

class KategoriViewModel(
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    suspend fun insertKategori(nama: String, parentId: Int?) {
        repositoryKategori.insert(
            Kategori(
                namaKategori = nama,
                parentId = parentId
            )
        )
    }

    suspend fun deleteKategori(kategori: Kategori) {
        repositoryKategori.deleteKategori(kategori)
    }
}
