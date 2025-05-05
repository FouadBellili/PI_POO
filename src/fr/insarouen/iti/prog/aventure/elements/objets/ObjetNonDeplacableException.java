package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.objets.ObjetException;

/**
 * Exception levée si on tente de déplacer un Objet non déplaçable.
 * @see ObjetException
 * @see Objet
 */


public class ObjetNonDeplacableException extends ObjetException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ObjetNonDeplacableException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ObjetNonDeplacableException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ObjetNonDeplacableException(){
        super();
    }
}