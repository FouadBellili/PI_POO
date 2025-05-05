package fr.insarouen.iti.prog.aventure.elements.vivants; 

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Exception levée pour toutes les exceptions liées aux Vivant.
 * Exception mère des exceptions relatives aux Vivant.
 * @see ITIAventureException
 * @see Vivant
 */


public class VivantException extends ITIAventureException{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public VivantException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public VivantException(String message){
        super(message);
    }

    /**
     * Constructeur pa défaut.
     */
    public VivantException(){
        super();
    }
}