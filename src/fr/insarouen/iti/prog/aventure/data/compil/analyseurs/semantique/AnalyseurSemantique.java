package fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique;

import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Affectation;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.AppelFonction;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Argument;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Config;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Etat;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Entier;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.ID;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.NomFonction;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Texte;

import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.TypeArgumentIncorrectException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.AnalyseurSemantiqueException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.NombreArgumentIncorrectException;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant l'analyseur Sémantique
 */

public class AnalyseurSemantique {

    /**
     * Constructeur à partir d'un AST. Il peut retourner l'erreur AnalyseurSemantiqueException.
     * @see AnalyseurSemantiqueException.
     * @param ast un Config représentant l'AST.
     */
    public AnalyseurSemantique(Config ast) throws AnalyseurSemantiqueException{
        Collection<Affectation> affectations = ast.getAffectations();
        
        for (Affectation aff : affectations){
            this.analyseAffectation(aff.getAppel());
        }
    }

    public void analyseAffectation(AppelFonction appel) throws AnalyseurSemantiqueException {
        switch(appel.getNomFonction()){
            case NomFonction.MONDE:
                checkParametres(appel.getArguments(), 1, ID.class);
                break;
            case NomFonction.PIECE:
                checkParametres(appel.getArguments(), 2, ID.class, Texte.class);
                break;
            case NomFonction.PORTE:
                checkParametres(appel.getArguments(), 5, ID.class, Texte.class, ID.class, ID.class, AppelFonction.class);
                break;
            case NomFonction.HUMAIN:
                checkParametresIndef(appel.getArguments(), 5, ID.class, Texte.class, Entier.class, Entier.class, ID.class, ID.class);
                break;
            case NomFonction.PIEDDEBICHE:
                checkParametres(appel.getArguments(), 2, ID.class, Texte.class);
                break;
            case NomFonction.SERRURE:
                checkParametres(appel.getArguments(), 1, ID.class);
                break;
            case NomFonction.CLE:
                checkParametres(appel.getArguments(), 1, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_DANS_PIECE:
                checkParametres(appel.getArguments(), 3, Etat.class, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS:
                checkParametresIndef(appel.getArguments(), 3, Etat.class, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_MORT:
                checkParametres(appel.getArguments(), 2, Etat.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_POSSEDE_OBJETS:
                checkParametresIndef(appel.getArguments(), 3, Etat.class, ID.class);
                break;
            case NomFonction.CONJONCTION_CDF:
                checkParametresIndef(appel.getArguments(), 2, Etat.class, ID.class);
                break;
            default:
                break;
        }
    }

    public void checkParametres(Collection<Argument> args, int nbParam, Class<?>... typesAttendus) throws AnalyseurSemantiqueException {
        List<Argument> listArgs = new ArrayList<Argument>(args);
        
        if (listArgs.size() == nbParam){
            throw new NombreArgumentIncorrectException(String.format("%d arguments au lieu de %d",
                                                        listArgs.size(), nbParam));
        }

        for (int i = 0; i<listArgs.size(); i++){
            if (typesAttendus[i].isInstance(listArgs.get(i))){
            throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                    typesAttendus[i].toString(),
                                                    listArgs.get(i).getClass().toString()));
        }
        }
    }

    public void checkParametresIndef(Collection<Argument> args, int nbParam, Class<?>... typesAttendus)
                                    throws AnalyseurSemantiqueException {
        List<Argument> listArgs = new ArrayList<Argument>(args);

        if (listArgs.size() >= nbParam){
            throw new NombreArgumentIncorrectException(String.format("%d arguments au lieu de ",
                                                        listArgs.size(), nbParam));
        }
        for (int i = 0; i<nbParam; i++){
            if (typesAttendus[i].isInstance(listArgs.get(i))){
            throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                    typesAttendus[i].toString(),
                                                    listArgs.get(i).getClass().toString()));
            }
        }
        for (int i = nbParam; i<listArgs.size(); i++){
            if (typesAttendus[typesAttendus.length -1].isInstance(listArgs.get(i))){
            throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                    typesAttendus[typesAttendus.length -1].toString(),
                                                    listArgs.get(i).getClass().toString()));
            }
        }
    }
}