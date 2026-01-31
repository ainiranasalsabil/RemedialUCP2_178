package com.example.remediucp2.room

import androidx.room.Entity

@Entity(primaryKeys = ["bukuId", "namaPengarang"])
data class BookAuthor(
    val bukuId: Int,
    val namaPengarang: String
)
