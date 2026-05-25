package Goidin_Tom.map;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.HashMap;

public class MC_HashMap extends MC_Map {

    public MC_HashMap(int lignes, int colonnes) {
        this(lignes, colonnes, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_HashMap(int ligne, int colonne, Object valeurHabituelle) {

        super(ligne, colonne, valeurHabituelle);
        this.map = new HashMap<>();
    }
}
