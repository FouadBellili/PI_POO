package fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique;

import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.AnalyseurSemantiqueException;

public class TypeArgumentIncorrectException extends AnalyseurSemantiqueException {

    /**
     * Constructeur avec message d'erreur et cause
     * @param message Chaine de caractères explicitant l'erreur
     * @param cause Throwable de la cause de l'exception
    */
    public TypeArgumentIncorrectException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur
     * @param message Chaine de caractères explicitant l'erreur
    */
    public TypeArgumentIncorrectException(String message) {
        super(message);
    }

    /**
     * Constructeur par défaut
    */
    public TypeArgumentIncorrectException(){
        super();
    }
}