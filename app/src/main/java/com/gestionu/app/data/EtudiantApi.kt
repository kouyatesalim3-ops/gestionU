package com.gestionu.app.data

import com.google.gson.JsonElement
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface EtudiantApi {
    @GET("etudiants")
    suspend fun searchEtudiants(@Query("search") search: String): JsonElement

    @GET("etudiants/{id}")
    suspend fun getEtudiant(@Path("id") id: Int): JsonElement
}
