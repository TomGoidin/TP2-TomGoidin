package Goidin_Tom;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

/**
 * Sauver les données dans un tableau d'objets 2D.
 * Attention : ceci ne sera jamais une matrice creuse.
 * Même les valeurs habituelles sont stockés.
 * Tableau2D ne passera jamais les tests sur une matrice creuse qui impliquent la méthode :
 * <code>public int getNbElement()</>
 */
public class Tableau2D implements iMatriceCreuse {
    private Object valeurHabituelle;
    private Object[][] tableau;
    private int dimLigne;
    private int dimColonne;


    public Tableau2D(int dimLigne, int dimColonne) {
        this(dimLigne, dimColonne, VALEUR_HABITUELLE_PAR_DEFAUT);
    }

    public Tableau2D(int dimLigne, int dimColonne, Object valeurHabituelle) {
        this.dimLigne = dimLigne;
        this.dimColonne = dimColonne;
        this.valeurHabituelle = valeurHabituelle;
        this.tableau = new Object[dimLigne][dimColonne];

        for (int i = 0; i < dimLigne; i++) {
            for (int j = 0; j < dimColonne; j++) {
                tableau[i][j] = valeurHabituelle;
            }
        }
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
        if (ligne < 0 || ligne >= dimLigne || colonne < 0 || colonne >= dimColonne) {
            throw new IndexOutOfBoundsException("Indices hors limites");
        }

        return tableau[ligne][colonne];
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
        tableau[ligne][colonne] = data;
    }

    /**
     * Efface toutes les données de la matrice.
     * Une fois cette méthode appelée, la matrice doit être considérée comme vide,
     * c'est-à-dire que toutes les cellules doivent être considérées comme contenant
     * la valeur habituelle de la matrice.
     */
    @Override
    public void clear() {
        for (int i = 0; i < dimLigne; i++)
        {
            for (int j = 0; j < dimColonne; j++)
            {
                tableau[i][j] = valeurHabituelle;
            }
        }
    }

    /**
     * Remplir toutes les cellules de la matrice avec l'objet spécifié.
     *
     * @param data l'objet spécifié qui doit être placé dans toutes les cellules de la matrice.
     *             Naturellement, si data est égal à la valeur habituelle de la matrice, cela signifie que toutes les cellules doivent être considérées comme vides.
     */
    @Override
    public void fillWith(Object data) {
        for (int i = 0; i < dimLigne; i++) {
            for (int j = 0; j < dimColonne; j++) {
                tableau[i][j] = data;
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
    public void copy(iMatriceCreuse matrice)
    {
        this.dimLigne = matrice.getDimLigne();
        this.dimColonne = matrice.getDimColonne();
        this.tableau = new Object[dimLigne][dimColonne];
        for (int i = 0; i < dimLigne; i++) {
            for (int j = 0; j < dimColonne; j++) {
                tableau[i][j] = matrice.get(i, j);
            }
        }
    }

    /**
     * @return le nombre de lignes de la matrice
     */
    @Override
    public int getDimLigne()
    {
        return dimLigne;
    }

    /**
     * @return le nombre de colonnes de la matrice
     */
    @Override
    public int getDimColonne()
    {
        return dimColonne;
    }

    /**
     * Retourne le nombre d'éléments non vides (différents de la valeur habituelle) dans la matrice.
     * Cette méthode est utilisée pour évaluer l'efficacité de la matrice creuse.
     * Plus ce nombre est petit, plus la matrice est efficace en termes de mémoire.
     *
     * @return le nombre d'éléments non vides (différents de la valeur habituelle) dans la matrice
     */
    @Override
    public int getNbElement() {
        //Dans le cas d'une matrice, elle ne peut pas être creuse : on conserve toujours nbLigne x nbDeColonne
        //Tableau2D ne passera jamais les tests sur une matrice creuse qui impliquent cette méthode.
        return getDimLigne() * getDimColonne();
    }
}
