package com.gestionu.app.data

data class AuthResult(val success: Boolean, val message: String)

interface AuthRepository {
    suspend fun seConnecter(email: String, motDePasse: String): AuthResult
    suspend fun inscrire(nom: String, prenom: String, email: String, motDePasse: String): AuthResult
}

class LocalAuthRepository : AuthRepository {
    override suspend fun seConnecter(email: String, motDePasse: String) =
        AuthResult(true, "Connexion simulée réussie.")

    override suspend fun inscrire(nom: String, prenom: String, email: String, motDePasse: String) =
        AuthResult(true, "Inscription simulée réussie.")
}
