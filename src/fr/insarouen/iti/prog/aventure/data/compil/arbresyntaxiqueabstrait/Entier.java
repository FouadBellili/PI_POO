package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

public class Entier implements Argument{
    private int valeur;

    public Entier(int valeur) {
        this.valeur = valeur;
    }

    public int getValeur(){
        return this.valeur;
    }
}
