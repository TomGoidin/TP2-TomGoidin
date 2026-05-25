package Goidin_Tom.set;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.TreeSet;

public class MC_TreeSet extends MC_Set {

    public MC_TreeSet(int ligne, int colonne) {
        this(ligne, colonne, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_TreeSet(int ligne, int colonne, Object valeurHabituelle)
    {
        super(ligne, colonne, valeurHabituelle);
        this.set = new TreeSet<>();
    }
}


