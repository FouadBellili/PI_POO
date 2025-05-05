package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.ActivationException;

/**
 * Exception levée pour toutes Activation impossible.
 * @see ActivationException
 */

public class ActivationImpossibleException extends ActivationException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ActivationImpossibleException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ActivationImpossibleException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ActivationImpossibleException(){
        super();
    }
}