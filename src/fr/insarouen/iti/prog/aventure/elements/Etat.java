package fr.insarouen.iti.prog.aventure.elements;

/**
 * Enumeration des Etat possible d'une Entite
 */
public enum Etat {
    /**
     * Indique que l'Entite est fermée (Ex: Porte)
     */
    FERME,
    /**
     * Indique que l'Entite est ouverte (Ex: Porte)
     */
    OUVERT,
    // /**
    //  * Indique que l'Entite est une case (?)
    //  */
    // CASE,
    /**
     * Indique que l'Entite est verrouillée (Ex: Coffre)
     */
    VERROUILLE,
    /**
     * Indique que l'Entite est déverrouillée (Ex: Coffre)
     */
    DEVERROUILLE;
}