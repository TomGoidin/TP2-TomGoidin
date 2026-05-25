package Goidin_Tom.map;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.TreeMap;

public class MC_TreeMap extends MC_Map {

    public MC_TreeMap(int lignes, int colonnes) {
        this(lignes, colonnes, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_TreeMap(int ligne, int colonne, Object valeurHabituelle) {

        super(ligne, colonne, valeurHabituelle);
        this.map = new TreeMap<>();
    }
}

