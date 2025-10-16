package com.defitech.tp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bibliotheque {
    private List <Livre>livres;
    private Map <String, String>emprunts;

    public Bibliotheque(List livres, Map emprunts){
     this.livres = livres;
     this.emprunts = emprunts;

    }
    public Bibliotheque(){
        this.livres = new ArrayList<>();
        this.emprunts = new HashMap<>();
    }
    public void ajouterLivre(Livre livre){
        if (!livres.contains(livre)){
            livres.add(livre);
        }

    }
    public void supprimerLivre(Livre livre) throws LivreNonDispoibleException{
        if (!livre.getestEmprunt() ){
         livres.remove(livre);
        } else{
            throw  new LivreNonDispoibleException("Impossible de supprimer un livre déjà emprunté");
        }


    }
    public void emprunterLivre(Livre livre, String emprunteur) throws LivreInexistantException, LivreNonDispoibleException {
        if (livre == null) throw new  LivreInexistantException("Impossible d'emprunter, livre inexistant");
        if(livre.estDisponible()){
            livre.emprunter(emprunteur);
            emprunts.put(livre.getISBN(), emprunteur);
        } else{
            throw new LivreNonDispoibleException("Impossible d'emprunter un livre non disponible");
        }

    }
    public void retournerLivre(Livre livre){
        livre.retourner();
        emprunts.remove(livre.getISBN());
    }
    public void afficherLivreDisponibles(){
        System.out.println("******   Liste des livres disponibles   ******");
        for(Livre livre: livres){
            System.out.println(livre);
        }
    }
    public void afficherLivresEmpruntes(){
        System.out.println("******   Liste des livres empruntes   ******");

    }
    public List getlivres(){
        return  livres;
    }
    public Map getEmprunts(){
        return  emprunts;
    }
    public void setLivres (List livres){
        this.livres = livres;
    }
    public void setEmprunts(Map emprunts){
        this.emprunts = emprunts;    }
}
