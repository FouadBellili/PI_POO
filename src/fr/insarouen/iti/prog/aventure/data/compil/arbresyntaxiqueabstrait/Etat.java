package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

/**
 * Représente un état (sous forme de chaîne de caractères) dans l'arbre syntaxique abstrait.
 *
 * Cette classe implémente {@link Argument} et encapsule une valeur de type {@code String},
 * généralement utilisée pour exprimer un état logique dans les conditions de fin du jeu.
 */
public class Etat implements Argument {

    /** La valeur de l'état, typiquement une chaîne descriptive comme "succes", "echec", "en cours". */
    private String valeur;

    /**
     * Construit un nouvel objet {@code Etat} avec la valeur spécifiée.
     *
     * @param valeur la chaîne représentant l'état.
     */
    public Etat(String valeur) {
        this.valeur = valeur;
    }

    /**
     * Retourne la valeur de l'état.
     *
     * @return la chaîne représentant cet état.
     */
    public String getValeur() {
        return this.valeur;
    }
}
