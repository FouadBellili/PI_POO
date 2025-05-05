package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Exception levée pour toutes les exceptions liées aux ElementStructurel.
 * Exception mère des exceptions relatives aux ElementStructurel.
 * @see ITIAventureException
 * @see ElementStructurel
 */

public class ElementStructurelException extends ITIAventureException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ElementStructurelException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ElementStructurelException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ElementStructurelException(){
        super();
    }
}