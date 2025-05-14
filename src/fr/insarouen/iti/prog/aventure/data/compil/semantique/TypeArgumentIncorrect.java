package fr.iti.insarouen.prog.aventure.data.compil.analyseurs.semantique;

import fr.iti.insarouen.prog.aventure.data.compil.analyseurs.semantique.AnalyseSemantiqueException;

public class TypeArgumentIncorrect extends AnalyseSemantiqueException {

    /**
     * Constructeur avec message d'erreur et cause
     * @param message Chaine de caractères explicitant l'erreur
     * @param cause Throwable de la cause de l'exception
    */
    public TypeArgumentIncorrect(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructeur avec message d'erreur
     * @param message Chaine de caractères explicitant l'erreur
    */
    public TypeArgumentIncorrect(String message) {
        super(message);
    }

    /**
     * Constructeur par défaut
    */
    public TypeArgumentIncorrect(){
        super();
    }
}