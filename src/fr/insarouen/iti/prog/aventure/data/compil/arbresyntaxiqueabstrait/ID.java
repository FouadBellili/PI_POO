package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

public class ID implements Argument {
    private String nom;

    public ID(String nom){
        this.nom = nom;
    }

    public String getNom(){
        return this.nom;
    }
}
