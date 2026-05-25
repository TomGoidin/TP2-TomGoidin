package Goidin_Tom;
/**
 420-266-H26 – POO II
 TP2 – Map et Set
 Nom : Goidin
 Prénom: Tom
 */

public abstract class MatriceCreuseBase implements iMatriceCreuse
{
    protected int ligne;
    protected int colonne;
    protected int element;

    public MatriceCreuseBase(int lignes, int colonnes) {
        this.ligne = lignes;
        this.colonne = colonnes;
        this.element = 0;
    }

    @Override
    public int getDimLigne() {
        return ligne;
    }

    @Override
    public int getDimColonne() {
        return colonne;
    }

    @Override
    public int getNbElement() {
        return element;
    }

    public void exception(int ligne, int colonne) {
        if (ligne < 0 || ligne >= this.ligne || colonne < 0 || colonne >= this.colonne) {
            throw new IndexOutOfBoundsException();
        }
    }
}

