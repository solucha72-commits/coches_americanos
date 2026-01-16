package com.example.myapplication.model
import com.google.gson.annotations.SerializedName
data class Photo(
    val id: String,
    @SerializedName("download_url")
    val imageUrl: String
)