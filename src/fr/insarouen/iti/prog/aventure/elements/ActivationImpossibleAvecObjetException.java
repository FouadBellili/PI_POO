package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

/**
 * Exception levée pour toutes Activation impossible avec un Objet.
 * @see ActivationImpossibleException
 * @see Objet
 */

public class ActivationImpossibleAvecObjetException extends ActivationImpossibleException{

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public ActivationImpossibleAvecObjetException(String message){
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public ActivationImpossibleAvecObjetException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public ActivationImpossibleAvecObjetException(){
        super();
    }
}