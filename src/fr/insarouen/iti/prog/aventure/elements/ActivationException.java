package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Exception levée pour toutes les exceptions liées aux Activation.
 * Exception mère des exceptions relatives aux Activation.
 * @see ITIAventureException
 */

public class ActivationException extends ITIAventureException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ActivationException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ActivationException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ActivationException(){
        super();
    }
}