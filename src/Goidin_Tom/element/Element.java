package Goidin_Tom.element;

import java.util.Objects;

public class Element implements Comparable<Element>
{
    private Position position;
    private Object valeur;

    public Element(Position position, Object valeur) {
        this.position = position;
        this.valeur = valeur;
    }

    public Element(int ligne, int colonne, Object valeur)
    {
        this.position = new Position(ligne, colonne);
        this.valeur=valeur;
    }

    public Object getValeur() {
        return valeur;
    }

    public void setValeur(Object valeur) {
        this.valeur = valeur;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Element element = (Element) o;
        return Objects.equals(position, element.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position);
    }


    @Override
    public int compareTo(Element o)
    {
        return this.position.compareTo(o.position);
    }
}
