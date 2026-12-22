# gestionU

Application Android native de gestion universitaire, développée en Kotlin avec Jetpack Compose et Material 3.

## Fonctionnalités

- Accueil et navigation entre Accueil, Recherche, Connexion et Inscription.
- Recherche et consultation du détail des étudiants via l’API REST Laravel.
- Connexion et inscription simulées localement derrière `AuthRepository`, prêtes à être remplacées par une API.
- Interface MVVM, thème clair/sombre et composants Compose réutilisables.

## Configuration

- Package : `com.gestionu.app`
- SDK minimum : 24
- URL API : `http://10.0.2.2:8000/api/` (serveur Laravel accessible depuis l’émulateur Android)

Démarrer l’API Laravel sur le port 8000, puis lancer la configuration `app` dans Android Studio. L’accès HTTP en clair est activé pour cette URL de développement.
