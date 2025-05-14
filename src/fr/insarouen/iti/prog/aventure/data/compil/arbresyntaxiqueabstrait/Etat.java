package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

public class Etat implements Argument{
    private String valeur;

    public Etat(String valeur){
        this.valeur = valeur;
    }

    public String getValeur(){
        return this.valeur;
    }

}