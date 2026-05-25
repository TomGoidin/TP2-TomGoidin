package Goidin_Tom;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

public interface iMatriceCreuse {
   /**
    * C'est la valeur par défaut d'une matrice creuse. Celle que ne conserve pas.
    */
   public static final Object VALEUR_HABITUELLE_PAR_DEFAUT = null;

   /**
    * Récupère la donnée à la ligne et la colonne spécifiées.
    * Si aucune donnée n'est présente à cet emplacement, retourne la valeur habituelle de la matrice.
    * @param ligne
    * @param colonne
    * @return la donnée à la ligne et la colonne spécifiées, ou la valeur habituelle si aucune donnée n'est présente
    * @throws IndexOutOfBoundsException si les indices sont hors limites
    */
   Object get(int ligne, int colonne);

    /**
    * Placer une donnée à la ligne et colonne spécifiée.
    * Cette méthode s'assure de conserver toutes les données à l'exception des données égale à la valeur habituelle.
    * @param ligne
    * @param colonne
    * @param data La donnée à placer dans la matrice.
    *             Naturellement, si data est égal à la valeur habituelle de la matrice, cela signifie que la cellule doit être considérée comme vide.
    */
   void set(int ligne, int colonne, Object data);

    /**
    * Efface toutes les données de la matrice.
    * Une fois cette méthode appelée, la matrice doit être considérée comme vide,
    * c'est-à-dire que toutes les cellules doivent être considérées comme contenant
    * la valeur habituelle de la matrice.
    */
   void clear();

    /**
    * Remplir toutes les cellules de la matrice avec l'objet spécifié.
    * @param data l'objet spécifié qui doit être placé dans toutes les cellules de la matrice.
    *             Naturellement, si data est égal à la valeur habituelle de la matrice, cela signifie que toutes les cellules doivent être considérées comme vides.
    */
    void fillWith(Object data);

    /**
    * Copie toutes les données de la matrice spécifiée dans cette matrice.
    * Les dimensions de la matrice sont ajustées avec la matrice spécifiée en paramètre
    * @param matrice
     */
   void copy(iMatriceCreuse matrice);

   /**
    * @return le nombre de lignes de la matrice
    */
   int getDimLigne();

    /**
     * @return le nombre de colonnes de la matrice
    */
   int getDimColonne();

   /**
    * Retourne le nombre d'éléments non vides (différents de la valeur habituelle) dans la matrice.
     * Cette méthode est utilisée pour évaluer l'efficacité de la matrice creuse.
     * Plus ce nombre est petit, plus la matrice est efficace en termes de mémoire.
     * @return le nombre d'éléments non vides (différents de la valeur habituelle) dans la matrice
    */
   int getNbElement();
}
