package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

/**
 * Représente un argument entier dans l'arbre syntaxique abstrait.
 *
 * Cette classe implémente {@link Argument} et encapsule une valeur entière utilisée
 * comme paramètre dans les appels de fonction de la configuration du jeu.
 */
public class Entier implements Argument {

    /** Valeur entière encapsulée. */
    private int valeur;

    /**
     * Construit un nouvel argument entier avec la valeur spécifiée.
     *
     * @param valeur la valeur entière à encapsuler.
     */
    public Entier(int valeur) {
        this.valeur = valeur;
    }

    /**
     * Retourne la valeur entière de cet argument.
     *
     * @return la valeur entière.
     */
    public int getValeur() {
        return this.valeur;
    }
}
