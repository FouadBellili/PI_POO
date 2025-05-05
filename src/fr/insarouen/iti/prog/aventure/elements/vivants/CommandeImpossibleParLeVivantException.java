package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.elements.vivants.InvocationTargetException;

/**
 * Classe des exceptions levées pour les commandes qui ne sont pas executable par le Joueur.
 * @see JoueurHumain
 */
public class CommandeImpossibleParLeVivantException extends InvocationTargetException {

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public CommandeImpossibleParLeVivantException(String message) {
        super(message);
    }

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public CommandeImpossibleParLeVivantException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur par défaut.
     */
    public CommandeImpossibleParLeVivantException(){
        super();
    }
}