package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurelException;

/**
 * Exception levée pour toutes les exceptions liées aux Piece.
 * Exception mère des exceptions relatives aux Piece.
 * @see ElementStructurelException
 * @see Piece
 */

public class PieceException extends ElementStructurelException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public PieceException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public PieceException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public PieceException(){
        super();
    }
}