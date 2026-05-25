package Goidin_Tom;

import Goidin_Tom.list.MC_ArrayList;
import Goidin_Tom.list.MC_LinkedList;
import Goidin_Tom.map.MC_HashMap;
import Goidin_Tom.map.MC_TreeMap;
import Goidin_Tom.set.MC_HashSet;
import Goidin_Tom.set.MC_TreeSet;

public class Matrice {
    public static iMatriceCreuse CreerMatrice(int dimLigne, int dimColonne, TypeImplementationMatrice typeDataStructure) {
        return CreerMatrice(dimLigne, dimColonne, typeDataStructure, iMatriceCreuse.VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public static iMatriceCreuse CreerMatrice(int dimLigne, int dimColonne, TypeImplementationMatrice typeDataStructure, Object valeurHabituelle) {
        iMatriceCreuse matrice;
        switch (typeDataStructure) {
            case TABLEAU_2D:
                matrice = new Tableau2D(dimLigne, dimColonne, valeurHabituelle);
                break;
            //décommentez à mesure que vous avez développé les différentes classes de matrice creuse
            case ARRAY_LIST:
                matrice = new MC_ArrayList(dimLigne, dimColonne, valeurHabituelle);
                break;
            case LINKED_LIST:
                matrice = new MC_LinkedList(dimLigne, dimColonne, valeurHabituelle);
                break;
            case HASH_SET:
                matrice = new MC_HashSet(dimLigne, dimColonne, valeurHabituelle);
                break;
            case TREE_SET:
                matrice = new MC_TreeSet(dimLigne, dimColonne, valeurHabituelle);
                break;
            case HASH_MAP:
                matrice = new MC_HashMap(dimLigne, dimColonne, valeurHabituelle);
                break;
            case TREE_MAP:
                matrice = new MC_TreeMap(dimLigne, dimColonne, valeurHabituelle);
                break;
            default:
                //Attention : Ça fait que les tests se font même sur des structures de données non implémentées, ce qui n'est pas idéal. Il faudrait plutôt lever une exception.
                matrice = new Tableau2D(dimLigne, dimColonne, valeurHabituelle); //pas idéal
        }
        //  matrice = new MC_HashSet(dimLigne, dimColonne);
        return matrice;
    }
}
