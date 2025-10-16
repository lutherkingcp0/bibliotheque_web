package com.defitech.tp;

import java.time.LocalDate;
import java.time.Month;
import java.util.Objects;

public class Livre implements Empruntable {
    private String titre;
    private String ISBN;
    private Auteur auteur;
    private LocalDate anneePublication;
    private boolean estEmprunt;
    private LocalDate dateRetourPrevue;
    private String emprunteurActuel;

    public Livre (){
        System.out.println("livre crée");
    }
    public Livre(String titre, String ISBN, Auteur auteur, LocalDate anneePublication){
        this.titre = titre;
        this.ISBN = ISBN;
        this.auteur = auteur;
        this.auteur.ajouterLivre(this);
        this.anneePublication = anneePublication;
        this.dateRetourPrevue = null;
        this.emprunteurActuel = "unknow";
    }
    public String getTitre() {
        return titre;
    }
    public Auteur  getAuteur(){
        return auteur;
    }
    public String getISBN(){
        return ISBN;
    }
    public LocalDate getAnneePublication(){
        return anneePublication;
    }
    public boolean getestEmprunt(){
        return estEmprunt;
    }
    public String getEmprunteurActuel(){
        return emprunteurActuel;
    }

    // setters
    public void setTitre(String titre){
        this.titre = titre;
    }
    public void setAuteur(Auteur auteur){
        this.auteur = auteur;
    }
    public void setAnneePublication(LocalDate anneePublication){
        this.anneePublication = anneePublication;
    }
    public void setISBN(String ISBN){
        this.ISBN = ISBN;
    }
    public void setDateRetourPrevue(LocalDate dateRetourPrevue){this.dateRetourPrevue = dateRetourPrevue;}
    public void setEmprunteurActuel(String emprunteurActuel){this.emprunteurActuel = emprunteurActuel;}
    public void setEstEmprunt(boolean b){this.estEmprunt = b;}
    @Override
    public String toString() {
        return "Livre {" +
                "\ntitre='" + titre + '\'' +
                ", \nISBN='" + ISBN + '\'' +
                ", \nauteur=" +auteur.getFullname()+
                ", \nanneePublication=" + anneePublication +

                '}';
    }
    @Override
    public  boolean equals(Object o) {// comparaison de l'isbn du livre et l'isbn de la classe
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return Objects.equals(ISBN, livre.getISBN());

    }
    @Override
    public int hashCode(){
        return Objects.hash(ISBN);
    }
    @Override
    public void emprunter(String emprunteur){
        this.setEstEmprunt(true);
        this.setDateRetourPrevue(LocalDate.now().plusWeeks(2));
        this.setEmprunteurActuel(emprunteur);
    }
    @Override
    public void retourner(){
        this.setEstEmprunt(false);
        this.setDateRetourPrevue(null);
        this.setEmprunteurActuel(null);
    }
    @Override
    public boolean estDisponible(){
        return !estEmprunt;
    }
    @Override
    public LocalDate getDateRetourPrevue(){
        return dateRetourPrevue;
    }
}




