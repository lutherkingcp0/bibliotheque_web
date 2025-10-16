package com.defitech.tp;

import java.time.LocalDate;

public interface Empruntable {
    public void emprunter(String emprunteur);
    public void retourner();
    public boolean estDisponible();
    public LocalDate getDateRetourPrevue();
}
