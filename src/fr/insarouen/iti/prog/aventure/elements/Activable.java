package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

/**
 * Interface des fonctions d'activation
 * @see Objet
 */
public interface Activable {
    /**
     * Methode d'activation.
     * @exception ActivationException Levée si Activation impossible.
     */
    public void activer() throws ActivationException;

    /**
     * Methode d'activation.
     * @param o Objet associé à l'activation.
     * @exception ActivationException Levée si Activation impossible.
     */
    public void activerAvec(Objet o) throws ActivationException;

    /**
     * Methode permettant de savoir si une Entite est activable avec l'Objet renseigné.
     * @param o Objet associé à l'activation.
     * @return Boolean
     */
    public boolean activableAvec(Objet o);
} 