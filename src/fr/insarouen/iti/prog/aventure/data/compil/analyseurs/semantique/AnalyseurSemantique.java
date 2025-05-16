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
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.SemantiqueException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.NombreArgumentIncorrectException;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant l'analyseur Sémantique
 */

public class Semantique {

    /**
     * Constructeur à partir d'un AST. Il peut retourner l'erreur SemantiqueException.
     * @see SemantiqueException.
     * @param ast un Config représentant l'AST.
     */
    public Semantique(Config ast) throws SemantiqueException{
        Collection<Affectation> affectations = ast.getAffectations();
        
        for (Affectation aff : affectations){
            this.analyseAffectation(aff.getAppel());
        }
    }

    public void accepter(Visiteur v) throws SemantiqueException {
        switch(this.getNomFonction()){
            case NomFonction.MONDE:
                this.checkParametres(this.getArguments(), 1, true,  ID.class);
                break;
            case NomFonction.PIECE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, Texte.class);
                break;
            case NomFonction.PORTE:
                this.checkParametres(this.getArguments(), 5, true, ID.class, Texte.class, ID.class, ID.class, AppelFonction.class);
                break;
            case NomFonction.HUMAIN:
                this.checkParametres(this.getArguments(), 5, false, ID.class, Texte.class, Entier.class, Entier.class, ID.class, ID.class);
                break;
            case NomFonction.PIEDDEBICHE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, Texte.class);
                break;
            case NomFonction.SERRURE:
                this.checkParametres(this.getArguments(), 1, true, ID.class);
                break;
            case NomFonction.CLE:
                this.checkParametres(this.getArguments(), 1, true, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_DANS_PIECE:
                this.checkParametres(this.getArguments(), 3, true, Etat.class, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS:
                this.checkParametres(this.getArguments(), 3, false, Etat.class, ID.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_MORT:
                this.checkParametres(this.getArguments(), 2, true, Etat.class, ID.class);
                break;
            case NomFonction.CDF_VIVANT_POSSEDE_OBJETS:
                this.checkParametres(this.getArguments(), 3, true, Etat.class, ID.class);
                break;
            case NomFonction.CONJONCTION_CDF:
                this.checkParametres(this.getArguments(), 2, false, Etat.class, ID.class);
                break;
            default:
                break;
        }
    }

    // public void checkParametres(Collection<Argument> args, int nbParam, Class<?>... typesAttendus) throws SemantiqueException {
    //     List<Argument> listArgs = new ArrayList<Argument>(args);
        
    //     if (listArgs.size() == nbParam){
    //         throw new NombreArgumentIncorrectException(String.format("%d arguments au lieu de %d",
    //                                                     listArgs.size(), nbParam));
    //     }

    //     for (int i = 0; i<listArgs.size(); i++){
    //         if (typesAttendus[i].isInstance(listArgs.get(i))){
    //         throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
    //                                                 typesAttendus[i].toString(),
    //                                                 listArgs.get(i).getClass().toString()));
    //     }
    //     }
    // }

    public void checkParametres(Collection<Argument> args, int nbParam, Boolean nbFixeParam, Class<?>... typesAttendus)
                                    throws SemantiqueException {
        List<Argument> listArgs = new ArrayList<Argument>(args);

        if ((nbFixeParam && listArgs.size() != nbParam) || listArgs.size() <= nbParam){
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
        if (!nbFixeParam){
            for (int i = nbParam; i<listArgs.size(); i++){
                if (typesAttendus[typesAttendus.length -1].isInstance(listArgs.get(i))){
                throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                        typesAttendus[typesAttendus.length -1].toString(),
                                                        listArgs.get(i).getClass().toString()));
                }
            }
        }
    }
}