package com.example.remediucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblKategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val idKategori: Int = 0,
    val namaKategori: String,
    val parentId: Int? = null
)
