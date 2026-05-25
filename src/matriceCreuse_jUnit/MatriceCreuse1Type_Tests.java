package matriceCreuse_jUnit;

import Goidin_Tom.Matrice;
import Goidin_Tom.TypeImplementationMatrice;
import Goidin_Tom.iMatriceCreuse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatriceCreuse1Type_Tests {
    private static final Object VALEUR_HABITUELLE_PAR_DEFAUT = null;

    private static final int DIM_LIGNE = 5;
    private static final int DIM_COLONNE = 6;

    protected iMatriceCreuse matrice;

    @BeforeEach
    void setUp()  {
        //Décommentez l'implémentation à tester... 1 seule à la fois
 //       matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.TABLEAU_2D);

       matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.ARRAY_LIST);
 //       matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.LINKED_LIST);

 //       matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.HASH_SET);
//        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.TREE_SET);

//        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.HASH_MAP);
//        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, TypeImplementationMatrice.TREE_MAP);
    }

    @Test
    void dimensionsInitialesSontCorrectes() {
        assertEquals(DIM_LIGNE, matrice.getDimLigne());
        assertEquals(DIM_COLONNE, matrice.getDimColonne());
    }

    @Test
    void celluleVideRetourneValeurHabituelle() {
        assertNull(matrice.get(2, 3));
        assertEquals(0, matrice.getNbElement());
    }

    @Test
    void insertionEtLectureFonctionnent() {
        matrice.set(1, 2, "A");
        assertEquals("A", matrice.get(1, 2));
        assertEquals(1, matrice.getNbElement());
    }

    @Test
    void remplacementDeValeurNeChangePasLeCompteur() {
        matrice.set(1, 2, "A");
        matrice.set(1, 2, "B");

        assertEquals("B", matrice.get(1, 2));
        assertEquals(1, matrice.getNbElement());
    }

    @Test
    void miseDeLaValeurHabituelleSupprimeLElement() {
        matrice.set(1, 2, "A");
        matrice.set(1, 2, VALEUR_HABITUELLE_PAR_DEFAUT);

        assertEquals(matrice.get(1, 2), VALEUR_HABITUELLE_PAR_DEFAUT);
        assertEquals(0, matrice.getNbElement());
    }

    @Test
    void getHorsLimitesDeclencheException() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(-1, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(0, -1));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(DIM_LIGNE, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(0, DIM_COLONNE));
    }

    @Test
    void setHorsLimitesDeclencheException() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(-1, 0, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(0, -1, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(DIM_LIGNE, 0, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(0, DIM_COLONNE, "X"));
    }

    @Test
    void clearVideLaMatriceEtRemetLeCompteurAZero() {
        matrice.set(0, 0, "A");
        matrice.set(3, 5, "B");

        matrice.clear();

        assertEquals(0, matrice.getNbElement());
        assertEquals(matrice.get(0, 0), VALEUR_HABITUELLE_PAR_DEFAUT);
        assertEquals(matrice.get(DIM_LIGNE - 1, DIM_COLONNE - 1), VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    @Test
    void fillWithRemplitTouteLaMatrice() {
        matrice.fillWith("X");

        assertEquals("X", matrice.get(0, 0));
        assertEquals("X", matrice.get(DIM_LIGNE - 1, DIM_COLONNE - 1));
        assertEquals(DIM_LIGNE * DIM_COLONNE, matrice.getNbElement());
    }

    @Test
    void fillWithValeurHabituelleVideTout() {
        matrice.set(0, 0, "A");

        matrice.fillWith(VALEUR_HABITUELLE_PAR_DEFAUT);

        assertEquals(0, matrice.getNbElement());
        assertEquals(matrice.get(2, 3), VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    // -------------------------
    // copy()
    // -------------------------

    @Test
    void copyAjusteDimensionsEtElements() {
        matrice.set(DIM_LIGNE - 1, DIM_COLONNE - 1, "X");
        matrice.set(DIM_LIGNE - 2, DIM_COLONNE - 1, "Y");
        matrice.set(DIM_LIGNE - 3, DIM_COLONNE - 1, "Z");

        iMatriceCreuse source = Matrice.CreerMatrice(DIM_LIGNE - 2, DIM_COLONNE - 2, TypeImplementationMatrice.TABLEAU_2D);

        source.set(0, 0, "A");
        source.set(1, 2, "B");

        matrice.copy(source);

        //Vérifie qu'il y a seulement 2 éléments dans la matrice
        assertEquals(2, matrice.getNbElement());

        //verifier que les dimensions ont suivi.
        assertEquals(DIM_LIGNE - 2, matrice.getDimLigne());
        assertEquals(DIM_COLONNE - 2, matrice.getDimColonne());

        assertEquals("A", matrice.get(0, 0));
        assertEquals("B", matrice.get(1, 2));

//        assertNotEquals(matrice.get(0,2), "Y");

    }

}