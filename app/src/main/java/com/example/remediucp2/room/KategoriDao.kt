package com.example.remediucp2.room

import androidx.room.*

@Dao
interface KategoriDao {

    @Insert
    suspend fun insert(kategori: Kategori)

    @Delete
    suspend fun delete(kategori: Kategori)

    @Query("""
        WITH RECURSIVE subkategori(id) AS (
            SELECT idKategori FROM tblKategori WHERE idKategori = :parentId
            UNION ALL
            SELECT k.idKategori FROM tblKategori k
            JOIN subkategori s ON k.parentId = s.id
        )
        SELECT id FROM subkategori
    """)
    suspend fun getAllSubKategori(parentId: Int): List<Int>
}
