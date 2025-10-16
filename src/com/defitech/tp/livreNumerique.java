package com.defitech.tp;

import java.time.LocalDate;

public class livreNumerique extends Livre {
    private String format;
    private double tailleMo;

    public livreNumerique(){
        System.out.println("livre numerique crée");
    }
    // le constructeur
    public livreNumerique(String titre, String ISBN, Auteur auteur, LocalDate anneePublication, String format, double tailleMo){
        super(titre, ISBN, auteur, anneePublication);
        this.format = format;
        this.tailleMo = tailleMo;
    }
    // getters
    public String getFormat(){return format;}
    public double getTailleMo(){return tailleMo;}
    // setters
    public void setFormat(String  format){ this.format = format;}
    public void  setTailleMo (double tailleMo){ this.tailleMo = tailleMo;}
}
