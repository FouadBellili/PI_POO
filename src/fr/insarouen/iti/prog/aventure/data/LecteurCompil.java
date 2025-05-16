package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.FichierStructure;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.VariableNonDéfinieException;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.*;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConjonctionConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantMort;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPieceEtPossedeObjets;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

import java.io.Reader;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class LecteurCompil implements Lecteur, Visiteur {
    private Monde monde;
    private List<ConditionDeFin> conditions;
    private Map<String, Object> variables;

    public LecteurCompil(Reader reader) throws Throwable {
        this.conditions = new ArrayList<>();
        this.variables = new HashMap<>();

        FichierStructure parser = new FichierStructure(reader);
        Config config = parser.config();

        config.accepter(this);
    }

    public void visiter(Config config) throws Throwable {
        for (Affectation affectation : config.getAffectations()) {
            affectation.accepter(this);
        }
    }

    public void visiter(Affectation affectation) throws Exception {
        String nomVariable = affectation.getId().getNom();
        Object var = this.variables.get(nomVariable);
        if (var != null) {
            throw new VariableNonDéfinieException(String.format("La variable %s est déjà utilisée", nomVariable));
        }
        AppelFonction appel = affectation.getAppel();
        appel.accepter(this);
        Object resultat = visiter(appel);
        this.variables.put(nomVariable, resultat);
    }

    public Object visiter(AppelFonction appel) throws Exception {
        List<Object> args = new ArrayList<>();
        for (Argument arg : appel.getArguments()) {
            if (arg instanceof AppelFonction) {
                ((AppelFonction) arg).accepter(this);
                args.add(visiter((AppelFonction) arg));
            } else if (arg instanceof ID) {
                Object var = this.variables.get(((ID) arg).getNom());
                if (var == null) {
                    throw new VariableNonDéfinieException(String.format("La variable %s doit être définie pour pouvoir l'utiliser", ((ID) arg).getNom()));
                }
                args.add(var);
            } else if (arg instanceof Texte) {
                args.add(((Texte) arg).getTexte().replaceAll("\"", ""));
            } else if (arg instanceof Entier) {
                args.add(((Entier) arg).getValeur());
            } else if (arg instanceof fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Etat) {
                String etatStr = ((fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Etat) arg)
                        .getValeur();
                args.add(EtatDuJeu.valueOf(etatStr));
            }
        }

        return creerObject(appel, args);
    }

    private Object creerObject(AppelFonction appel, List<Object> args) throws Exception {
        switch (appel.getNomFonction()) {
            case MONDE:
                return creerMonde((String) args.get(0));
            case PIECE:
                return creerPiece((Monde) args.get(0), (String) args.get(1));
            case PORTE:
                if (args.size() > 4) { // Avec serrure
                    return creerPorteAvecSerrure((Monde) args.get(0), (String) args.get(1),
                            (Piece) args.get(2), (Piece) args.get(3), (Serrure) args.get(4));
                } else { // Sans serrure
                    return creerPorte((Monde) args.get(0), (String) args.get(1),
                            (Piece) args.get(2), (Piece) args.get(3));
                }
            case SERRURE:
                return creerSerrure((Monde) args.get(0));
            case CLE:
                return creerCle((Porte) args.get(0), (Piece) args.get(1));
            case HUMAIN:
                List<Objet> objets = new ArrayList<>();
                for (int i = 5; i < args.size(); i++) {
                    objets.add((Objet) args.get(i));
                }
                return creerHumain((Monde) args.get(0), (String) args.get(1),
                        ((Number) args.get(2)).intValue(), ((Number) args.get(3)).intValue(),
                        (Piece) args.get(4), objets.toArray(new Objet[0]));
            case MONSTRE:
                return creerMonstre((Monde) args.get(0), (String) args.get(1),
                        ((Number) args.get(2)).intValue(), ((Number) args.get(3)).intValue(),
                        (Piece) args.get(4));
            case PIEDDEBICHE:
                return creerPiedDeBiche((Monde) args.get(0), (String) args.get(1),
                        (Piece) args.get(2));
            case CDF_VIVANT_DANS_PIECE:
                return creerConditionDeFinVivantDansPiece((EtatDuJeu) args.get(0),
                        (Vivant) args.get(1), (Piece) args.get(2));
            case CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS:
                List<Objet> objetsCondition = new ArrayList<>();
                for (int i = 3; i < args.size(); i++) {
                    objetsCondition.add((Objet) args.get(i));
                }
                return creerConditionDeFinVivantDansPieceEtPossedeObjets((EtatDuJeu) args.get(0),
                        (Vivant) args.get(1), (Piece) args.get(2),
                        objetsCondition.toArray(new Objet[0]));
            case CDF_VIVANT_MORT:
                return creerConditionDeFinVivantMort((EtatDuJeu) args.get(0), (Vivant) args.get(1));
            case CDF_VIVANT_POSSEDE_OBJETS:
                List<Objet> objetsConditionPossede = new ArrayList<>();
                for (int i = 2; i < args.size(); i++) {
                    objetsConditionPossede.add((Objet) args.get(i));
                }
                return creerConditionDeFinVivantPossedeObjets((EtatDuJeu) args.get(0), (Vivant) args.get(1),
                        objetsConditionPossede.toArray(new Objet[0]));
            case CONJONCTION_CDF:
                List<ConditionDeFin> conditions = new ArrayList<>();
                for (int i = 1; i < args.size(); i++) {
                    conditions.add((ConditionDeFin) args.get(i));
                }
                return creerConjonctionConditionDeFin((EtatDuJeu) args.get(0),
                        conditions.toArray(new ConditionDeFin[0]));
            default:
                throw new IllegalArgumentException("Fonction inconnue : " + appel.getNomFonction());
        }
    }


    private Monde creerMonde(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        this.monde = new Monde(nom);
        return this.monde;
    }

    private Piece creerPiece(Monde monde, String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Piece(nom, monde);
    }

    private Porte creerPorte(Monde monde, String nom, Piece piece1, Piece piece2)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, piece1, piece2);
    }

    private Porte creerPorteAvecSerrure(Monde monde, String nom, Piece piece1, Piece piece2, Serrure serrure)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, serrure, piece1, piece2);
    }

    private Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException , EntiteDejaDansUnAutreMondeException{
        Serrure serrure = new Serrure(monde);
        return serrure;
    }

    private Cle creerCle(Porte porte, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        Cle cle = porte.getSerrure().creerCle();
        piece.deposer(cle);
        return cle;
    }

    private JoueurHumain creerHumain(Monde monde, String nom, int force, int vie, Piece piece, Objet... objets)
            throws Exception {
        return new JoueurHumain(nom, monde, force, vie, piece, objets);
    }

    private ConditionDeFin creerConditionDeFinVivantDansPiece(EtatDuJeu etat, Vivant vivant, Piece piece) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPiece(etat, vivant, piece);
        this.conditions.add(condition);
        return condition;
    }

    @Override
    public Monde getMonde() {
        return this.monde;
    }

    @Override
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }

    private Monstre creerMonstre(Monde monde, String nom, int force, int vie, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException{
        return new Monstre(nom, monde, force, vie, piece);
    }

    private PiedDeBiche creerPiedDeBiche(Monde monde, String nom,Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException{
        PiedDeBiche pdb = new PiedDeBiche(nom, monde);
        piece.deposer(pdb);
        return pdb;
    }

    private ConditionDeFin creerConditionDeFinVivantDansPieceEtPossedeObjets(EtatDuJeu etat, Vivant vivant, Piece piece, Objet... objets) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPieceEtPossedeObjets(etat, vivant, piece, objets);
        this.conditions.add(condition);
        return condition;
    }

    private ConditionDeFin creerConditionDeFinVivantMort(EtatDuJeu etat, Vivant vivant) {
        ConditionDeFin condition = new ConditionDeFinVivantMort(etat, vivant);
        this.conditions.add(condition);
        return condition;
    }

    private ConditionDeFin creerConditionDeFinVivantPossedeObjets(EtatDuJeu etat, Vivant vivant,Objet... objets){
        ConditionDeFin condition = new ConditionDeFinVivantPossedeObjets(etat, vivant, objets);
        this.conditions.add(condition);
        return condition;
    }

    private ConjonctionConditionDeFin creerConjonctionConditionDeFin(EtatDuJeu etat, ConditionDeFin...conditions){
        ConjonctionConditionDeFin conjonctionConditions = new ConjonctionConditionDeFin(etat, conditions);
        this.conditions.add(conjonctionConditions);
        return conjonctionConditions;
    }
}
