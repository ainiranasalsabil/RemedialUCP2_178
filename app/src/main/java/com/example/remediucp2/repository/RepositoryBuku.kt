package com.example.remediucp2.repository

import com.example.remediucp2.room.Buku
import com.example.remediucp2.room.BukuDao
import kotlinx.coroutines.flow.Flow

interface RepositoryBuku {

    fun getAllBuku(): Flow<List<Buku>>
    fun getBuku(id: Int): Flow<Buku?>
    suspend fun insert(buku: Buku)
    suspend fun update(buku: Buku)
    suspend fun softDelete(buku: Buku)
}

class OfflineRepositoryBuku(
    private val bukuDao: BukuDao
) : RepositoryBuku {

    override fun getAllBuku(): Flow<List<Buku>> =
        bukuDao.getAllBuku()

    override fun getBuku(id: Int): Flow<Buku?> =
        bukuDao.getBuku(id)

    override suspend fun insert(buku: Buku) =
        bukuDao.insert(buku)

    override suspend fun update(buku: Buku) =
        bukuDao.update(buku)

    override suspend fun softDelete(buku: Buku) =
        bukuDao.softDelete(buku.idBuku)
}
