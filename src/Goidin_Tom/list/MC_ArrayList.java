package Goidin_Tom.list;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.ArrayList;

public class MC_ArrayList extends MC_Listes
{
    public MC_ArrayList(int ligne, int colonne) {
        this(ligne, colonne, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_ArrayList(int ligne, int colonne, Object valeurHabituelle) {
        super(ligne, colonne, valeurHabituelle);
        this.liste = new ArrayList<>();
    }

}
