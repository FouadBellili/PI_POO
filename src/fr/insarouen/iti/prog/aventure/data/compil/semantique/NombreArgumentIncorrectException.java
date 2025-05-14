package fr.iti.insarouen.prog.aventure.data.compil.analyseurs.semantique;

import fr.iti.insarouen.prog.aventure.data.compil.analyseurs.semantique.AnalyseSemantiqueException;

public class NombreArgumentIncorrectException extends AnalyseSemantiqueException {

    /**
     * Constructeur avec message d'erreur et cause
     * @param message Chaine de caractères explicitant l'erreur
     * @param cause Throwable de la cause de l'exception
    */
    public NombreArgumentIncorrectException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur
     * @param message Chaine de caractères explicitant l'erreur
    */
    public NombreArgumentIncorrectException(String message) {
        super(message);
    }

    /**
     * Constructeur par défaut
    */
    public NombreArgumentIncorrectException(){
        super();
    }
}