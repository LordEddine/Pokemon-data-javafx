package com.maisonneuve.pokemontest;

import java.net.http.HttpClient;
import java.time.Duration;

public class ApiClient {

    // ═══════════════════════════════════════════════════════════
    // Création d'un HttpClient unique (Singleton)
    // On le crée une seule fois et on le réutilise
    // ═══════════════════════════════════════════════════════════

    private static final HttpClient httpClient = HttpClient.newBuilder()
            // Version du protocole HTTP à utiliser
            // HTTP/2 est plus rapide et moderne
            .version(HttpClient.Version.HTTP_2)

            // Délai maximum pour établir la connexion
            // Si le serveur ne répond pas en 10 secondes, on abandonne
            .connectTimeout(Duration.ofSeconds(10))

            // Construit l'objet HttpClient
            .build();

    // Méthode pour récupérer le client
    public static HttpClient getClient() {
        return httpClient;
    }
}