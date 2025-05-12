package fr.insarouen.iti.prog.aventure.data.compil.arbreSyntaxiqueAbstrait;

public class Texte implements Argument{
    private String texte;

    public Texte(String texte){
        this.texte = texte;
    }

    public String getTexte(){
        return this.texte;
    }
}
