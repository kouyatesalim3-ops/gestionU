package com.gestionu.app.data

import com.gestionu.app.model.Etudiant
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class EtudiantRepository(
    private val api: EtudiantApi,
    private val gson: Gson = Gson()
) {
    suspend fun rechercher(texte: String): List<Etudiant> {
        val response = api.searchEtudiants(texte)
        val payload = response.takeData()
        val rows = when {
            payload.isJsonArray -> payload.asJsonArray
            payload.isJsonObject -> payload.asJsonObject.getAsJsonArray("data")
                ?: throw IllegalStateException("Format de réponse étudiants invalide")
            else -> throw IllegalStateException("Format de réponse étudiants invalide")
        }
        return rows.map { gson.fromJson(it, Etudiant::class.java) }
    }

    suspend fun obtenir(id: Int): Etudiant {
        val payload = api.getEtudiant(id).takeData()
        if (!payload.isJsonObject) {
            throw IllegalStateException("Format de réponse étudiant invalide")
        }
        return gson.fromJson(payload, Etudiant::class.java)
    }

    private fun JsonElement.takeData(): JsonElement {
        if (isJsonObject) {
            val data = asJsonObject.get("data")
            if (data != null && !data.isJsonNull) return data
        }
        return this
    }
}

object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8000/api/"

    val etudiantRepository: EtudiantRepository by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        EtudiantRepository(retrofit.create(EtudiantApi::class.java))
    }
}
