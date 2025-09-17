package com.example.paging3demo.data.remote

import com.example.paging3demo.model.UnsplashedImage
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Query

interface UnsplashApi {

    @GET("/photos")
    suspend fun getAllImages(
        @Header("Authorization") auth : String,
        @Query("page") page : Int,
        @Query("per_page") per_page : Int
    ) : List<UnsplashedImage>



    @GET("search/photos")
    suspend fun searchPhotos(
        @Header("Authorization") auth : String,
        @Query("page") page : Int,
        @Query("per_page") per_page : Int
    )
}