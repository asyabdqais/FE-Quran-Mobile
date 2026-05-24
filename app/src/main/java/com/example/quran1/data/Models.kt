package com.example.quran1.data

import com.google.gson.annotations.SerializedName

data class Surah(
    val id: Int,
    val name: String,
    @SerializedName("name_id") val nameId: String,
    @SerializedName("number_of_verses") val numberOfVerses: Int,
    @SerializedName("revelation_type") val revelationType: String
)

data class SurahResponse(
    val data: List<Surah>
)
