package fr.insarouen.iti.prog.aventure.elements.vivants; 

import fr.insarouen.iti.prog.aventure.elements.vivants.VivantException;

/**
 * Exception levée si on essaye d'acceder à l'instance d'un Objet qu'un Vivant ne possède pas
 * à partir de ce Vivant.
 * @see VivantException
 */

public class ObjetNonPossedeParLeVivantException extends VivantException{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ObjetNonPossedeParLeVivantException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ObjetNonPossedeParLeVivantException(String message){
        super(message);
    }

    /**
     * Constructeur par défaut
     */
    public ObjetNonPossedeParLeVivantException(){
        super();
    }
}