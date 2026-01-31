package com.example.remediucp2.repository

import android.app.Application
import android.content.Context
import com.example.remediucp2.room.AppDatabase

interface ContainerApp {
    val repositoryBuku: RepositoryBuku
    val repositoryKategori: RepositoryKategori
}

class ContainerDataApp(private val context: Context) : ContainerApp {

    private val database by lazy {
        AppDatabase.getDatabase(context)
    }

    override val repositoryBuku: RepositoryBuku by lazy {
        OfflineRepositoryBuku(database.bukuDao())
    }

    override val repositoryKategori: RepositoryKategori by lazy {
        OfflineRepositoryKategori(database.kategoriDao())
    }
}

class AplikasiPerpustakaan : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}
