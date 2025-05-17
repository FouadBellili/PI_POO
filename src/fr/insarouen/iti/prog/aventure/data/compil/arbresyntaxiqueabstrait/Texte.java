package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

/**
 * Classe représentant un argument de type texte
 * utilisé dans l'arbre syntaxique abstrait.
 */
public class Texte implements Argument {
    private String texte;

    /**
     * Constructeur avec le texte associé.
     * @param texte Le contenu textuel de cet argument.
     */
    public Texte(String texte) {
        this.texte = texte;
    }

    /**
     * Accesseur du texte.
     * @return Le contenu textuel.
     */
    public String getTexte() {
        return this.texte;
    }
}
