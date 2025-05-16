package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.TypeArgumentIncorrectException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.SemantiqueException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.NombreArgumentIncorrectException;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

public class AppelFonction implements Argument, Visitable {
    private List<Argument> arguments;
    private NomFonction nomFonction;

    public AppelFonction(NomFonction nomFonction, Collection<Argument> arguments) {
        this.nomFonction = nomFonction;
        this.arguments = new ArrayList<Argument>(arguments);
    }

    public List<Argument> getArguments(){
        return List.copyOf(this.arguments);
    }

    public NomFonction getNomFonction(){
        return this.nomFonction;
    }

    public void accepter(Visiteur v) throws SemantiqueException {
        switch(this.getNomFonction()){
            case NomFonction.MONDE:
                this.checkParametres(this.getArguments(), 1, true,  Texte.class);
                break;
            case NomFonction.PIECE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, Texte.class);
                break;
            case NomFonction.PORTE:
                if (this.getArguments().size() == 4) {
                    this.checkParametres(this.getArguments(), 4, true, ID.class, Texte.class, ID.class, ID.class);
                } else if (this.getArguments().size() == 5) {
                    this.checkParametres(this.getArguments(), 5, true, ID.class, Texte.class, ID.class, ID.class, AppelFonction.class);
                } else {
                    throw new NombreArgumentIncorrectException(String.format(
                        "%d arguments au lieu de 4 ou 5 pour porte(...)",
                        this.getArguments().size()
                    ));
                }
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
                this.checkParametres(this.getArguments(), 2, true, ID.class, ID.class);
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

    public void checkParametres(Collection<Argument> args,
                                int nbParam, Boolean nbFixeParam,
                                Class<?>... typesAttendus) throws SemantiqueException {
        List<Argument> listArgs = new ArrayList<>(args);

        if ((nbFixeParam && listArgs.size() != nbParam) || listArgs.size() < nbParam) {
            throw new NombreArgumentIncorrectException(String.format("%d arguments au lieu de %d",
                                                                    listArgs.size(), nbParam));
        }

        for (int i = 0; i < nbParam; i++) {
            if (!typesAttendus[i].isInstance(listArgs.get(i))) {
                throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                                    typesAttendus[i].toString(),
                                                                    listArgs.get(i).getClass().toString()));
            }
        }

        if (!nbFixeParam) {
            for (int i = nbParam; i < listArgs.size(); i++) {
                if (!typesAttendus[typesAttendus.length - 1].isInstance(listArgs.get(i))) {
                    throw new TypeArgumentIncorrectException(String.format("Type incorrect \n attendu : %s\n donné : %s",
                                                                        typesAttendus[typesAttendus.length - 1].toString(),
                                                                        listArgs.get(i).getClass().toString()));
                }
            }
        }
    }
}
