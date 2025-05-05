package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.structure.PieceException;

/**
 * Exception levée si on essaye d'acceder à l'instance d'un Objet qui n'est pas présent dans la Piece
 * à partir de cette Piece.
 * @see PieceException
 */

public class ObjetAbsentDeLaPieceException extends PieceException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ObjetAbsentDeLaPieceException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ObjetAbsentDeLaPieceException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ObjetAbsentDeLaPieceException(){
        super();
    }
}