package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

/**
 * Représente un identifiant dans l'arbre syntaxique abstrait.
 *
 * Cette classe implémente l'interface {@link Argument} et encapsule un nom sous forme de chaîne.
 * Un {@code ID} est utilisé pour nommer des entités comme des objets, des pièces, etc.
 */
public class ID implements Argument {

    /** Le nom de l'identifiant. */
    private String nom;

    /**
     * Construit un nouvel identifiant avec le nom donné.
     *
     * @param nom la chaîne représentant le nom de l'identifiant.
     */
    public ID(String nom){
        this.nom = nom;
    }

    /**
     * Retourne le nom de l'identifiant.
     *
     * @return le nom sous forme de chaîne.
     */
    public String getNom(){
        return this.nom;
    }
}
