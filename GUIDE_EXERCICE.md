# 🎮 Guide Complet — Pokédex App avec JavaFX + FXML + CSS

## 📋 Objectif de l'exercice

Créer une application JavaFX moderne avec un **thème sombre** qui permet de :

1. **Rechercher** un Pokémon via une barre de recherche stylisée
2. **Afficher des suggestions** en temps réel pendant la saisie
3. **Afficher les détails** (image HD, badges de types colorés, stats avec barres de progression) du Pokémon sélectionné

L'API utilisée est **PokéAPI** : `https://pokeapi.co/api/v2/`

---

## 🗂️ Structure finale du projet

```
src/main/java/
├── module-info.java
└── com/maisonneuve/pokemontest/
    ├── ApiClient.java              ← Client HTTP singleton
    ├── ApiService.java             ← Méthodes GET/POST/PUT/DELETE
    ├── PokemonApp.java             ← Point d'entrée JavaFX (charge FXML + CSS)
    ├── PokemonController.java      ← Logique de recherche et affichage
    └── Pokemon.java                ← Modèle de données

src/main/resources/com/maisonneuve/pokemontest/
    ├── pokemon-view.fxml           ← Interface graphique (layout)
    └── style.css                   ← Thème sombre moderne
```

---

## 📝 Étape 1 — Le modèle `Pokemon.java`

Ce fichier stocke les données d'un Pokémon récupérées depuis l'API.

```java
package com.maisonneuve.pokemontest;

import java.util.List;

public class Pokemon {
    private int id;
    private String name;
    private String imageUrl;
    private List<String> types;
    private int hp;
    private int attack;
    private int defense;
    private int speed;
    private double weight;
    private double height;

    // ═══════════════════════════════════════════
    // Constructeur
    // ═══════════════════════════════════════════
    public Pokemon(int id, String name, String imageUrl, List<String> types,
                   int hp, int attack, int defense, int speed,
                   double weight, double height) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.types = types;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.weight = weight;
        this.height = height;
    }

    // ═══════════════════════════════════════════
    // Getters
    // ═══════════════════════════════════════════
    public int getId()             { return id; }
    public String getName()        { return name; }
    public String getImageUrl()    { return imageUrl; }
    public List<String> getTypes() { return types; }
    public int getHp()             { return hp; }
    public int getAttack()         { return attack; }
    public int getDefense()        { return defense; }
    public int getSpeed()          { return speed; }
    public double getWeight()      { return weight; }
    public double getHeight()      { return height; }
}
```

### 🔍 Explication

- Ce modèle représente un Pokémon avec ses **propriétés essentielles**
- Les données seront extraites du JSON retourné par PokéAPI
- `imageUrl` contient le lien vers l'artwork officiel HD du Pokémon

---

## 📝 Étape 2 — La feuille de style `style.css`

Le fichier CSS donne à l'application son apparence **sombre et moderne**.

**Fichier :** `src/main/resources/com/maisonneuve/pokemontest/style.css`

```css
/* ═══════════════════════════════════════════════════════════
   🎨 POKÉDEX — Thème Moderne
   ═══════════════════════════════════════════════════════════ */

/* ──────────── FOND PRINCIPAL ──────────── */
.root-pane {
    -fx-background-color: linear-gradient(to bottom, #1a1a2e, #16213e, #0f3460);
}

/* ──────────── BARRE DE RECHERCHE ──────────── */
.search-box {
    -fx-background-color: rgba(255, 255, 255, 0.08);
    -fx-background-radius: 20;
    -fx-padding: 25 30 15 30;
}

.search-title {
    -fx-text-fill: white;
    -fx-font-size: 22px;
    -fx-font-weight: bold;
}

.search-subtitle {
    -fx-text-fill: #8a8a9a;
    -fx-font-size: 12px;
}

.search-field {
    -fx-background-color: rgba(255, 255, 255, 0.12);
    -fx-background-radius: 25;
    -fx-border-color: rgba(255, 255, 255, 0.15);
    -fx-border-radius: 25;
    -fx-border-width: 1.5;
    -fx-text-fill: white;
    -fx-prompt-text-fill: #7a7a8a;
    -fx-font-size: 14px;
    -fx-padding: 10 20 10 20;
    -fx-cursor: text;
}

.search-field:focused {
    -fx-border-color: #e94560;
    -fx-background-color: rgba(233, 69, 96, 0.08);
    -fx-effect: dropshadow(gaussian, rgba(233, 69, 96, 0.3), 12, 0, 0, 0);
}

/* ──────────── LISTE DE SUGGESTIONS ──────────── */
.suggestion-list {
    -fx-background-color: #1e2a42;
    -fx-background-radius: 12;
    -fx-border-color: rgba(255, 255, 255, 0.1);
    -fx-border-radius: 12;
    -fx-border-width: 1;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.5), 15, 0, 0, 5);
}

.suggestion-list .list-cell {
    -fx-background-color: transparent;
    -fx-text-fill: #c8c8d8;
    -fx-font-size: 13px;
    -fx-padding: 8 15;
    -fx-cursor: hand;
}

.suggestion-list .list-cell:hover {
    -fx-background-color: rgba(233, 69, 96, 0.2);
    -fx-text-fill: white;
}

.suggestion-list .list-cell:selected {
    -fx-background-color: rgba(233, 69, 96, 0.35);
    -fx-text-fill: white;
}

/* ──────────── CARTE POKÉMON ──────────── */
.pokemon-card {
    -fx-background-color: rgba(255, 255, 255, 0.06);
    -fx-background-radius: 20;
    -fx-border-color: rgba(255, 255, 255, 0.08);
    -fx-border-radius: 20;
    -fx-border-width: 1;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.3), 20, 0, 0, 5);
}

.pokemon-image-container {
    -fx-background-color: rgba(255, 255, 255, 0.05);
    -fx-background-radius: 75;
    -fx-padding: 10;
}

.pokemon-name {
    -fx-text-fill: white;
    -fx-font-size: 28px;
    -fx-font-weight: bold;
}

.pokemon-id {
    -fx-text-fill: #e94560;
    -fx-font-size: 16px;
    -fx-font-weight: bold;
}

/* ──────────── BADGES DE TYPES ──────────── */
.type-badge-container {
    -fx-spacing: 8;
    -fx-alignment: center;
}

.type-badge {
    -fx-background-radius: 15;
    -fx-padding: 5 14;
    -fx-text-fill: white;
    -fx-font-size: 12px;
    -fx-font-weight: bold;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0, 0, 1);
}

/* Couleurs par type de Pokémon */
.type-normal    { -fx-background-color: #a8a878; }
.type-fire      { -fx-background-color: #f08030; }
.type-water     { -fx-background-color: #6890f0; }
.type-electric  { -fx-background-color: #f8d030; -fx-text-fill: #333; }
.type-grass     { -fx-background-color: #78c850; }
.type-ice       { -fx-background-color: #98d8d8; -fx-text-fill: #333; }
.type-fighting  { -fx-background-color: #c03028; }
.type-poison    { -fx-background-color: #a040a0; }
.type-ground    { -fx-background-color: #e0c068; -fx-text-fill: #333; }
.type-flying    { -fx-background-color: #a890f0; }
.type-psychic   { -fx-background-color: #f85888; }
.type-bug       { -fx-background-color: #a8b820; }
.type-rock      { -fx-background-color: #b8a038; }
.type-ghost     { -fx-background-color: #705898; }
.type-dragon    { -fx-background-color: #7038f8; }
.type-dark      { -fx-background-color: #705848; }
.type-steel     { -fx-background-color: #b8b8d0; -fx-text-fill: #333; }
.type-fairy     { -fx-background-color: #ee99ac; }

/* ──────────── BARRES DE PROGRESSION ──────────── */
.progress-bar {
    -fx-pref-width: 200;
    -fx-pref-height: 10;
    -fx-background-radius: 5;
}

.progress-bar > .track {
    -fx-background-color: rgba(255, 255, 255, 0.08);
    -fx-background-radius: 5;
}

.progress-bar > .bar {
    -fx-background-radius: 5;
    -fx-background-insets: 0;
}

.hp-bar > .bar      { -fx-background-color: linear-gradient(to right, #ff6b6b, #ee5a24); }
.attack-bar > .bar  { -fx-background-color: linear-gradient(to right, #f39c12, #e74c3c); }
.defense-bar > .bar { -fx-background-color: linear-gradient(to right, #3498db, #2980b9); }
.speed-bar > .bar   { -fx-background-color: linear-gradient(to right, #2ecc71, #27ae60); }

/* ──────────── MESURES (taille/poids) ──────────── */
.measure-box {
    -fx-background-color: rgba(255, 255, 255, 0.06);
    -fx-background-radius: 12;
    -fx-padding: 10 20;
    -fx-alignment: center;
    -fx-min-width: 120;
}

.measure-value {
    -fx-text-fill: white;
    -fx-font-size: 18px;
    -fx-font-weight: bold;
}

.measure-label {
    -fx-text-fill: #7a7a8a;
    -fx-font-size: 11px;
}

/* ──────────── STATUT + DIVERS ──────────── */
.stats-title  { -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; }
.stat-label   { -fx-text-fill: #c8c8d8; -fx-font-size: 13px; -fx-min-width: 80; }
.stat-value   { -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; }
.status-bar   { -fx-background-color: rgba(0, 0, 0, 0.2); -fx-padding: 8 20; }
.status-label { -fx-text-fill: #6a6a7a; -fx-font-size: 11px; }

.separator > .line { -fx-border-color: rgba(255, 255, 255, 0.08); -fx-border-width: 1 0 0 0; }

.scroll-pane, .scroll-pane > .viewport { -fx-background-color: transparent; -fx-background: transparent; }
```

### 🔍 Concepts CSS JavaFX importants

| Concept | Explication |
|---|---|
| `styleClass="search-field"` (FXML) | Applique la classe CSS `.search-field` à l'élément |
| `-fx-background-color` | Couleur de fond (supporte `linear-gradient`, `rgba`) |
| `-fx-background-radius` | Coins arrondis |
| `-fx-effect: dropshadow(...)` | Ombre portée (type, couleur, rayon, spread, offsetX, offsetY) |
| `.progress-bar > .track` | Sélecteur de sous-composant (la piste de la barre) |
| `.progress-bar > .bar` | Sélecteur de sous-composant (la barre remplie) |
| `:focused`, `:hover`, `:selected` | Pseudo-classes (comme en CSS web) |
| `rgba(255, 255, 255, 0.08)` | Blanc semi-transparent (glassmorphism) |

> **Note :** En JavaFX, toutes les propriétés CSS commencent par `-fx-` au lieu de juste leur nom web.

---

## 📝 Étape 3 — Le fichier FXML `pokemon-view.fxml`

Ce fichier définit l'interface graphique. Il utilise `styleClass` au lieu de `style` inline pour référencer le CSS.

**Fichier :** `src/main/resources/com/maisonneuve/pokemontest/pokemon-view.fxml`

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.image.*?>
<?import javafx.scene.layout.*?>
<?import javafx.geometry.Insets?>

<BorderPane xmlns:fx="http://javafx.com/fxml"
            fx:controller="com.maisonneuve.pokemontest.PokemonController"
            prefWidth="650" prefHeight="700"
            styleClass="root-pane">

    <!-- ═══════ HAUT : Recherche + Suggestions ═══════ -->
    <top>
        <VBox spacing="8" alignment="CENTER" styleClass="search-box">

            <Label text="P O K É D E X" styleClass="search-title"/>
            <Label text="Recherchez parmi plus de 1000 Pokémon"
                   styleClass="search-subtitle"/>

            <TextField fx:id="searchField"
                       promptText="🔍  Tapez un nom de Pokémon..."
                       prefWidth="450"
                       styleClass="search-field"/>

            <ListView fx:id="suggestionList"
                      prefHeight="150" prefWidth="450"
                      visible="false" managed="false"
                      styleClass="suggestion-list"/>
        </VBox>
    </top>

    <!-- ═══════ CENTRE : Carte Pokémon ═══════ -->
    <center>
        <ScrollPane fitToWidth="true" styleClass="scroll-pane">
            <VBox fx:id="detailsBox" spacing="0" alignment="CENTER"
                  visible="false" managed="false">
                <padding>
                    <Insets top="15" right="30" bottom="20" left="30"/>
                </padding>

                <VBox spacing="12" alignment="CENTER" styleClass="pokemon-card">
                    <padding>
                        <Insets top="25" right="30" bottom="25" left="30"/>
                    </padding>

                    <!-- Image dans un cercle -->
                    <StackPane styleClass="pokemon-image-container">
                        <ImageView fx:id="pokemonImage"
                                   fitWidth="140" fitHeight="140"
                                   preserveRatio="true"/>
                    </StackPane>

                    <!-- Nom + ID -->
                    <Label fx:id="pokemonName" styleClass="pokemon-name"/>
                    <Label fx:id="pokemonId" styleClass="pokemon-id"/>

                    <!-- Badges de types (générés dynamiquement) -->
                    <HBox fx:id="typeBadgeContainer"
                          styleClass="type-badge-container"/>

                    <Separator prefWidth="300"/>

                    <!-- Taille et Poids dans des boîtes -->
                    <HBox spacing="20" alignment="CENTER">
                        <VBox alignment="CENTER" styleClass="measure-box">
                            <Label fx:id="pokemonWeight"
                                   styleClass="measure-value"/>
                            <Label text="Poids" styleClass="measure-label"/>
                        </VBox>
                        <VBox alignment="CENTER" styleClass="measure-box">
                            <Label fx:id="pokemonHeight"
                                   styleClass="measure-value"/>
                            <Label text="Taille" styleClass="measure-label"/>
                        </VBox>
                    </HBox>

                    <Separator prefWidth="300"/>

                    <!-- Stats avec barres colorées -->
                    <Label text="Statistiques de base"
                           styleClass="stats-title"/>

                    <GridPane hgap="12" vgap="8" alignment="CENTER">
                        <Label text="HP" styleClass="stat-label"
                               GridPane.columnIndex="0" GridPane.rowIndex="0"/>
                        <ProgressBar fx:id="hpBar" styleClass="hp-bar"
                               GridPane.columnIndex="1" GridPane.rowIndex="0"/>
                        <Label fx:id="hpLabel" styleClass="stat-value"
                               GridPane.columnIndex="2" GridPane.rowIndex="0"/>

                        <Label text="ATK" styleClass="stat-label"
                               GridPane.columnIndex="0" GridPane.rowIndex="1"/>
                        <ProgressBar fx:id="attackBar" styleClass="attack-bar"
                               GridPane.columnIndex="1" GridPane.rowIndex="1"/>
                        <Label fx:id="attackLabel" styleClass="stat-value"
                               GridPane.columnIndex="2" GridPane.rowIndex="1"/>

                        <Label text="DEF" styleClass="stat-label"
                               GridPane.columnIndex="0" GridPane.rowIndex="2"/>
                        <ProgressBar fx:id="defenseBar" styleClass="defense-bar"
                               GridPane.columnIndex="1" GridPane.rowIndex="2"/>
                        <Label fx:id="defenseLabel" styleClass="stat-value"
                               GridPane.columnIndex="2" GridPane.rowIndex="2"/>

                        <Label text="SPD" styleClass="stat-label"
                               GridPane.columnIndex="0" GridPane.rowIndex="3"/>
                        <ProgressBar fx:id="speedBar" styleClass="speed-bar"
                               GridPane.columnIndex="1" GridPane.rowIndex="3"/>
                        <Label fx:id="speedLabel" styleClass="stat-value"
                               GridPane.columnIndex="2" GridPane.rowIndex="3"/>
                    </GridPane>
                </VBox>
            </VBox>
        </ScrollPane>
    </center>

    <!-- ═══════ BAS : Statut ═══════ -->
    <bottom>
        <HBox alignment="CENTER" styleClass="status-bar">
            <Label fx:id="statusLabel"
                   text="En attente de connexion..."
                   styleClass="status-label"/>
        </HBox>
    </bottom>

</BorderPane>
```

### 🔍 Différences clés vs l'ancienne version

| Avant (inline style) | Après (CSS externe) |
|---|---|
| `style="-fx-font-size: 24px; -fx-font-weight: bold;"` | `styleClass="pokemon-name"` |
| `style="-fx-background-color: #f0f0f0;"` | `styleClass="root-pane"` |
| `<Label fx:id="pokemonTypes"/>` (texte simple) | `<HBox fx:id="typeBadgeContainer"/>` (badges dynamiques) |
| Pas de `ScrollPane` | `ScrollPane` pour scroller si la fenêtre est petite |
| Pas de `StackPane` pour l'image | `StackPane` avec fond cercle pour l'image |

---

## 📝 Étape 4 — Le contrôleur `PokemonController.java`

C'est le **cœur de la logique**. Il connecte l'interface FXML avec l'API PokéAPI.

```java
// ═══════════════════════════════════════════════════════════════
// Déclaration du package — doit correspondre au dossier du fichier
// com/maisonneuve/pokemontest/
// ═══════════════════════════════════════════════════════════════
package com.maisonneuve.pokemontest;

// ── Imports Java standard ──
import java.util.ArrayList;   // Liste dynamique (taille variable)
import java.util.List;        // Interface de liste (type générique)

// ── Imports JSON (librairie org.json) ──
import org.json.JSONArray;    // Représente un tableau JSON : [ {...}, {...} ]
import org.json.JSONObject;   // Représente un objet JSON  : { "clé": "valeur" }

// ── Imports JavaFX ──
import javafx.application.Platform;              // Pour exécuter du code sur le thread UI
import javafx.collections.FXCollections;          // Fabrique de listes observables JavaFX
import javafx.collections.ObservableList;         // Liste qui notifie les changements à l'UI
import javafx.fxml.FXML;                          // Annotation pour lier FXML ↔ Java
import javafx.scene.control.Label;                // Composant texte (non-éditable)
import javafx.scene.control.ListView;             // Liste déroulante d'éléments
import javafx.scene.control.ProgressBar;          // Barre de progression (0.0 → 1.0)
import javafx.scene.control.TextField;            // Champ de saisie texte
import javafx.scene.image.Image;                  // Objet image chargeable depuis une URL
import javafx.scene.image.ImageView;              // Composant qui affiche une Image
import javafx.scene.layout.HBox;                  // Conteneur horizontal (éléments côte à côte)
import javafx.scene.layout.VBox;                  // Conteneur vertical (éléments empilés)

// ═══════════════════════════════════════════════════════════════
// CLASSE CONTRÔLEUR
// ─────────────────
// Cette classe est liée au fichier FXML via l'attribut :
//   fx:controller="com.maisonneuve.pokemontest.PokemonController"
//
// JavaFX va :
//   1. Charger le FXML
//   2. Créer une instance de cette classe
//   3. Injecter tous les éléments @FXML
//   4. Appeler initialize()
// ═══════════════════════════════════════════════════════════════
public class PokemonController {

    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 1 : ÉLÉMENTS FXML                               ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Chaque @FXML correspond à un élément du fichier FXML    ║
    // ║  avec le même fx:id. JavaFX les injecte automatiquement. ║
    // ║                                                           ║
    // ║  FXML : <TextField fx:id="searchField" ... />            ║
    // ║  Java : @FXML private TextField searchField;             ║
    // ║  → Les noms DOIVENT être identiques !                    ║
    // ╚═══════════════════════════════════════════════════════════╝

    // Champ de saisie où l'utilisateur tape le nom du Pokémon
    // Lié à : <TextField fx:id="searchField" ... />
    @FXML private TextField searchField;

    // Liste des suggestions qui apparaît sous la barre de recherche
    // Le type générique <String> signifie que chaque élément est un String (nom du Pokémon)
    // Liée à : <ListView fx:id="suggestionList" ... />
    @FXML private ListView<String> suggestionList;

    // Conteneur vertical qui englobe toute la section détails du Pokémon
    // On le cache/affiche avec setVisible() et setManaged()
    // Lié à : <VBox fx:id="detailsBox" ... />
    @FXML private VBox detailsBox;

    // Composant qui affiche l'image du Pokémon
    // On charge l'image depuis une URL avec : pokemonImage.setImage(new Image(url))
    // Lié à : <ImageView fx:id="pokemonImage" ... />
    @FXML private ImageView pokemonImage;

    // Label pour afficher le nom du Pokémon (ex: "Pikachu")
    @FXML private Label pokemonName;

    // Label pour afficher l'ID formaté (ex: "#025")
    @FXML private Label pokemonId;

    // Conteneur horizontal pour les badges de types
    // On y ajoute dynamiquement des Labels colorés ("FIRE", "FLYING"...)
    // C'est un HBox (pas un Label) car on veut PLUSIEURS badges côte à côte
    // Lié à : <HBox fx:id="typeBadgeContainer" ... />
    @FXML private HBox typeBadgeContainer;

    // Labels pour la taille et le poids
    @FXML private Label pokemonHeight;     // Ex: "1.7 m"
    @FXML private Label pokemonWeight;     // Ex: "90.5 kg"

    // Label en bas de la fenêtre qui affiche l'état (chargement, erreur, succès)
    @FXML private Label statusLabel;

    // ── Barres de progression pour les stats ──
    // Les ProgressBar acceptent une valeur entre 0.0 (vide) et 1.0 (pleine)
    // On calcule : pokemon.getHp() / 255.0  (255 = stat max possible)
    @FXML private ProgressBar hpBar;       // Barre HP (rouge dans le CSS)
    @FXML private ProgressBar attackBar;   // Barre Attaque (orange dans le CSS)
    @FXML private ProgressBar defenseBar;  // Barre Défense (bleu dans le CSS)
    @FXML private ProgressBar speedBar;    // Barre Vitesse (vert dans le CSS)

    // ── Labels pour afficher la valeur numérique à côté de chaque barre ──
    @FXML private Label hpLabel;           // Ex: "35"
    @FXML private Label attackLabel;       // Ex: "55"
    @FXML private Label defenseLabel;      // Ex: "40"
    @FXML private Label speedLabel;        // Ex: "90"


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 2 : VARIABLES INTERNES                          ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Ces variables ne sont PAS liées au FXML.                ║
    // ║  Elles servent à stocker des données en mémoire.         ║
    // ╚═══════════════════════════════════════════════════════════╝

    // Instance de notre service API (la classe qui fait les requêtes HTTP)
    // "final" signifie qu'on ne peut pas la réassigner après création
    private final ApiService apiService = new ApiService();

    // Liste de TOUS les noms de Pokémon (chargés au démarrage depuis l'API)
    // Cette liste sert de "base de données locale" pour filtrer les suggestions
    // Ex: ["bulbasaur", "ivysaur", "venusaur", "charmander", ...]
    private List<String> allPokemonNames = new ArrayList<>();


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 3 : MÉTHODE initialize()                        ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Appelée AUTOMATIQUEMENT par JavaFX après que :          ║
    // ║    1. Le fichier FXML est chargé                         ║
    // ║    2. Tous les @FXML sont injectés                       ║
    // ║                                                           ║
    // ║  C'est l'équivalent d'un "constructeur" pour JavaFX.     ║
    // ║  On y configure les listeners et les actions initiales.  ║
    // ╚═══════════════════════════════════════════════════════════╝

    @FXML   // @FXML indique à JavaFX que cette méthode est liée au cycle de vie FXML
    public void initialize() {

        // ──────────────────────────────────────────────────────
        // ÉTAPE 1 : Charger les noms de tous les Pokémon
        // ──────────────────────────────────────────────────────
        // On appelle l'API pour récupérer les ~1300 noms existants
        // Cela se fait dans un thread séparé (détail dans loadAllPokemonNames)
        loadAllPokemonNames();

        // ──────────────────────────────────────────────────────
        // ÉTAPE 2 : Listener sur le champ de recherche
        // ──────────────────────────────────────────────────────
        // textProperty() retourne une "propriété observable" du TextField
        // .addListener() ajoute un "écouteur" qui se déclenche À CHAQUE
        //   modification du texte (chaque lettre tapée ou effacée)
        //
        // Les 3 paramètres du lambda :
        //   - observable : la propriété elle-même (rarement utilisé)
        //   - oldValue   : l'ancien texte (ex: "pik")
        //   - newValue   : le nouveau texte (ex: "pika")
        //
        // On appelle onSearchTextChanged() avec le nouveau texte
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            onSearchTextChanged(newValue);
        });
        // Exemple de déclenchement :
        //   L'utilisateur tape "p"   → onSearchTextChanged("p")
        //   L'utilisateur tape "pi"  → onSearchTextChanged("pi")
        //   L'utilisateur tape "pik" → onSearchTextChanged("pik")

        // ──────────────────────────────────────────────────────
        // ÉTAPE 3 : Listener sur la liste de suggestions
        // ──────────────────────────────────────────────────────
        // setOnMouseClicked() définit l'action quand l'utilisateur CLIQUE
        //   sur un élément de la ListView
        // "event" contient les détails du clic (position, bouton, etc.)
        //   mais on ne l'utilise pas ici
        suggestionList.setOnMouseClicked(event -> {

            // getSelectionModel() → le gestionnaire de sélection de la ListView
            // getSelectedItem()   → retourne l'élément sélectionné (un String ici)
            // Peut être null si l'utilisateur clique sur une zone vide
            String selected = suggestionList.getSelectionModel().getSelectedItem();

            // On vérifie que quelque chose est bien sélectionné
            if (selected != null) {

                // Mettre le nom sélectionné dans le champ de recherche
                // Ex: l'utilisateur clique sur "pikachu" → searchField affiche "pikachu"
                searchField.setText(selected);

                // Cacher la liste de suggestions (elle n'est plus utile)
                // setVisible(false) → rend invisible visuellement
                // setManaged(false) → retire du layout (ne prend plus de place)
                // Les deux sont nécessaires ! Sans setManaged(false),
                //   l'élément invisible occuperait encore de l'espace
                suggestionList.setVisible(false);
                suggestionList.setManaged(false);

                // Lancer le chargement des détails de ce Pokémon
                loadPokemonDetails(selected);
            }
        });
    }


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 4 : loadAllPokemonNames()                       ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Charge la liste complète des noms de Pokémon depuis     ║
    // ║  l'API PokéAPI. Cette liste est utilisée pour filtrer    ║
    // ║  les suggestions de recherche.                           ║
    // ║                                                           ║
    // ║  ⚠️ POURQUOI un thread séparé ?                          ║
    // ║  L'appel réseau peut prendre 1-3 secondes.               ║
    // ║  Si on le faisait sur le thread principal (UI Thread),   ║
    // ║  la fenêtre se FIGERAIT pendant ce temps.                ║
    // ╚═══════════════════════════════════════════════════════════╝

    private void loadAllPokemonNames() {

        // ── Créer et démarrer un thread secondaire ──
        // new Thread(() -> { ... }) crée un nouveau thread
        // Le lambda () -> { ... } contient le code à exécuter en arrière-plan
        // .start() démarre le thread (le code s'exécute en parallèle)
        new Thread(() -> {
            try {

                // URL de l'API PokéAPI avec ?limit=1300 pour récupérer
                // TOUS les Pokémon d'un coup (pas de pagination)
                // Sans ?limit, l'API retourne seulement les 20 premiers
                String url = "https://pokeapi.co/api/v2/pokemon?limit=1300";

                // Appel HTTP GET via notre ApiService
                // apiService.get(url) envoie la requête et retourne le corps
                //   de la réponse sous forme de String JSON
                // Ex de réponse : {"count":1302, "results":[{"name":"bulbasaur","url":"..."}, ...]}
                String response = apiService.get(url);

                // ── Parser le JSON ──
                // new JSONObject(response) transforme la String JSON en objet manipulable
                // On peut ensuite accéder à ses propriétés avec .getXxx("clé")
                JSONObject root = new JSONObject(response);

                // Extraire le tableau "results" du JSON
                // C'est un JSONArray : [{"name":"bulbasaur","url":"..."}, {"name":"ivysaur",...}, ...]
                JSONArray results = root.getJSONArray("results");

                // Créer une liste vide qui va contenir tous les noms
                List<String> names = new ArrayList<>();

                // Parcourir chaque élément du tableau JSON
                // results.length() retourne le nombre d'éléments (ex: 1302)
                for (int i = 0; i < results.length(); i++) {

                    // results.getJSONObject(i) → récupère l'objet à l'index i
                    //   Ex : {"name": "bulbasaur", "url": "https://pokeapi.co/..."}
                    // .getString("name") → extrait la valeur de la clé "name"
                    //   Ex : "bulbasaur"
                    names.add(results.getJSONObject(i).getString("name"));
                }

                // ── Mettre à jour l'interface ──
                // ⚠️ IMPORTANT : On est dans un thread secondaire ici !
                // On ne peut PAS modifier l'interface directement.
                // Platform.runLater() envoie le code au thread UI (JavaFX Application Thread)
                //   pour qu'il l'exécute en toute sécurité.
                //
                // Sans Platform.runLater(), on aurait une exception :
                //   "Not on FX application thread"
                Platform.runLater(() -> {
                    // Stocker la liste dans la variable d'instance
                    // pour l'utiliser plus tard dans onSearchTextChanged()
                    allPokemonNames = names;

                    // Mettre à jour le label de statut en bas de la fenêtre
                    // Ex: "✅ 1302 Pokémon chargés !"
                    statusLabel.setText("✅ " + names.size() + " Pokémon chargés !");
                });

            } catch (Exception e) {
                // En cas d'erreur (pas de connexion, serveur down, etc.)
                // On affiche le message d'erreur dans le label de statut
                // Toujours via Platform.runLater() car on est dans un thread secondaire
                Platform.runLater(() ->
                    statusLabel.setText("❌ Erreur de chargement : " + e.getMessage())
                );
            }

        }).start();  // .start() lance l'exécution du thread
        // NE PAS utiliser .run() ! → .run() exécuterait sur le thread ACTUEL (UI Thread)
        //                           → .start() crée un NOUVEAU thread parallèle
    }


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 5 : onSearchTextChanged()                       ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Appelée à chaque caractère tapé dans le champ de        ║
    // ║  recherche. Filtre la liste allPokemonNames et affiche   ║
    // ║  les résultats dans la ListView de suggestions.          ║
    // ║                                                           ║
    // ║  Pas besoin de thread ici car il n'y a pas d'appel       ║
    // ║  réseau — on filtre une liste déjà en mémoire.           ║
    // ╚═══════════════════════════════════════════════════════════╝

    private void onSearchTextChanged(String text) {

        // Si le champ est vide (l'utilisateur a tout effacé),
        //   on cache la liste de suggestions
        if (text == null || text.isEmpty()) {
            suggestionList.setVisible(false);   // Rendre invisible
            suggestionList.setManaged(false);   // Ne plus prendre de place
            return;                              // Sortir de la méthode
        }

        // Convertir le texte en minuscules pour une recherche insensible à la casse
        // Ex: "Pik" → "pik" (les noms dans l'API sont déjà en minuscules)
        String lowerText = text.toLowerCase();

        // ── Filtrage avec l'API Stream de Java ──
        // allPokemonNames.stream()  → crée un flux (stream) à partir de la liste
        // .filter(...)              → garde seulement les éléments qui matchent
        // .limit(10)               → prend au maximum 10 résultats
        // .toList()                → convertit le stream en List<String>
        //
        // Explication du .filter() :
        //   name -> name.startsWith(lowerText)
        //   Pour chaque nom dans la liste, on vérifie s'il COMMENCE par le texte tapé
        //   Ex: text = "char" → garde ["charmander", "charmeleon", "charizard"]
        List<String> filtered = allPokemonNames.stream()
                .filter(name -> name.startsWith(lowerText))
                .limit(10)     // On ne veut pas afficher 400 suggestions !
                .toList();     // Transforme le Stream en List<String>

        // Si aucun résultat ne correspond, on cache la liste
        if (filtered.isEmpty()) {
            suggestionList.setVisible(false);
            suggestionList.setManaged(false);

        } else {
            // ── Créer une ObservableList ──
            // Une ObservableList est une liste spéciale JavaFX qui NOTIFIE
            //   automatiquement les composants UI quand son contenu change
            // FXCollections.observableArrayList() crée cette liste à partir
            //   de notre liste filtrée
            ObservableList<String> items = FXCollections.observableArrayList(filtered);

            // Assigner la liste au ListView
            // Le ListView se met automatiquement à jour car c'est une ObservableList
            suggestionList.setItems(items);

            // Rendre la liste visible et lui redonner sa place dans le layout
            suggestionList.setVisible(true);
            suggestionList.setManaged(true);
        }
    }


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 6 : loadPokemonDetails()                        ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Appelée quand l'utilisateur clique sur un nom de        ║
    // ║  Pokémon dans la liste de suggestions.                   ║
    // ║  Fait un appel API pour récupérer TOUTES les infos       ║
    // ║  (image, types, stats, taille, poids...).                ║
    // ║                                                           ║
    // ║  ⚠️ Encore une fois dans un thread séparé car            ║
    // ║  c'est un appel réseau (peut prendre quelques secondes). ║
    // ╚═══════════════════════════════════════════════════════════╝

    private void loadPokemonDetails(String name) {

        // Afficher un message de chargement dans le label de statut
        statusLabel.setText("⏳ Chargement de " + name + "...");

        // Lancer un thread séparé pour l'appel API
        new Thread(() -> {
            try {

                // ── Construire l'URL de l'API ──
                // PokéAPI utilise le format : /pokemon/{nom_ou_id}
                // .toLowerCase() par sécurité car l'API attend des minuscules
                // Ex: "https://pokeapi.co/api/v2/pokemon/pikachu"
                String url = "https://pokeapi.co/api/v2/pokemon/" + name.toLowerCase();

                // Appel HTTP GET — récupère le JSON complet du Pokémon
                // La réponse fait environ 100-200 KB (beaucoup de données !)
                String response = apiService.get(url);

                // Parser toute la réponse JSON en un objet manipulable
                JSONObject json = new JSONObject(response);


                // ════════════════════════════════════════════
                //  EXTRACTION DES DONNÉES DU JSON
                // ════════════════════════════════════════════

                // ── ID ──
                // json.getInt("id") extrait l'entier associé à la clé "id"
                // Ex: "id": 25 → id = 25
                int id = json.getInt("id");

                // ── Nom ──
                // json.getString("name") extrait le string associé à la clé "name"
                // Ex: "name": "pikachu" → pokeName = "pikachu"
                String pokeName = json.getString("name");

                // ── Image HD (artwork officiel) ──
                // L'image se trouve dans un objet imbriqué :
                //   json → sprites → other → official-artwork → front_default
                //
                // C'est comme accéder à un chemin de dossiers :
                //   json["sprites"]["other"]["official-artwork"]["front_default"]
                //
                // Chaque .getJSONObject("clé") descend d'un niveau dans le JSON
                // Le dernier .getString("front_default") récupère l'URL de l'image
                //
                // Ex résultat : "https://raw.githubusercontent.com/.../25.png"
                String imageUrl = json.getJSONObject("sprites")     // { "other": {...}, ... }
                        .getJSONObject("other")                      // { "official-artwork": {...} }
                        .getJSONObject("official-artwork")           // { "front_default": "https://..." }
                        .getString("front_default");                  // "https://raw.githubuserc..."

                // ── Types ──
                // Les types sont dans un tableau JSON :
                //   "types": [ {"slot":1, "type":{"name":"electric"}}, ... ]
                //
                // On doit parcourir le tableau et extraire le nom de chaque type
                JSONArray typesArray = json.getJSONArray("types");

                // Liste qui va contenir les noms de types : ["fire", "flying"]
                List<String> types = new ArrayList<>();

                // Parcourir chaque type dans le tableau
                for (int i = 0; i < typesArray.length(); i++) {
                    // typesArray.getJSONObject(i) → {"slot":1, "type":{"name":"electric"}}
                    // .getJSONObject("type")      → {"name":"electric"}
                    // .getString("name")          → "electric"
                    types.add(typesArray.getJSONObject(i)
                            .getJSONObject("type")
                            .getString("name"));
                }

                // ── Stats ──
                // Les stats sont dans un tableau JSON avec un ordre FIXE :
                //   index 0 = HP
                //   index 1 = Attaque
                //   index 2 = Défense
                //   index 3 = Attaque Spéciale (non utilisé ici)
                //   index 4 = Défense Spéciale (non utilisé ici)
                //   index 5 = Vitesse
                //
                // Format : {"base_stat": 35, "stat": {"name": "hp"}}
                JSONArray statsArray = json.getJSONArray("stats");

                // .getJSONObject(index) → accède à l'élément à cet index
                // .getInt("base_stat")  → extrait la valeur numérique de la stat
                int hp      = statsArray.getJSONObject(0).getInt("base_stat"); // Ex: 35
                int attack  = statsArray.getJSONObject(1).getInt("base_stat"); // Ex: 55
                int defense = statsArray.getJSONObject(2).getInt("base_stat"); // Ex: 40
                int speed   = statsArray.getJSONObject(5).getInt("base_stat"); // Ex: 90

                // ── Taille et Poids ──
                // L'API retourne la taille en DÉCIMÈTRES et le poids en HECTOGRAMMES
                // On divise par 10.0 pour convertir en mètres et kilogrammes
                // Ex: height = 4  → 4 / 10.0 = 0.4 mètres
                // Ex: weight = 60 → 60 / 10.0 = 6.0 kilogrammes
                double height = json.getInt("height") / 10.0;
                double weight = json.getInt("weight") / 10.0;


                // ════════════════════════════════════════════
                //  CRÉATION DE L'OBJET POKÉMON
                // ════════════════════════════════════════════

                // On emballe toutes les données dans un objet Pokemon
                // C'est le "M" du pattern MVC (Model = les données)
                Pokemon pokemon = new Pokemon(
                    id,         // 25
                    pokeName,   // "pikachu"
                    imageUrl,   // "https://raw.githubusercontent.com/.../25.png"
                    types,      // ["electric"]
                    hp,         // 35
                    attack,     // 55
                    defense,    // 40
                    speed,      // 90
                    weight,     // 6.0
                    height      // 0.4
                );


                // ════════════════════════════════════════════
                //  MISE À JOUR DE L'INTERFACE
                // ════════════════════════════════════════════

                // ⚠️ On est toujours dans le thread secondaire !
                // Platform.runLater() envoie displayPokemon() au thread UI
                // Le "::" est une référence de méthode (équivalent à () -> displayPokemon(pokemon))
                Platform.runLater(() -> displayPokemon(pokemon));

            } catch (Exception e) {
                // En cas d'erreur (Pokémon inexistant, problème réseau, etc.)
                Platform.runLater(() ->
                    statusLabel.setText("❌ Pokémon introuvable : " + e.getMessage())
                );
            }
        }).start();
    }


    // ╔═══════════════════════════════════════════════════════════╗
    // ║  SECTION 7 : displayPokemon()                            ║
    // ║  ─────────────────────────────────────────────────────── ║
    // ║  Met à jour TOUS les éléments visuels de l'interface     ║
    // ║  avec les données du Pokémon.                            ║
    // ║                                                           ║
    // ║  Cette méthode est TOUJOURS appelée via Platform.runLater║
    // ║  donc elle s'exécute sur le thread UI — c'est sécuritaire║
    // ║  de modifier l'interface ici.                            ║
    // ╚═══════════════════════════════════════════════════════════╝

    private void displayPokemon(Pokemon pokemon) {

        // ── Rendre visible la section détails ──
        // Au départ dans le FXML, detailsBox a visible="false" et managed="false"
        // On les réactive pour montrer la carte Pokémon
        detailsBox.setVisible(true);   // Rend l'élément visible à l'écran
        detailsBox.setManaged(true);   // Lui redonne sa place dans le layout


        // ═══════════════════════════════════
        //  IMAGE
        // ═══════════════════════════════════

        // new Image(url, true) charge l'image depuis l'URL
        //   Le 2ème paramètre "true" = chargement en arrière-plan (non-bloquant)
        //   Si "false", l'UI se figerait pendant le téléchargement de l'image
        // setImage() remplace l'image actuelle par la nouvelle
        pokemonImage.setImage(new Image(pokemon.getImageUrl(), true));


        // ═══════════════════════════════════
        //  NOM FORMATÉ
        // ═══════════════════════════════════

        // L'API retourne les noms en minuscules ("pikachu")
        // On veut la première lettre en majuscule ("Pikachu")
        //
        // .substring(0, 1) → "p"                (premier caractère)
        // .toUpperCase()   → "P"                (en majuscule)
        // .substring(1)    → "ikachu"           (tout sauf le premier caractère)
        // Concaténation    → "P" + "ikachu" = "Pikachu"
        pokemonName.setText(
            pokemon.getName().substring(0, 1).toUpperCase()  // "P"
            + pokemon.getName().substring(1)                  // + "ikachu"
        );


        // ═══════════════════════════════════
        //  ID FORMATÉ
        // ═══════════════════════════════════

        // String.format("%03d", id) formate l'entier sur 3 chiffres minimum
        //   %  → début du format
        //   0  → remplir avec des zéros (pas des espaces)
        //   3  → largeur minimum de 3 caractères
        //   d  → entier décimal
        //
        // Ex: id = 25    → "%03d" → "025"  → "#025"
        // Ex: id = 6     → "%03d" → "006"  → "#006"
        // Ex: id = 150   → "%03d" → "150"  → "#150"
        pokemonId.setText("#" + String.format("%03d", pokemon.getId()));


        // ═══════════════════════════════════
        //  BADGES DE TYPES DYNAMIQUES
        // ═══════════════════════════════════

        // 1. Vider le conteneur HBox des badges précédents
        //    (sinon les badges s'accumulent quand on cherche un autre Pokémon)
        //    getChildren() retourne la liste des éléments enfants du HBox
        //    .clear() supprime tous les enfants
        typeBadgeContainer.getChildren().clear();

        // 2. Pour chaque type du Pokémon, créer un badge Label
        //    Ex: pokemon.getTypes() = ["fire", "flying"]
        for (String type : pokemon.getTypes()) {

            // Créer un nouveau Label avec le nom du type en MAJUSCULES
            // Ex: "FIRE", "FLYING"
            Label badge = new Label(type.toUpperCase());

            // Ajouter les classes CSS au badge
            // getStyleClass() retourne la liste des classes CSS de l'élément
            // .addAll() ajoute plusieurs classes en une fois
            //
            // On ajoute 2 classes :
            //   "type-badge" → style commun à tous les badges (coins arrondis, padding, etc.)
            //   "type-fire"  → couleur spécifique au type fire (#f08030)
            //
            // Dans le CSS :
            //   .type-badge { -fx-background-radius: 15; -fx-padding: 5 14; ... }
            //   .type-fire  { -fx-background-color: #f08030; }
            badge.getStyleClass().addAll("type-badge", "type-" + type.toLowerCase());

            // Ajouter le badge dans le conteneur HBox
            // Il apparaîtra à DROITE du badge précédent (c'est un HBox = horizontal)
            typeBadgeContainer.getChildren().add(badge);
        }
        // Résultat visuel : [ FIRE ] [ FLYING ]  (chacun avec sa couleur)


        // ═══════════════════════════════════
        //  TAILLE ET POIDS
        // ═══════════════════════════════════

        // getText() retournerait le texte actuel, setText() le remplace
        // pokemon.getHeight() = 1.7    → "1.7 m"
        // pokemon.getWeight() = 90.5   → "90.5 kg"
        pokemonHeight.setText(pokemon.getHeight() + " m");
        pokemonWeight.setText(pokemon.getWeight() + " kg");


        // ═══════════════════════════════════
        //  BARRES DE PROGRESSION (STATS)
        // ═══════════════════════════════════

        // setProgress() prend une valeur entre 0.0 (vide) et 1.0 (pleine)
        //
        // La stat max possible dans Pokémon est 255 (Blissey a 255 HP)
        // On normalise : stat / 255.0
        //
        // Ex: HP = 35  → 35 / 255.0 = 0.137  → barre remplie à 13.7%
        // Ex: HP = 255 → 255 / 255.0 = 1.0   → barre remplie à 100%
        //
        // ⚠️ On divise par 255.0 (double) et pas 255 (int)
        //   car en Java : int / int = int (arrondi à 0 !)
        //   35 / 255 = 0         ← FAUX 😱
        //   35 / 255.0 = 0.137   ← CORRECT ✅
        hpBar.setProgress(pokemon.getHp() / 255.0);
        attackBar.setProgress(pokemon.getAttack() / 255.0);
        defenseBar.setProgress(pokemon.getDefense() / 255.0);
        speedBar.setProgress(pokemon.getSpeed() / 255.0);

        // Afficher la valeur numérique à côté de chaque barre
        // String.valueOf(int) convertit un entier en String
        // Ex: 35 → "35"
        hpLabel.setText(String.valueOf(pokemon.getHp()));           // "35"
        attackLabel.setText(String.valueOf(pokemon.getAttack()));   // "55"
        defenseLabel.setText(String.valueOf(pokemon.getDefense())); // "40"
        speedLabel.setText(String.valueOf(pokemon.getSpeed()));     // "90"


        // ═══════════════════════════════════
        //  MESSAGE DE STATUT
        // ═══════════════════════════════════

        // Confirmer le chargement réussi dans la barre de statut
        statusLabel.setText("✅ " + pokemon.getName() + " chargé avec succès !");
    }
}
```

---

### 🔍 Résumé : Les 7 sections du contrôleur

| # | Section | Rôle | Thread |
|---|---|---|---|
| 1 | **Éléments @FXML** | Déclare les variables liées au FXML (TextField, Label, etc.) | — |
| 2 | **Variables internes** | ApiService + liste de tous les noms | — |
| 3 | **initialize()** | Configure les listeners au démarrage | UI Thread |
| 4 | **loadAllPokemonNames()** | Charge 1300 noms depuis l'API | Thread séparé |
| 5 | **onSearchTextChanged()** | Filtre les suggestions à chaque lettre tapée | UI Thread |
| 6 | **loadPokemonDetails()** | Appelle l'API pour un Pokémon spécifique | Thread séparé |
| 7 | **displayPokemon()** | Met à jour toute l'interface avec les données | UI Thread (via `Platform.runLater`) |

---

### 🔍 Glossaire des concepts utilisés

| Concept | Code | Explication |
|---|---|---|
| **@FXML** | `@FXML private Label pokemonName;` | Lie cette variable à l'élément `fx:id="pokemonName"` dans le FXML |
| **Listener** | `.addListener((obs, old, new) -> ...)` | Code qui s'exécute automatiquement quand une valeur change |
| **Lambda** | `(event) -> { ... }` | Fonction anonyme courte — remplace une classe anonyme |
| **Thread** | `new Thread(() -> { ... }).start()` | Exécute du code en parallèle pour ne pas bloquer l'UI |
| **Platform.runLater()** | `Platform.runLater(() -> label.setText("..."))` | Envoie du code au thread UI depuis un thread secondaire |
| **Stream API** | `.stream().filter().limit().toList()` | Traitement fonctionnel de collections (filtrer, transformer, etc.) |
| **ObservableList** | `FXCollections.observableArrayList(list)` | Liste qui notifie automatiquement les composants UI des changements |
| **setVisible/setManaged** | `element.setVisible(false); element.setManaged(false)` | visible = affichage ; managed = occupe de la place dans le layout |
| **getStyleClass()** | `badge.getStyleClass().addAll("class1", "class2")` | Ajoute des classes CSS à un élément Java pour le styliser |
| **String.format()** | `String.format("%03d", 25)` | Formate un nombre : `%03d` = 3 chiffres minimum avec zéros |
| **substring()** | `"pikachu".substring(0, 1)` → `"p"` | Extrait une partie d'un String (début inclus, fin exclue) |
| **String.valueOf()** | `String.valueOf(35)` → `"35"` | Convertit n'importe quel type en String |

---

### 🧠 Schéma de flux détaillé

```
UTILISATEUR tape "pik"
       │
       ▼
searchField.textProperty() détecte le changement
       │
       ▼
onSearchTextChanged("pik") appelée
       │
       ▼
allPokemonNames.stream()
  .filter(name -> name.startsWith("pik"))   ← filtre
  .limit(10)                                 ← max 10
  .toList()                                  ← résultat
       │
       ▼
filtered = ["pikachu", "pikipek"]
       │
       ▼
suggestionList.setItems(filtered)
suggestionList.setVisible(true)
       │
       │  UTILISATEUR clique sur "pikachu"
       │
       ▼
suggestionList.setOnMouseClicked()
  selected = "pikachu"
  searchField.setText("pikachu")
  suggestionList.setVisible(false)
       │
       ▼
loadPokemonDetails("pikachu")  ← NOUVEAU THREAD
       │
       ├── url = "https://pokeapi.co/api/v2/pokemon/pikachu"
       ├── response = apiService.get(url)     ← appel HTTP
       ├── json = new JSONObject(response)    ← parser JSON
       ├── id = 25
       ├── imageUrl = "https://raw.githubuserc..."
       ├── types = ["electric"]
       ├── hp=35, attack=55, defense=40, speed=90
       ├── height=0.4, weight=6.0
       │
       ▼
Pokemon pokemon = new Pokemon(...)
       │
       ▼
Platform.runLater(() -> displayPokemon(pokemon))
       │                     ← retour au thread UI
       ▼
displayPokemon(pokemon)
  ├── pokemonImage.setImage(new Image(url))
  ├── pokemonName.setText("Pikachu")
  ├── pokemonId.setText("#025")
  ├── typeBadgeContainer → [ELECTRIC] badge
  ├── pokemonHeight.setText("0.4 m")
  ├── pokemonWeight.setText("6.0 kg")
  ├── hpBar.setProgress(0.137)      ← 35/255
  ├── attackBar.setProgress(0.216)   ← 55/255
  ├── defenseBar.setProgress(0.157)  ← 40/255
  └── speedBar.setProgress(0.353)    ← 90/255
```

---

## 📝 Étape 5 — L'application `PokemonApp.java`

Le point d'entrée charge le FXML **et** le CSS.

```java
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

        // ── Charger le fichier CSS ──
        scene.getStylesheets().add(
            getClass().getResource("style.css").toExternalForm()
        );

        // Configurer et afficher la fenêtre
        stage.setTitle("Pokédex - Recherche Pokémon");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

### 🔍 Comment le CSS est chargé

```java
// 1. getResource("style.css") → trouve le fichier dans resources/
// 2. .toExternalForm() → convertit en URL que JavaFX peut lire
// 3. getStylesheets().add() → applique le CSS à toute la scène
scene.getStylesheets().add(
    getClass().getResource("style.css").toExternalForm()
);
```

> On peut ajouter **plusieurs fichiers CSS** en appelant `.add()` plusieurs fois.

---

## 📝 Étape 6 — Vérifier `module-info.java`

```java
module com.maisonneuve.pokemontest {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires org.json;

    opens com.maisonneuve.pokemontest to javafx.fxml;
    exports com.maisonneuve.pokemontest;
}
```

> Aucune modification nécessaire ✅

---

## 📝 Étape 7 — Vérifier le `pom.xml`

S'assurer que la `mainClass` pointe vers `PokemonApp` :

```xml
<mainClass>com.maisonneuve.pokemontest/com.maisonneuve.pokemontest.PokemonApp</mainClass>
```

---

## 🚀 Étape 8 — Lancer l'application

```bash
mvnw.cmd clean javafx:run
```

---

## 🧠 Architecture du projet — Pattern MVC

```
┌─────────────────────────────────────────────────────────┐
│                    MODEL (Données)                       │
│                    Pokemon.java                          │
│                                                          │
│  • id, name, imageUrl, types, hp, attack...             │
│  • Constructeur + Getters                                │
└─────────────────────────┬───────────────────────────────┘
                          │ utilisé par
                          ▼
┌─────────────────────────────────────────────────────────┐
│                  CONTROLLER (Logique)                     │
│                  PokemonController.java                   │
│                                                           │
│  • initialize() → charge noms, branche listeners         │
│  • onSearchTextChanged() → filtre suggestions            │
│  • loadPokemonDetails() → appel API + parsing JSON       │
│  • displayPokemon() → met à jour l'interface             │
└─────────────────────────┬───────────────────────────────┘
                          │ contrôle
                          ▼
┌─────────────────────────────────────────────────────────┐
│                    VIEW (Interface)                       │
│          pokemon-view.fxml + style.css                    │
│                                                           │
│  • FXML → structure des éléments (TextField, Labels...)  │
│  • CSS  → apparence (couleurs, arrondis, ombres...)      │
│  • styleClass → lien entre FXML et CSS                   │
└─────────────────────────────────────────────────────────┘
```

### Connexion FXML ↔ Controller ↔ CSS

```
FXML                          Controller                    CSS
─────                         ──────────                    ───
fx:id="searchField"    →  @FXML TextField searchField
styleClass="search-field"                             →  .search-field { ... }
fx:id="typeBadgeContainer" → @FXML HBox typeBadgeContainer
                              badge.getStyleClass()
                              .addAll("type-badge",
                               "type-fire")           →  .type-badge { ... }
                                                          .type-fire { ... }
```

---

## 📊 Structure JSON de PokéAPI — Ce qu'on utilise

```json
GET https://pokeapi.co/api/v2/pokemon/charizard

{
  "id": 6,
  "name": "charizard",
  "height": 17,              // décimètres → 1.7m
  "weight": 905,             // hectogrammes → 90.5kg
  "sprites": {
    "other": {
      "official-artwork": {
        "front_default": "https://raw.githubusercontent.com/.../6.png"
      }
    }
  },
  "types": [
    { "type": { "name": "fire" } },
    { "type": { "name": "flying" } }
  ],
  "stats": [
    { "base_stat": 78,  "stat": { "name": "hp" } },          // index 0
    { "base_stat": 84,  "stat": { "name": "attack" } },      // index 1
    { "base_stat": 78,  "stat": { "name": "defense" } },     // index 2
    { "base_stat": 109, "stat": { "name": "special-attack" } },
    { "base_stat": 85,  "stat": { "name": "special-defense" } },
    { "base_stat": 100, "stat": { "name": "speed" } }        // index 5
  ]
}
```

---

## 🎨 Design — Résumé visuel

| Zone | Contenu | Style CSS |
|---|---|---|
| **Fond** | Dégradé bleu nuit | `linear-gradient(#1a1a2e → #0f3460)` |
| **Recherche** | TextField arrondi + glow rouge au focus | `.search-field:focused` |
| **Suggestions** | ListView semi-transparent, hover rouge | `.suggestion-list .list-cell:hover` |
| **Carte** | Fond glassmorphism, coins arrondis, ombre | `.pokemon-card` |
| **Image** | Cercle semi-transparent | `.pokemon-image-container` |
| **Types** | Badges colorés par type (18 couleurs) | `.type-badge` + `.type-fire`, etc. |
| **Mesures** | Boîtes avec valeur + label | `.measure-box` |
| **Stats** | Barres dégradées (rouge, orange, bleu, vert) | `.hp-bar > .bar`, etc. |

---

## 💡 Concepts clés à retenir

### 1. Séparer Style et Structure
- **FXML** = _quoi_ afficher (structure)
- **CSS** = _comment_ l'afficher (apparence)
- **Controller** = _quand_ et _avec quoi_ (logique)

### 2. `styleClass` vs `style`
```xml
<!-- ❌ Mauvais : style inline (difficile à maintenir) -->
<Label style="-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;"/>

<!-- ✅ Bon : classe CSS (réutilisable, maintenable) -->
<Label styleClass="pokemon-name"/>
```

### 3. Créer des badges dynamiquement
```java
// On peut ajouter des classes CSS à n'importe quel élément Java
Label badge = new Label("FIRE");
badge.getStyleClass().addAll("type-badge", "type-fire");
// → Le CSS .type-fire { -fx-background-color: #f08030; } s'applique automatiquement
```

### 4. Charger un CSS dans JavaFX
```java
scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
```

---

## 🎨 Bonus — Améliorations possibles

| Amélioration | Difficulté | Description |
|---|---|---|
| Animation de fade-in | ⭐⭐ | `FadeTransition` quand la carte apparaît |
| Recherche par `contains` | ⭐ | Remplacer `startsWith` par `contains` dans le filtre |
| Cacher suggestions au clic dehors | ⭐⭐ | Listener `focusedProperty` sur le `searchField` |
| Ajouter special-attack / special-defense | ⭐ | Ajouter 2 barres de stats au FXML + controller |
| Son de sélection | ⭐⭐ | Jouer le cri du Pokémon via `MediaPlayer` |
| Mode clair / sombre | ⭐⭐⭐ | Charger un CSS différent au clic d'un bouton toggle |
| Chaîne d'évolutions | ⭐⭐⭐ | Appeler `/pokemon-species/{id}` + `/evolution-chain/` |

---

## ✅ Checklist finale

- [ ] `Pokemon.java` — modèle de données
- [ ] `style.css` — thème sombre avec 18 couleurs de types
- [ ] `pokemon-view.fxml` — layout avec `styleClass` (pas de `style` inline)
- [ ] `PokemonController.java` — badges de types dynamiques
- [ ] `PokemonApp.java` — charge le CSS via `scene.getStylesheets().add(...)`
- [ ] `module-info.java` — vérifié
- [ ] `pom.xml` — `mainClass` pointe vers `PokemonApp`
- [ ] `mvnw.cmd clean javafx:run` fonctionne ✅

---

## 📦 Étape 9 — Créer un `.jar` exécutable puis un `.exe`

Cette étape permet de **distribuer l'application** sans que l'utilisateur ait besoin de Maven ni d'un IDE.

---

### 9.1 — Le problème avec JavaFX et les JAR

> ⚠️ **Pourquoi on ne peut pas juste faire `mvnw.cmd package` ?**
>
> JavaFX n'est **plus inclus dans le JDK** depuis Java 11. Si on crée un JAR classique
> et qu'on fait `java -jar app.jar`, on obtient :
>
> ```
> Error: JavaFX runtime components are missing
> ```
>
> **Solution :** On crée un **Fat JAR** (aussi appelé **Uber JAR**) qui contient
> TOUTES les dépendances (JavaFX inclus) dans un seul fichier `.jar`.

---

### 9.2 — Créer une classe `Launcher.java`

JavaFX empêche de lancer directement une classe qui `extends Application` depuis un Fat JAR.
Le contournement est de créer une classe **intermédiaire** qui appelle `PokemonApp.main()`.

**Créer** `src/main/java/com/maisonneuve/pokemontest/Launcher.java` :

```java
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
```

---

### 9.3 — Ajouter le plugin `maven-shade-plugin` au `pom.xml`

Ajouter ce plugin dans la section `<plugins>` du `pom.xml` (à côté des plugins existants) :

```xml
<!-- ══════════════════════════════════════════════════════════════
     MAVEN SHADE PLUGIN — Crée un Fat JAR (tout-en-un)
     
     Ce plugin :
     1. Compile le projet
     2. Copie TOUTES les dépendances (JavaFX, org.json, etc.)
        directement dans le JAR final
     3. Définit la classe main dans le MANIFEST.MF
     
     Le JAR résultant est autonome : pas besoin d'installer JavaFX
     séparément sur la machine de l'utilisateur.
     ══════════════════════════════════════════════════════════════ -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.5.3</version>
    <executions>
        <execution>
            <!-- Se déclenche lors de la phase "package" de Maven -->
            <phase>package</phase>
            <goals>
                <!-- Le goal "shade" crée le Fat JAR -->
                <goal>shade</goal>
            </goals>
            <configuration>
                <transformers>
                    <!-- Définir la classe main dans le fichier META-INF/MANIFEST.MF -->
                    <!-- ⚠️ On pointe vers Launcher, PAS vers PokemonApp ! -->
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.maisonneuve.pokemontest.Launcher</mainClass>
                    </transformer>
                </transformers>

                <filters>
                    <!-- Exclure les fichiers de signature des dépendances -->
                    <!-- Sans ça, on obtient : "Invalid signature file digest" -->
                    <filter>
                        <artifact>*:*</artifact>
                        <excludes>
                            <exclude>META-INF/*.SF</exclude>
                            <exclude>META-INF/*.DSA</exclude>
                            <exclude>META-INF/*.RSA</exclude>
                            <exclude>module-info.class</exclude>
                        </excludes>
                    </filter>
                </filters>
            </configuration>
        </execution>
    </executions>
</plugin>
```

> 💡 **Le `pom.xml` complet** — Section `<build><plugins>` après modification :
>
> ```xml
> <build>
>     <plugins>
>         <!-- Plugin de compilation Java -->
>         <plugin>
>             <groupId>org.apache.maven.plugins</groupId>
>             <artifactId>maven-compiler-plugin</artifactId>
>             <version>3.13.0</version>
>             <configuration>
>                 <source>23</source>
>                 <target>23</target>
>             </configuration>
>         </plugin>
>
>         <!-- Plugin JavaFX (pour mvnw.cmd javafx:run) -->
>         <plugin>
>             <groupId>org.openjfx</groupId>
>             <artifactId>javafx-maven-plugin</artifactId>
>             <version>0.0.8</version>
>             <executions>
>                 <execution>
>                     <id>default-cli</id>
>                     <configuration>
>                         <mainClass>com.maisonneuve.pokemontest/com.maisonneuve.pokemontest.PokemonApp</mainClass>
>                     </configuration>
>                 </execution>
>             </executions>
>         </plugin>
>
>         <!-- Plugin Shade (pour créer le Fat JAR) -->
>         <plugin>
>             <groupId>org.apache.maven.plugins</groupId>
>             <artifactId>maven-shade-plugin</artifactId>
>             <version>3.5.3</version>
>             <!-- ... (config vue ci-dessus) ... -->
>         </plugin>
>     </plugins>
> </build>
> ```

---

### 9.4 — Construire le Fat JAR

```bash
# Nettoyer les anciens fichiers compilés + créer le Fat JAR
mvnw.cmd clean package
```

Résultat dans le dossier `target/` :

```
target/
  ├── pokemon-test-1.0-SNAPSHOT.jar            ← Fat JAR (celui qu'on veut !) ~30 MB
  └── original-pokemon-test-1.0-SNAPSHOT.jar   ← Sauvegarde du JAR original (petit)
```

> ⚠️ **Si vous avez des erreurs de compilation**, c'est probablement le `module-info.java`
> qui entre en conflit avec le Fat JAR. Il faut l'exclure (c'est fait dans le filtre
> `<exclude>module-info.class</exclude>` ci-dessus).

---

### 9.5 — Tester le Fat JAR

```bash
# Lancer le Fat JAR directement avec Java
java -jar target/pokemon-test-1.0-SNAPSHOT.jar
```

Si l'application Pokédex s'ouvre → le JAR fonctionne ! ✅

---

### 9.6 — Convertir le JAR en `.exe` avec `jpackage`

`jpackage` est un outil **intégré au JDK** depuis Java 14. Il crée un installeur natif
(`.exe` sous Windows, `.dmg` sous macOS, `.deb` sous Linux).

#### Prérequis Windows

| Outil | Pourquoi | Téléchargement |
|---|---|---|
| **JDK 14+** | `jpackage` est inclus dedans | Déjà installé (Java 23) ✅ |
| **WiX Toolset 3.x** | Nécessaire pour créer des `.msi`/`.exe` installeurs | [wixtoolset.org](https://wixtoolset.org/releases/) |

> 💡 **WiX Toolset** est seulement nécessaire pour créer un **installeur** (`.msi`/`.exe` avec assistant d'installation).
> Si vous voulez juste un `.exe` portable, utilisez l'option `--type app-image` (pas besoin de WiX).

---

#### Option A — Créer un dossier portable (sans installeur, sans WiX)

```bash
jpackage ^
  --type app-image ^
  --name "Pokedex" ^
  --input target ^
  --main-jar pokemon-test-1.0-SNAPSHOT.jar ^
  --main-class com.maisonneuve.pokemontest.Launcher ^
  --dest output ^
  --win-console
```

> ℹ️ Retirer `--win-console` si vous ne voulez pas de fenêtre console en arrière-plan.
> Vous pouvez aussi ajouter `--icon src/main/resources/com/maisonneuve/pokemontest/icon.ico`
> si vous avez une icône `.ico` (256×256 px).

Résultat :

```
output/
  └── Pokedex/
        ├── Pokedex.exe          ← Double-cliquer pour lancer ! 🎮
        ├── app/
        │     └── pokemon-test-1.0-SNAPSHOT.jar
        └── runtime/
              └── (JRE embarqué ~40 MB)
```

> 💡 **Le dossier `Pokedex/`** est **autonome** — l'utilisateur n'a même pas besoin
> d'avoir Java installé ! Le JRE est embarqué dans le dossier `runtime/`.
>
> Vous pouvez zipper ce dossier et l'envoyer à n'importe qui.

---

#### Option B — Créer un installeur `.exe` (avec WiX)

```bash
jpackage ^
  --type exe ^
  --name "Pokedex" ^
  --app-version "1.0.0" ^
  --vendor "Maisonneuve" ^
  --description "Application Pokedex - Recherche Pokemon" ^
  --input target ^
  --main-jar pokemon-test-1.0-SNAPSHOT.jar ^
  --main-class com.maisonneuve.pokemontest.Launcher ^
  --dest output ^
  --win-shortcut ^
  --win-menu ^
  --win-menu-group "Pokedex"
```

| Paramètre | Effet |
|---|---|
| `--type exe` | Crée un installeur `.exe` (nécessite WiX) |
| `--name` | Nom de l'application dans le menu Démarrer |
| `--app-version` | Version affichée dans "Programmes et fonctionnalités" |
| `--vendor` | Nom de l'éditeur |
| `--input target` | Dossier contenant le JAR |
| `--main-jar` | Nom du Fat JAR à lancer |
| `--main-class` | Classe main (`Launcher`, pas `PokemonApp` !) |
| `--dest` | Dossier de sortie |
| `--win-shortcut` | Crée un raccourci sur le Bureau |
| `--win-menu` | Ajoute au menu Démarrer |
| `--win-menu-group` | Nom du groupe dans le menu Démarrer |

Résultat :

```
output/
  └── Pokedex-1.0.0.exe     ← Installeur Windows (~50 MB)
```

L'utilisateur double-clique → assistant d'installation → l'app apparaît dans le menu Démarrer.

---

### 🔍 Récapitulatif des commandes

```bash
# ┌───────────────────────────────────────────────────────────────┐
# │  ÉTAPE 1 : Compiler et créer le Fat JAR                      │
# └───────────────────────────────────────────────────────────────┘
mvnw.cmd clean package

# ┌───────────────────────────────────────────────────────────────┐
# │  ÉTAPE 2 : Tester le JAR                                      │
# └───────────────────────────────────────────────────────────────┘
java -jar target/pokemon-test-1.0-SNAPSHOT.jar

# ┌───────────────────────────────────────────────────────────────┐
# │  ÉTAPE 3a : Créer un .exe PORTABLE (sans WiX)                 │
# └───────────────────────────────────────────────────────────────┘
jpackage --type app-image --name "Pokedex" --input target --main-jar pokemon-test-1.0-SNAPSHOT.jar --main-class com.maisonneuve.pokemontest.Launcher --dest output

# ┌───────────────────────────────────────────────────────────────┐
# │  ÉTAPE 3b : Créer un INSTALLEUR .exe (avec WiX)               │
# └───────────────────────────────────────────────────────────────┘
jpackage --type exe --name "Pokedex" --app-version "1.0.0" --input target --main-jar pokemon-test-1.0-SNAPSHOT.jar --main-class com.maisonneuve.pokemontest.Launcher --dest output --win-shortcut --win-menu
```

---

### 🧠 Schéma du pipeline complet

```
 Code Source (.java, .fxml, .css)
       │
       ▼  mvnw.cmd clean package
 ┌─────────────────────────────────┐
 │     maven-shade-plugin          │
 │  ┌───────────────────────────┐  │
 │  │  Compile le Java          │  │
 │  │  Copie les ressources     │  │
 │  │  Intègre JavaFX + org.json│  │
 │  │  Génère MANIFEST.MF       │  │
 │  └───────────────────────────┘  │
 └─────────────┬───────────────────┘
               │
               ▼
  pokemon-test-1.0-SNAPSHOT.jar    (~30 MB)
  (Fat JAR — tout inclus)
  ✅ java -jar xxx.jar  → fonctionne
               │
               ▼  jpackage
 ┌─────────────────────────────────┐
 │  jpackage                       │
 │  ┌───────────────────────────┐  │
 │  │  Embarque un JRE minimal  │  │
 │  │  Crée un lanceur natif    │  │
 │  │  (optionnel: installeur)  │  │
 │  └───────────────────────────┘  │
 └─────────────┬───────────────────┘
               │
               ▼
        Pokedex.exe               (~50 MB)
        (Exécutable natif Windows)
        ✅ Double-clic → l'app se lance
        ✅ Pas besoin de Java installé !
```

---

### ❓ FAQ — Problèmes fréquents

| Problème | Cause | Solution |
|---|---|---|
| `Error: JavaFX runtime components are missing` | Le JAR est lancé comme module | S'assurer que `Launcher.java` est le point d'entrée (pas `PokemonApp`) |
| `Invalid signature file digest` | Fichiers `.SF/.DSA/.RSA` des dépendances | Ajouter le `<filter>` dans la config shade (voir section 9.3) |
| `module-info.class conflict` | Plusieurs `module-info` dans le Fat JAR | Ajouter `<exclude>module-info.class</exclude>` dans le filtre |
| `jpackage : command not found` | JDK trop ancien ou pas dans le PATH | Vérifier avec `java -version` (≥ 14). Ajouter le JDK au `PATH` |
| `WiX Toolset not found` | WiX n'est pas installé | Installer [WiX 3.x](https://wixtoolset.org/) **OU** utiliser `--type app-image` |
| Le `.exe` est très gros (~50 MB) | Le JRE est embarqué | C'est normal ! L'utilisateur n'a pas besoin d'installer Java |
| `No main manifest attribute` | MANIFEST.MF sans classe main | Vérifier `<mainClass>` dans la config du shade plugin |
