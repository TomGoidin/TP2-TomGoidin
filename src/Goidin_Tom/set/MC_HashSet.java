package Goidin_Tom.set;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.HashSet;

public class MC_HashSet extends MC_Set {

    public MC_HashSet(int ligne, int colonne)
    {
        this(ligne, colonne, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_HashSet(int ligne, int colonne, Object valeurHabituelle)
    {
        super(ligne, colonne, valeurHabituelle);
        this.set = new HashSet<>();
    }
}
