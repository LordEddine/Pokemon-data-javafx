package com.maisonneuve.pokemontest;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PokemonApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Charger le fichier FXML
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("pokemon-view.fxml")
        );

        // Créer la scène avec le contenu du FXML
        Scene scene = new Scene(fxmlLoader.load(), 650, 700);

        // Charger le fichier CSS
        scene.getStylesheets().add(
            getClass().getResource("style.css").toExternalForm()
        );

        // Configurer et afficher la fenêtre
        stage.setTitle("Pokédex - Recherche Pokémon");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);  // Lance l'application JavaFX
    }
}