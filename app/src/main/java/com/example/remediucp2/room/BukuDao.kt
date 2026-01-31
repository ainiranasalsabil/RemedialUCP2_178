package com.example.remediucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {

    @Query("SELECT * FROM tblBuku WHERE isDeleted = 0")
    fun getAllBuku(): Flow<List<Buku>>

    @Query("SELECT * FROM tblBuku WHERE idBuku = :id")
    fun getBuku(id: Int): Flow<Buku?>

    @Insert
    suspend fun insert(buku: Buku)

    @Update
    suspend fun update(buku: Buku)

    @Query("UPDATE tblBuku SET isDeleted = 1 WHERE idBuku = :id")
    suspend fun softDelete(id: Int)

    @Query("""
        SELECT COUNT(*) FROM tblBuku 
        WHERE kategoriId = :kategoriId AND status = 'dipinjam'
    """)
    suspend fun countBukuDipinjam(kategoriId: Int): Int
}
