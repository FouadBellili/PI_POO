package fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique;

import java.lang.Exception;

public class AnalyseurSemantiqueException extends Exception {

    /**
     * Constructeur avec message d'erreur et cause
     * @param message Chaine de caractères explicitant l'erreur
     * @param cause Throwable de la cause de l'exception
    */
    public AnalyseurSemantiqueException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur
     * @param message Chaine de caractères explicitant l'erreur
    */
    public AnalyseurSemantiqueException(String message) {
        super(message);
    }

    /**
     * Constructeur par défaut
    */
    public AnalyseurSemantiqueException(){
        super();
    }
}