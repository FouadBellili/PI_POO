package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.FichierStructure;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.VariableNonDéfinieException;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.*;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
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

/**
 * La classe {@code LecteurCompil} permet de construire un monde de jeu à partir d'une configuration
 * textuelle en analysant un arbre syntaxique abstrait généré par un parseur.
 *
 * <p>Cette classe implémente l'interface {@link Lecteur} et le patron Visiteur pour parcourir les nœuds
 * de l’arbre syntaxique.
 *
 * <p>Elle gère également la création et l’enregistrement des {@link ConditionDeFin} rencontrées dans
 * la configuration.
 */
public class LecteurCompil implements Lecteur, Visiteur {

    /** Le monde en cours de construction. */
    private Monde monde;

    /** Liste des conditions de fin extraites du fichier de configuration. */
    private List<ConditionDeFin> conditions;

    /** Table des variables définies dans le script de configuration. */
    private Map<String, Object> variables;

    /**
     * Construit un {@code LecteurCompil} à partir d’un flux d'entrée.
     *
     * @param reader Le flux d'entrée contenant le fichier de configuration.
     * @throws Throwable Si une erreur survient lors de l'analyse ou de la construction.
     */
    public LecteurCompil(Reader reader) throws Throwable {
        this.conditions = new ArrayList<>();
        this.variables = new HashMap<>();
        FichierStructure parser = new FichierStructure(reader);
        Config config = parser.config();
        config.accepter(this);
    }

    /**
     * Traite une configuration complète.
     *
     * @param config L'objet représentant la configuration.
     * @throws Throwable En cas d’erreur de traitement.
     */
    public void visiter(Config config) throws Throwable {
        for (Affectation affectation : config.getAffectations()) {
            affectation.accepter(this);
        }
    }

    /**
     * Traite une affectation de variable.
     *
     * @param affectation L’affectation à analyser.
     * @throws Exception Si la variable est redéfinie ou une erreur s'est produite.
     */
    public void visiter(Affectation affectation) throws Exception {
        String nomVariable = affectation.getId().getNom();
        if (this.variables.containsKey(nomVariable)) {
            throw new VariableNonDéfinieException("La variable " + nomVariable + " est déjà utilisée");
        }
        AppelFonction appel = affectation.getAppel();
        appel.accepter(this);
        Object resultat = visiter(appel);
        this.variables.put(nomVariable, resultat);
    }

    /**
     * Évalue un appel de fonction et retourne l’objet résultant.
     *
     * @param appel L’appel de fonction.
     * @return L’objet créé par la fonction.
     * @throws Exception Si une erreur survient lors de la construction.
     */
    public Object visiter(AppelFonction appel) throws Exception {
        List<Object> args = new ArrayList<>();
        for (Argument arg : appel.getArguments()) {
            if (arg instanceof AppelFonction) {
                ((AppelFonction) arg).accepter(this);
                args.add(visiter((AppelFonction) arg));
            } else if (arg instanceof ID) {
                Object var = this.variables.get(((ID) arg).getNom());
                if (var == null) {
                    throw new VariableNonDéfinieException("La variable " + ((ID) arg).getNom() + " doit être définie.");
                }
                args.add(var);
            } else if (arg instanceof Texte) {
                args.add(((Texte) arg).getTexte().replaceAll("\"", ""));
            } else if (arg instanceof Entier) {
                args.add(((Entier) arg).getValeur());
            } else if (arg instanceof fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Etat) {
                String etatStr = ((fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.Etat) arg).getValeur();
                args.add(EtatDuJeu.valueOf(etatStr));
            }
        }
        return creerObject(appel, args);
    }

    /**
     * Crée un objet à partir d’un nom de fonction et de ses arguments.
     *
     * @param appel L’appel de fonction.
     * @param args Les arguments passés à la fonction.
     * @return L’objet construit.
     * @throws Exception Si une erreur survient pendant la création.
     */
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

    /**
     * {@inheritDoc}
     */
    @Override
    public Monde getMonde() {
        return this.monde;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }

    // Méthodes privées de création d'objets du monde, chacune avec une javadoc sommaire :

    /**
     * Crée un monde avec un nom donné.
     */
    private Monde creerMonde(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        this.monde = new Monde(nom);
        return this.monde;
    }

    /**
     * Crée une pièce dans un monde donné.
     */
    private Piece creerPiece(Monde monde, String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Piece(nom, monde);
    }

    /**
     * Crée une porte entre deux pièces.
     */
    private Porte creerPorte(Monde monde, String nom, Piece piece1, Piece piece2)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, piece1, piece2);
    }

    /**
     * Crée une porte avec serrure.
     */
    private Porte creerPorteAvecSerrure(Monde monde, String nom, Piece piece1, Piece piece2, Serrure serrure)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, serrure, piece1, piece2);
    }

    /**
     * Crée une serrure dans un monde.
     */
    private Serrure creerSerrure(Monde monde)
            throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        return new Serrure(monde);
    }

    /**
     * Crée une clé associée à une porte et la dépose dans une pièce.
     */
    private Cle creerCle(Porte porte, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        Cle cle = porte.getSerrure().creerCle();
        piece.deposer(cle);
        return cle;
    }

    /**
     * Crée un joueur humain dans une pièce avec des objets.
     */
    private JoueurHumain creerHumain(Monde monde, String nom, int force, int vie, Piece piece, Objet... objets)
            throws Exception {
        return new JoueurHumain(nom, monde, force, vie, piece, objets);
    }

    /**
     * Crée un monstre.
     */
    private Monstre creerMonstre(Monde monde, String nom, int force, int vie, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException {
        return new Monstre(nom, monde, force, vie, piece);
    }

    /**
     * Crée un pied-de-biche et le dépose dans une pièce.
     */
    private PiedDeBiche creerPiedDeBiche(Monde monde, String nom, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        PiedDeBiche pdb = new PiedDeBiche(nom, monde);
        piece.deposer(pdb);
        return pdb;
    }

    // Conditions de fin :

    /**
     * Crée une condition de fin : un vivant doit être dans une pièce.
     */
    private ConditionDeFin creerConditionDeFinVivantDansPiece(EtatDuJeu etat, Vivant vivant, Piece piece) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPiece(etat, vivant, piece);
        this.conditions.add(condition);
        return condition;
    }

    /**
     * Crée une condition de fin : un vivant est dans une pièce et possède des objets.
     */
    private ConditionDeFin creerConditionDeFinVivantDansPieceEtPossedeObjets(
            EtatDuJeu etat, Vivant vivant, Piece piece, Objet... objets) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPieceEtPossedeObjets(etat, vivant, piece, objets);
        this.conditions.add(condition);
        return condition;
    }

    /**
     * Crée une condition de fin : un vivant doit être mort.
     */
    private ConditionDeFin creerConditionDeFinVivantMort(EtatDuJeu etat, Vivant vivant) {
        ConditionDeFin condition = new ConditionDeFinVivantMort(etat, vivant);
        this.conditions.add(condition);
        return condition;
    }

    /**
     * Crée une condition de fin : un vivant doit posséder certains objets.
     */
    private ConditionDeFin creerConditionDeFinVivantPossedeObjets(EtatDuJeu etat, Vivant vivant, Objet... objets) {
        ConditionDeFin condition = new ConditionDeFinVivantPossedeObjets(etat, vivant, objets);
        this.conditions.add(condition);
        return condition;
    }

    /**
     * Crée une conjonction de conditions de fin.
     */
    private ConjonctionConditionDeFin creerConjonctionConditionDeFin(
            EtatDuJeu etat, ConditionDeFin... conditions) {
        ConjonctionConditionDeFin conjonction = new ConjonctionConditionDeFin(etat, conditions);
        this.conditions.add(conjonction);
        return conjonction;
    }
}
