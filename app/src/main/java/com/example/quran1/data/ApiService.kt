package com.example.quran1.data

import retrofit2.http.GET
import retrofit2.http.Headers

interface ApiService {
    @Headers("Accept: application/json")
    @GET("api/surahs")
    suspend fun getSurahs(): SurahResponse
}
