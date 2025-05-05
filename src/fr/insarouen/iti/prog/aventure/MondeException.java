package fr.insarouen.iti.prog.aventure; 

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Exception levée pour toutes les exceptions liées aux Monde.
 * Exception mère des exceptions relatives aux Monde.
 * @see ITIAventureException
 * @see Monde
 */

public class MondeException extends ITIAventureException{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public MondeException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */ 
    public MondeException(String message){
        super(message);
    }

    /**
     * Constructeur par défaut.
     */
    public MondeException(){
        super();
    }
}