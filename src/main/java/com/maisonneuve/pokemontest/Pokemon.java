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