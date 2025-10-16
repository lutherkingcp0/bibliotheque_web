
package com.defitech.tp;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Auteur {

    private String nom;
    private String prenom;
    private String nationalite;
    private List livresEcris;

    public Auteur() {
        System.out.println("Auteur créé");
    }

    public Auteur(String nom, String prenom, String nationalite) {
        this.nom = nom;
        this.prenom = prenom;
        this.nationalite = nationalite;
        this.livresEcris = new ArrayList<>();
    }

    //getters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String nationalité() {
        return nationalite;
    }

    public List getLivresEcris() {
        return livresEcris;
    }
    //setters

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNationnalité(String nationalité) {
        this.nationalite = nationalite;
    }

    public void setLivresEcris(List livresEcris) {
        this.livresEcris = livresEcris;
    }

    public String getFullname(){
        return this.nom + "" +prenom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Auteur auteur = (Auteur) o;
        return Objects.equals(nom, auteur.getNom());

    }

    @Override
    public int hashCode() {
        return Objects.hash(nom);
    }

    public void ajouterLivre(Livre livre){
        this.livresEcris.add(livre);
    }
}
