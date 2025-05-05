package fr.insarouen.iti.prog.aventure;

/**
 * Exception levée si on essaye d'ajouter une Entite dans un Monde où 
 * le nom de l'Entite est déjà utilisé.
 * Cette exception permet de lever les ambigüité lors de l'appel des Entite.
 * @see MondeException
 * @see Monde
 */


public class NomDEntiteDejaUtiliseDansLeMondeException extends MondeException{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public NomDEntiteDejaUtiliseDansLeMondeException(String message, Throwable cause){
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public NomDEntiteDejaUtiliseDansLeMondeException(String message){
        super(message);
    }

    /**
     * Constructeur par défaut.
     */
    public NomDEntiteDejaUtiliseDansLeMondeException(){
        super();
    }
}