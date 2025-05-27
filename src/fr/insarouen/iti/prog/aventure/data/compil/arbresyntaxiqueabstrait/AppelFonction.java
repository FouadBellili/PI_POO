package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.TypeArgumentIncorrectException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.SemantiqueException;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.NombreArgumentIncorrectException;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

/**
 * Représente un appel de fonction dans l'arbre syntaxique abstrait.
 * Un appel de fonction contient un nom de fonction et une liste d'arguments.
 * Il peut également être utilisé comme argument d'autres appels de fonction.
 *
 * Cette classe effectue aussi une vérification sémantique des appels
 * via la méthode {@code accepter}, selon les signatures connues des fonctions.
 */
public class AppelFonction implements Argument, Visitable {

    /** Liste des arguments passés à la fonction. */
    private List<Argument> arguments;

    /** Nom de la fonction appelée. */
    private NomFonction nomFonction;

    /**
     * Construit un nouvel appel de fonction avec un nom et une collection d'arguments.
     *
     * @param nomFonction Nom de la fonction à appeler.
     * @param arguments Arguments à fournir à la fonction.
     */
    public AppelFonction(NomFonction nomFonction, Collection<Argument> arguments) {
        this.nomFonction = nomFonction;
        this.arguments = new ArrayList<>(arguments);
    }

    /**
     * Retourne la liste des arguments fournis à la fonction.
     *
     * @return Liste immuable des arguments.
     */
    public List<Argument> getArguments() {
        return List.copyOf(this.arguments);
    }

    /**
     * Retourne le nom de la fonction appelée.
     *
     * @return Nom de la fonction.
     */
    public NomFonction getNomFonction() {
        return this.nomFonction;
    }

    /**
     * Accepte un visiteur dans le cadre du patron Visiteur.
     * Effectue également une vérification sémantique des arguments
     * selon le nom de la fonction appelée.
     *
     * @param v Le visiteur.
     * @throws SemantiqueException En cas d'erreur sémantique : nombre ou type incorrect d'arguments.
     */
    @Override
    public void accepter(Visiteur v) throws SemantiqueException {
        switch (this.getNomFonction()) {
            case MONDE:
                this.checkParametres(this.getArguments(), 1, true, Texte.class);
                break;
            case PIECE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, Texte.class);
                break;
            case PORTE:
                if (this.getArguments().size() == 4) {
                    this.checkParametres(this.getArguments(), 4, true, ID.class, Texte.class, ID.class, ID.class);
                } else if (this.getArguments().size() == 5) {
                    this.checkParametres(this.getArguments(), 5, true, ID.class, Texte.class, ID.class, ID.class, AppelFonction.class);
                } else {
                    throw new NombreArgumentIncorrectException(String.format(
                        "%d arguments au lieu de 4 ou 5 pour porte(...)", this.getArguments().size()));
                }
                break;
            case HUMAIN:
                this.checkParametres(this.getArguments(), 5, false, ID.class, Texte.class, Entier.class, Entier.class, ID.class, ID.class);
                break;
            case PIEDDEBICHE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, Texte.class);
                break;
            case SERRURE:
                this.checkParametres(this.getArguments(), 1, true, ID.class);
                break;
            case CLE:
                this.checkParametres(this.getArguments(), 2, true, ID.class, ID.class);
                break;
            case CDF_VIVANT_DANS_PIECE:
                this.checkParametres(this.getArguments(), 3, true, Etat.class, ID.class, ID.class);
                break;
            case CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS:
                this.checkParametres(this.getArguments(), 3, false, Etat.class, ID.class, ID.class);
                break;
            case CDF_VIVANT_MORT:
                this.checkParametres(this.getArguments(), 2, true, Etat.class, ID.class);
                break;
            case CDF_VIVANT_POSSEDE_OBJETS:
                this.checkParametres(this.getArguments(), 3, true, Etat.class, ID.class);
                break;
            case CONJONCTION_CDF:
                this.checkParametres(this.getArguments(), 2, false, Etat.class, ID.class);
                break;
            default:
                throw new SemantiqueException(String.format("Identifiant de fonction %s incorrect", this.getNomFonction()));
                break;
        }
    }

    /**
     * Vérifie la validité des arguments d'un appel de fonction.
     *
     * @param args Collection d'arguments fournie.
     * @param nbParam Nombre minimal d'arguments attendus.
     * @param nbFixeParam Indique si le nombre d'arguments est fixe (true) ou variable (false).
     * @param typesAttendus Types des arguments attendus, dans l'ordre.
     * @throws SemantiqueException Si le nombre ou les types des arguments sont incorrects.
     */
    public void checkParametres(Collection<Argument> args,
                                int nbParam, Boolean nbFixeParam,
                                Class<?>... typesAttendus) throws SemantiqueException {
        List<Argument> listArgs = new ArrayList<>(args);

        if ((nbFixeParam && listArgs.size() != nbParam) || listArgs.size() < nbParam) {
            throw new NombreArgumentIncorrectException(String.format(
                "%d arguments au lieu de %d", listArgs.size(), nbParam));
        }

        for (int i = 0; i < nbParam; i++) {
            if (!typesAttendus[i].isInstance(listArgs.get(i))) {
                throw new TypeArgumentIncorrectException(String.format(
                    "Type incorrect \n attendu : %s\n donné : %s",
                    typesAttendus[i].toString(),
                    listArgs.get(i).getClass().toString()));
            }
        }

        if (!nbFixeParam) {
            for (int i = nbParam; i < listArgs.size(); i++) {
                if (!typesAttendus[typesAttendus.length - 1].isInstance(listArgs.get(i))) {
                    throw new TypeArgumentIncorrectException(String.format(
                        "Type incorrect \n attendu : %s\n donné : %s",
                        typesAttendus[typesAttendus.length - 1].toString(),
                        listArgs.get(i).getClass().toString()));
                }
            }
        }
    }
}
