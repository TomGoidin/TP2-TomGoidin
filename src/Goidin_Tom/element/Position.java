package Goidin_Tom.element;

import java.util.Objects;

public class Position implements Comparable<Position>
{
    private int ligne;
    private int colonne;

    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Position postion = (Position) o;
        return ligne == postion.ligne && colonne == postion.colonne;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(ligne, colonne);
    }

    @Override
    public int compareTo(Position o)
    {
        if(this.ligne != o.ligne)
        {
            return this.ligne - o.ligne;
        }
        return this.colonne - o.colonne;
    }
}
