package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Classe des exception levée lorsqu'une commande ne peut pas être réalisée car il n'y a pas d'objet cible.
 */
public class InvocationTargetException extends ITIAventureException {

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public InvocationTargetException(String message) {
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public InvocationTargetException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public InvocationTargetException(){
        super();
    }
}