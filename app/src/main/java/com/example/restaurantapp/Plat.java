package com.example.restaurantapp;


public class Plat {
    private String id;
    private String nom;
    private String description;
    private double prix;
    private boolean disponible;

    // Constructeur feragh lezem bech Firestore ya3ref y'mappi el data
    public Plat() {}

    // Les getters bech n'jibou el data
    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public double getPrix() { return prix; }
    public boolean isDisponible() { return disponible; }

    // Les setters bech n'baddlou el data
    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}