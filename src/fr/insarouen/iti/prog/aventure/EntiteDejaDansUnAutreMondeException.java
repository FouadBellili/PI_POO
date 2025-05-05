package fr.insarouen.iti.prog.aventure; 

/**
 * Exception levée si on essaye d'ajouter une Entite dans un monde alors que son attribut Entite.monde
 * n'est pas le Monde dans lequel on essaye de l'ajouter.
 * @see MondeException
 * @see Monde
 */

public class EntiteDejaDansUnAutreMondeException extends MondeException{

    /**
     * Constructeur avec message d'erreur et une cause.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     * @param cause La cause sous-jacente de l'exception.
     */
    public EntiteDejaDansUnAutreMondeException(String message, Throwable cause){
        super(message, cause);
    }
    
    /**
     * Constructeur avec message d'erreur.
     * @param message Le message d'erreur détaillant la cause de l'exception.
     */
    public EntiteDejaDansUnAutreMondeException(String message){
        super(message);
    }

    /**
     * Constructeur par défaut
     */
    public EntiteDejaDansUnAutreMondeException(){
        super();
    }
}