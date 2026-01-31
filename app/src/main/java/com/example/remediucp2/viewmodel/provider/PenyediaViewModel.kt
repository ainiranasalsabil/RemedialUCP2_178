package com.example.remediucp2.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remediucp2.repository.AplikasiPerpustakaan
import com.example.remediucp2.viewmodel.BukuDetailViewModel
import com.example.remediucp2.viewmodel.BukuEditViewModel
import com.example.remediucp2.viewmodel.BukuEntryViewModel
import com.example.remediucp2.viewmodel.HomeViewModel
import com.example.remediucp2.viewmodel.KategoriViewModel

object PenyediaViewModel {

    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(
                aplikasiPerpustakaan().container.repositoryBuku
            )
        }

        initializer {
            BukuEntryViewModel(
                aplikasiPerpustakaan().container.repositoryBuku
            )
        }

        initializer {
            BukuDetailViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repositoryBuku = aplikasiPerpustakaan().container.repositoryBuku
            )
        }

        initializer {
            BukuEditViewModel(
                savedStateHandle = this.createSavedStateHandle(),
                repositoryBuku = aplikasiPerpustakaan().container.repositoryBuku
            )
        }

        initializer {
            KategoriViewModel(
                aplikasiPerpustakaan().container.repositoryKategori
            )
        }
    }
}

fun CreationExtras.aplikasiPerpustakaan(): AplikasiPerpustakaan {
    return this[
        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
    ] as AplikasiPerpustakaan
}
