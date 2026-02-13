package com.maisonneuve.pokemontest;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PokemonController {

    // ═══════════════════════════════════════════════════════════
    // Éléments FXML injectés automatiquement
    // ═══════════════════════════════════════════════════════════
    @FXML private TextField searchField;
    @FXML private ListView<String> suggestionList;
    @FXML private VBox detailsBox;
    @FXML private ImageView pokemonImage;
    @FXML private Label pokemonName;
    @FXML private Label pokemonId;
    @FXML private HBox typeBadgeContainer;
    @FXML private Label pokemonHeight;
    @FXML private Label pokemonWeight;
    @FXML private Label statusLabel;

    // Stats
    @FXML private ProgressBar hpBar;
    @FXML private ProgressBar attackBar;
    @FXML private ProgressBar defenseBar;
    @FXML private ProgressBar speedBar;
    @FXML private Label hpLabel;
    @FXML private Label attackLabel;
    @FXML private Label defenseLabel;
    @FXML private Label speedLabel;

    // ═══════════════════════════════════════════════════════════
    // Variables internes
    // ═══════════════════════════════════════════════════════════
    private final ApiService apiService = new ApiService();
    private List<String> allPokemonNames = new ArrayList<>();

    // ═══════════════════════════════════════════════════════════
    // initialize() — Appelée automatiquement après le chargement FXML
    // ═══════════════════════════════════════════════════════════
    @FXML
    public void initialize() {
        // 1️⃣ Charger tous les noms de Pokémon au démarrage
        loadAllPokemonNames();

        // 2️⃣ Écouter les changements dans le champ de recherche
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            onSearchTextChanged(newValue);
        });

        // 3️⃣ Écouter la sélection dans la liste de suggestions
        suggestionList.setOnMouseClicked(event -> {
            String selected = suggestionList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                searchField.setText(selected);
                suggestionList.setVisible(false);
                suggestionList.setManaged(false);
                loadPokemonDetails(selected);
            }
        });
    }

    // ═══════════════════════════════════════════════════════════
    // Charger TOUS les noms de Pokémon (pour l'autocomplétion)
    // On charge les 1000+ Pokémon existants
    // ═══════════════════════════════════════════════════════════
    private void loadAllPokemonNames() {
        // Exécuter dans un thread séparé pour ne pas bloquer l'interface
        new Thread(() -> {
            try {
                String url = "https://pokeapi.co/api/v2/pokemon?limit=1300";
                String response = apiService.get(url);

                JSONObject root = new JSONObject(response);
                JSONArray results = root.getJSONArray("results");

                List<String> names = new ArrayList<>();
                for (int i = 0; i < results.length(); i++) {
                    names.add(results.getJSONObject(i).getString("name"));
                }

                // Mettre à jour sur le thread JavaFX
                Platform.runLater(() -> {
                    allPokemonNames = names;
                    statusLabel.setText("✅ " + names.size() + " Pokémon chargés !");
                });

            } catch (Exception e) {
                Platform.runLater(() ->
                        statusLabel.setText("❌ Erreur de chargement : " + e.getMessage())
                );
            }
        }).start();
    }

    // ═══════════════════════════════════════════════════════════
    // Filtrer les suggestions quand l'utilisateur tape
    // ═══════════════════════════════════════════════════════════
    private void onSearchTextChanged(String text) {
        if (text == null || text.isEmpty()) {
            suggestionList.setVisible(false);
            suggestionList.setManaged(false);
            return;
        }

        // Filtrer les noms qui COMMENCENT par le texte saisi
        String lowerText = text.toLowerCase();
        List<String> filtered = allPokemonNames.stream()
                .filter(name -> name.startsWith(lowerText))
                .limit(10)  // Limiter à 10 suggestions
                .toList();

        if (filtered.isEmpty()) {
            suggestionList.setVisible(false);
            suggestionList.setManaged(false);
        } else {
            ObservableList<String> items = FXCollections.observableArrayList(filtered);
            suggestionList.setItems(items);
            suggestionList.setVisible(true);
            suggestionList.setManaged(true);
        }
    }

    // ═══════════════════════════════════════════════════════════
    // Charger les détails d'un Pokémon sélectionné
    // ═══════════════════════════════════════════════════════════
    private void loadPokemonDetails(String name) {
        statusLabel.setText("⏳ Chargement de " + name + "...");

        new Thread(() -> {
            try {
                String url = "https://pokeapi.co/api/v2/pokemon/" + name.toLowerCase();
                String response = apiService.get(url);

                JSONObject json = new JSONObject(response);

                // ── Extraire les données ──
                int id = json.getInt("id");
                String pokeName = json.getString("name");

                // Image (sprite officiel)
                String imageUrl = json.getJSONObject("sprites")
                        .getJSONObject("other")
                        .getJSONObject("official-artwork")
                        .getString("front_default");

                // Types
                JSONArray typesArray = json.getJSONArray("types");
                List<String> types = new ArrayList<>();
                for (int i = 0; i < typesArray.length(); i++) {
                    types.add(typesArray.getJSONObject(i)
                            .getJSONObject("type")
                            .getString("name"));
                }

                // Stats
                JSONArray statsArray = json.getJSONArray("stats");
                int hp      = statsArray.getJSONObject(0).getInt("base_stat");
                int attack  = statsArray.getJSONObject(1).getInt("base_stat");
                int defense = statsArray.getJSONObject(2).getInt("base_stat");
                int speed   = statsArray.getJSONObject(5).getInt("base_stat");

                // Taille et Poids
                double height = json.getInt("height") / 10.0; // décimètres → mètres
                double weight = json.getInt("weight") / 10.0; // hectogrammes → kg

                // Créer l'objet Pokemon
                Pokemon pokemon = new Pokemon(id, pokeName, imageUrl, types,
                        hp, attack, defense, speed, weight, height);

                // ── Mettre à jour l'interface sur le thread JavaFX ──
                Platform.runLater(() -> displayPokemon(pokemon));

            } catch (Exception e) {
                Platform.runLater(() ->
                        statusLabel.setText("❌ Pokémon introuvable : " + e.getMessage())
                );
            }
        }).start();
    }

    // ═══════════════════════════════════════════════════════════
    // Afficher les données du Pokémon dans l'interface
    // ═══════════════════════════════════════════════════════════
    private void displayPokemon(Pokemon pokemon) {
        // Afficher la section de détails
        detailsBox.setVisible(true);
        detailsBox.setManaged(true);

        // Image
        pokemonImage.setImage(new Image(pokemon.getImageUrl(), true));

        // Textes
        pokemonName.setText(pokemon.getName().substring(0, 1).toUpperCase()
                + pokemon.getName().substring(1));
        pokemonId.setText("#" + String.format("%03d", pokemon.getId()));

        // Badges de types dynamiques
        typeBadgeContainer.getChildren().clear();
        for (String type : pokemon.getTypes()) {
            Label badge = new Label(type.toUpperCase());
            badge.getStyleClass().addAll("type-badge", "type-" + type.toLowerCase());
            typeBadgeContainer.getChildren().add(badge);
        }

        pokemonHeight.setText(pokemon.getHeight() + " m");
        pokemonWeight.setText(pokemon.getWeight() + " kg");

        // Barres de stats (max stat = 255, on normalise entre 0.0 et 1.0)
        hpBar.setProgress(pokemon.getHp() / 255.0);
        attackBar.setProgress(pokemon.getAttack() / 255.0);
        defenseBar.setProgress(pokemon.getDefense() / 255.0);
        speedBar.setProgress(pokemon.getSpeed() / 255.0);

        hpLabel.setText(String.valueOf(pokemon.getHp()));
        attackLabel.setText(String.valueOf(pokemon.getAttack()));
        defenseLabel.setText(String.valueOf(pokemon.getDefense()));
        speedLabel.setText(String.valueOf(pokemon.getSpeed()));

        statusLabel.setText("✅ " + pokemon.getName() + " chargé avec succès !");
    }
}