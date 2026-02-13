// ═══════════════════════════════════════════════════════════════
// CLASSE LAUNCHER
// ─────────────────
// Cette classe sert UNIQUEMENT de point d'entrée pour le Fat JAR.
//
// Pourquoi ? JavaFX vérifie si la classe main étend Application.
// Si oui, il exige que les modules JavaFX soient dans le module-path
// (ce qui n'est pas le cas dans un Fat JAR sur le classpath).
//
// En utilisant une classe intermédiaire qui N'ÉTEND PAS Application,
// on contourne cette vérification.
// ═══════════════════════════════════════════════════════════════
package com.maisonneuve.pokemontest;

public class Launcher {

    // Point d'entrée du JAR exécutable
    // Cette méthode ne fait que déléguer à PokemonApp.main()
    public static void main(String[] args) {
        PokemonApp.main(args);   // Lance l'application JavaFX normalement
    }
}