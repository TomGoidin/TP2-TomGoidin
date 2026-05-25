package Goidin_Tom.list;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import java.util.LinkedList;

public class MC_LinkedList extends MC_Listes
{
    public MC_LinkedList(int ligne, int colonne) {
        this(ligne, colonne, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public MC_LinkedList(int ligne, int colonne, Object valeurHabituelle) {
        super(ligne, colonne, valeurHabituelle);
        this.liste = new LinkedList<>();
    }
}

