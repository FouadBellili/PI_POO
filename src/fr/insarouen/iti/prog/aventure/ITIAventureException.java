package fr.insarouen.iti.prog.aventure; 

/**
 * Exception levée pour toutes les exceptions liées au programme ITI Aventure.
 * Exception mère des exceptions liées au programme ITI Aventure.
 * @see Exception
 */

public class ITIAventureException extends Exception{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ITIAventureException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ITIAventureException(String message){
        super(message);
    }

    /**
     * Constructeur par défaut.
     */
    public ITIAventureException(){
        super();
    }
}