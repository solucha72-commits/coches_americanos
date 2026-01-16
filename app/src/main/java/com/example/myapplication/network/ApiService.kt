package com.example.myapplication.network

import com.example.myapplication.model.Photo
import com.example.myapplication.model.ProductsResponse
import retrofit2.http.GET

interface ApiService {



    //la url es https://dummyjson.com/products/category/vehicle
    //esto es lo que sigue despues del directorio de la api
    @GET("products/category/vehicle")
    suspend fun getPhotos(): ProductsResponse
}
