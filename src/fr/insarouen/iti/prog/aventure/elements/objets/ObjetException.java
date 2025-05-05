package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Exception levée pour toutes les exceptions liées aux Objet.
 * Exception mère des exceptions relatives aux Objet.
 * @see ITIAventureException
 * @see Objet
 */

public class ObjetException extends ITIAventureException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ObjetException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ObjetException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ObjetException(){
        super();
    }
}