package fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique;

import java.lang.Exception;

public class SemantiqueException extends Exception {

    /**
     * Constructeur avec message d'erreur et cause
     * @param message Chaine de caractères explicitant l'erreur
     * @param cause Throwable de la cause de l'exception
    */
    public SemantiqueException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur
     * @param message Chaine de caractères explicitant l'erreur
    */
    public SemantiqueException(String message) {
        super(message);
    }

    /**
     * Constructeur par défaut
    */
    public SemantiqueException(){
        super();
    }
}