package com.example.remediucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblBuku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val idBuku: Int = 0,
    val judul: String,
    val kodeFisik: String,
    val status: String,
    val kategoriId: Int?,
    val isDeleted: Boolean = false
)
