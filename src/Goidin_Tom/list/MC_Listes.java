package Goidin_Tom.list;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

import Goidin_Tom.MatriceCreuseBase;
import Goidin_Tom.element.Element;
import Goidin_Tom.iMatriceCreuse;

import java.util.List;

public class MC_Listes extends MatriceCreuseBase {

    protected Object valeurHabituelle;
    protected List<Element> liste;

    public MC_Listes(int ligne, int colonne, Object valeurHabituelle) {
        super(ligne, colonne);
        this.valeurHabituelle = valeurHabituelle;
    }

    /**
     * Récupère la donnée à la ligne et la colonne spécifiées.
     * Si aucune donnée n'est présente à cet emplacement, retourne la valeur habituelle de la matrice.
     *
     * @param ligne
     * @param colonne
     * @return la donnée à la ligne et la colonne spécifiées, ou la valeur habituelle si aucune donnée n'est présente
     * @throws IndexOutOfBoundsException si les indices sont hors limites
     */
    @Override
    public Object get(int ligne, int colonne) {

        exception(ligne, colonne);

        for (Element e : liste)
        {
            if (e.equals(new Element(ligne, colonne, null)))
            {
                return e.getValeur();
            }
        }
        return valeurHabituelle;
    }

    /**
     * Placer une donnée à la ligne et colonne spécifiée.
     * Cette méthode s'assure de conserver toutes les données à l'exception des données égale à la valeur habituelle.
     *
     * @param ligne
     * @param colonne
     * @param data    La donnée à placer dans la matrice.
     *                Naturellement, si data est égal à la valeur habituelle de la matrice, cela signifie que la cellule doit être considérée comme vide.
     */

    @Override
    public void set(int ligne, int colonne, Object data) {
        exception(ligne, colonne);

        Element e = new Element(ligne, colonne, data);

        if (liste.remove(e))
        {
            element--;
        }

        if (data != null && !data.equals(valeurHabituelle))
        {
            liste.add(e);
            element++;
        }
    }

    /**
     * Efface toutes les données de la matrice.
     * Une fois cette méthode appelée, la matrice doit être considérée comme vide,
     * c'est-à-dire que toutes les cellules doivent être considérées comme contenant
     * la valeur habituelle de la matrice.
     */

    @Override
    public void clear() {

        liste.clear();
        element = 0;
    }

    /**
     * Remplir toutes les cellules de la matrice avec l'objet spécifié.
     *
     * @param data l'objet spécifié qui doit être placé dans toutes les cellules de la matrice.
     *             Naturellement, si data est égal à la valeur habituelle de la matrice, cela signifie que toutes les cellules doivent être considérées comme vides.
     */
    @Override
    public void fillWith(Object data) {

        liste.clear();
        element = 0;

        if (data != null && !data.equals(valeurHabituelle))
        {
            for (int i = 0; i < ligne; i++)
            {
                for (int j = 0; j < colonne; j++)
                {
                    liste.add(new Element(i, j, data));
                    element++;
                }
            }
        }
    }

    /**
     * Copie toutes les données de la matrice spécifiée dans cette matrice.
     * Les dimensions de la matrice sont ajustées avec la matrice spécifiée en paramètre
     *
     * @param matrice
     */

    @Override
    public void copy(iMatriceCreuse matrice) {

        this.ligne = matrice.getDimLigne();
        this.colonne = matrice.getDimColonne();

        liste.clear();
        element = 0;

        for (int i = 0; i < ligne; i++)
        {
            for (int j = 0; j < colonne; j++)
            {
                Object valeur = matrice.get(i, j);

                if (valeur != null)
                {
                    liste.add(new Element(i, j, valeur));
                    element++;
                }
            }
        }
    }

}
