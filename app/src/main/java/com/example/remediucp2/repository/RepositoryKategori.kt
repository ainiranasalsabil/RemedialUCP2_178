package com.example.remediucp2.repository

import com.example.remediucp2.room.Kategori
import com.example.remediucp2.room.KategoriDao

interface RepositoryKategori {

    suspend fun insert(kategori: Kategori)
    suspend fun deleteKategori(kategori: Kategori)
    suspend fun getSubKategori(parentId: Int): List<Int>
}

class OfflineRepositoryKategori(
    private val kategoriDao: KategoriDao
) : RepositoryKategori {

    override suspend fun insert(kategori: Kategori) =
        kategoriDao.insert(kategori)

    override suspend fun deleteKategori(kategori: Kategori) =
        kategoriDao.delete(kategori)

    override suspend fun getSubKategori(parentId: Int): List<Int> =
        kategoriDao.getAllSubKategori(parentId)
}
