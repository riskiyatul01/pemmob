package com.example.pemmob1

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Data class untuk merepresentasikan satu item kuliner.
 * Dibuat Parcelable agar bisa dikirim antar Activity.
 * @param name Nama dari makanan/minuman.
 * @param rating Rating dari item tersebut.
 * @param imageResId ID resource drawable untuk gambar item.
 * @param description Deskripsi lengkap dari item.
 * @param price Harga item dalam format String.
 */
@Parcelize
data class CulinaryItem(
    val name: String,
    val rating: Double,
    val imageResId: Int,
    val description: String,
    val price: String
) : Parcelable