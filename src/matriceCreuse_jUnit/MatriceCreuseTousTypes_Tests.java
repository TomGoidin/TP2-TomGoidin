package matriceCreuse_jUnit;

import static org.junit.jupiter.api.Assertions.*;

import Goidin_Tom.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

public class MatriceCreuseTousTypes_Tests {
    private static final Object VALEUR_HABITUELLE_PAR_DEFAUT = null;

    private static final int DIM_LIGNE = 5;
    private static final int DIM_COLONNE = 6;

    protected iMatriceCreuse matrice;

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void dimensionsInitialesSontCorrectes(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        assertEquals(DIM_LIGNE, matrice.getDimLigne());
        assertEquals(DIM_COLONNE, matrice.getDimColonne());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void celluleVideRetourneValeurHabituelle(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        assertEquals(matrice.get(2, 3), VALEUR_HABITUELLE_PAR_DEFAUT);
        assertEquals(0, matrice.getNbElement());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void insertionEtLectureFonctionnent(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.set(1, 2, "A");
        assertEquals("A", matrice.get(1, 2));
        assertEquals(1, matrice.getNbElement());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void remplacementDeValeurNeChangePasLeCompteur(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.set(1, 2, "A");
        matrice.set(1, 2, "B");

        assertEquals("B", matrice.get(1, 2));
        assertEquals(1, matrice.getNbElement());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void miseDeLaValeurHabituelleSupprimeLElement(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.set(1, 2, "A");
        matrice.set(1, 2, VALEUR_HABITUELLE_PAR_DEFAUT);

        assertEquals(matrice.get(1, 2), VALEUR_HABITUELLE_PAR_DEFAUT);
        assertEquals(0, matrice.getNbElement());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void getHorsLimitesDeclencheException(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(-1, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(0, -1));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(DIM_LIGNE, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.get(0, DIM_COLONNE));
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void setHorsLimitesDeclencheException(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(-1, 0, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(0, -1, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(DIM_LIGNE, 0, "X"));
        assertThrows(IndexOutOfBoundsException.class,
                () -> matrice.set(0, DIM_COLONNE, "X"));
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void clearVideLaMatriceEtRemetLeCompteurAZero(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.set(0, 0, "A");
        matrice.set(3, 5, "B");

        matrice.clear();

        assertEquals(0, matrice.getNbElement());
        assertEquals(matrice.get(0, 0), VALEUR_HABITUELLE_PAR_DEFAUT);
        assertEquals(matrice.get(DIM_LIGNE - 1, DIM_COLONNE - 1), VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void fillWithRemplitTouteLaMatrice(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.fillWith("X");

        assertEquals("X", matrice.get(0, 0));
        assertEquals("X", matrice.get(DIM_LIGNE - 1, DIM_COLONNE - 1));
        assertEquals(DIM_LIGNE * DIM_COLONNE, matrice.getNbElement());
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void fillWithValeurHabituelleVideTout(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

        matrice.set(0, 0, "A");

        matrice.fillWith(VALEUR_HABITUELLE_PAR_DEFAUT);

        assertEquals(0, matrice.getNbElement());
        assertEquals(matrice.get(2, 3), VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    @ParameterizedTest
    @EnumSource(TypeImplementationMatrice.class)
    void copyAjusteDimensionsEtElements(TypeImplementationMatrice typeDataStructure) {
        matrice = Matrice.CreerMatrice(DIM_LIGNE, DIM_COLONNE, typeDataStructure);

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
    }
}