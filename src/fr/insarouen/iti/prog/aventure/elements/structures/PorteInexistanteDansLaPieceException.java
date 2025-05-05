package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.structure.PieceException;

/**
 * Exception levée pour une Porte fermee.
 * @see Porte
 */

public class PorteInexistanteDansLaPieceException extends PieceException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public PorteInexistanteDansLaPieceException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public PorteInexistanteDansLaPieceException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public PorteInexistanteDansLaPieceException(){
        super();
    }
}