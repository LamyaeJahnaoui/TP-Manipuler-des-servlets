package com.servlets; // ou un autre package si tu veux

public class Imc {

    
    private double taille;
    private double poids;

    
    public Imc(double taille, double poids) {
        this.taille = taille;
        this.poids = poids;
    }

    //
    public double calcul() {
        return poids / (taille * taille);
    }

 
    public double getTaille() {
        return taille;
    }

    public double getPoids() {
        return poids;
    }
}
