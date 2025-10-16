package com.defitech.tp;

import java.time.LocalDate;

public class livreAudio  extends Livre{
    private int duree;
    private String narrateur;

    public  livreAudio(){System.out.println("livre créé");}

    public livreAudio(String titre, String ISBN, Auteur auteur, LocalDate anneePublication, int duree, String narrateur){
        super(titre, ISBN, auteur, anneePublication);
        this.duree = duree;
        this.narrateur = narrateur;
    }
    // getters
    public String getNarrateur(){return narrateur;}
    public int getDuree(){return duree;}

    // setters
    public void setDuree(int Duree){this.duree = duree;}
    public void setNarrateur(String narrateur){this.narrateur = narrateur;}
}
