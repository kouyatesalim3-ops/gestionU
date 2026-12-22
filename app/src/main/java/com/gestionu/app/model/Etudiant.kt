package com.gestionu.app.model

import com.google.gson.annotations.SerializedName

data class Filiere(
    val id: Int? = null,
    val code: String? = null,
    val nom: String? = null
)

data class Etudiant(
    val id: Int,
    val matricule: String? = null,
    val nom: String? = null,
    val prenom: String? = null,
    val email: String? = null,
    val telephone: String? = null,
    @SerializedName("date_naissance")
    val dateNaissance: String? = null,
    val filiere: Filiere? = null
)
