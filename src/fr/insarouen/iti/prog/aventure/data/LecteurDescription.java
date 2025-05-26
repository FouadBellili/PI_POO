package fr.insarouen.iti.prog.aventure.data;

import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.ITIAventureFactory;
import fr.insarouen.iti.prog.aventure.ITIFactory;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPieceEtPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.spaceopera.ITISpaceOperaFactory;

/**
 * Classe permettant la création d'un Monde à partir d'un fichier texte.
 * Ce monde initialise une partie.
 *
 * @see Lecteur
 * @see Monde
 */
public class LecteurDescription implements Lecteur {

    /**
     * Le Monde créé
     */
    private ITIFactory usine;
    private Monde monde;

    /**
     * Colletion contenant toutes les conditions de fin
     */
    private List<ConditionDeFin> conditions;

    /**
     * Constructeur permettant de rajouter toutes les entités renseignées dans le
     * fichier texte dans monde.
     *
     * @param reader Reader = flux d'entrée de caractères.
     * @exception NomDEntiteDejaUtiliseDansLeMondeException pour l'instanciation des
     *                                                      entités
     * @exception VivantAbsentDeLaPieceException            pour l'instanciation des
     *                                                      Vivant
     */
    public LecteurDescription(Reader reader) throws ITIAventureException {
        Scanner scan = new Scanner(reader);
        this.conditions = new ArrayList<ConditionDeFin>();

        String typeFactory = scan.next();
        try {
            Class c = Class.forName(String.format("fr.insarouen.iti.prog.aventure.%sFactory", typeFactory));
            this.usine = (ITIAventureFactory)c.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            System.out.println("---> Erreur chargement de la factory");
            ex.printStackTrace();
        }

        while (scan.hasNext()){
            this.creerObject(scan);
        }

        // switch (scan.next()) {
        //     case "ITIAventure":
        //         this.creerFactory(scan);
        //         break;
        //     case "ITISpaceOpera":
        //         this.creerOpera(scan);
        //         break;

        // }
    }

    // private void creerFactory(Scanner scan) throws ITIAventureException {
    //     this.usine = new ITIAventureFactory();
    //     while (scan.hasNext()) {
    //         this.creerObject(scan);
    //     }
    // }

    // private void creerOpera(Scanner scan) throws ITIAventureException {
    //     this.usine = new ITISpaceOperaFactory();
    //     while (scan.hasNext()) {
    //         this.creerObject(scan);
    //     }
    // }

    private void creerObject(Scanner scan) throws ITIAventureException {
        switch (scan.next()) {
            case "Monde":
                this.monde = this.usine.creerMonde(scan.next());
                break;

            case "Piece":
                this.usine.creerPiece(scan.next(), this.monde);
                break;

            case "PorteSerrure":
                this.usine.creerPorteSerrure(scan.next(), scan.next(), scan.next(), this.monde);
                break;

            case "Porte":
                this.usine.creerPorte(scan.next(), scan.next(), scan.next(), this.monde);
                break;

            case "Cle":
                this.usine.creerCle(scan.next(), scan.next(), this.monde);
                break;

            case "JoueurHumain":
                this.constructeurJoueurHumain(scan);
                break;

            case "ConditionDeFinVivantDansPiece":
                this.constructeurCDFVDP(scan);
                break;

            case "ConditionDeFinVivantPossedeObjets":
                this.constructeurCDFVPO(scan);
                break;

            case "ConditionDeFinVivantDansPieceEtPossedeObjets":
                this.constructeurCDFVDPEPO(scan);
                break;
        }
    }

    /**
     * Instanciation d'un Joueur Humain dans le monde.
     *
     * @param scan Scanner renseignant le nom du joueur ainsi que les valeurs de ses
     *             attibuts.
     * @exception NomDEntiteDejaUtiliseDansLeMondeException levée si le nom est déjà
     *                                                      utilisé
     * @exception VivantAbsentDeLaPieceException
     * @see Vivant
     * @see JoueurHumain
     */
    private void constructeurJoueurHumain(Scanner scan) throws NomDEntiteDejaUtiliseDansLeMondeException,
            VivantAbsentDeLaPieceException {
        new JoueurHumain(scan.next(), monde, scan.nextInt(), scan.nextInt(), (Piece) monde.getEntite(scan.next()));
    }

    /**
     * Instanciation de ConditionDeFinVivantDansPiece.
     * Permet de définir les conditions nécessaire que le JoueurHumain doit remplir
     * pour finir le jeu
     *
     * @param scan Scanner renseignant le nom du joueur et le nom de la Piece dans
     *             laquelle il doit se trouver.
     */
    private void constructeurCDFVDP(Scanner scan) {
        EtatDuJeu etat;
        switch (scan.next()) {
            case "SUCCES":
                etat = EtatDuJeu.SUCCES;
                break;
            case "ECHEC":
                etat = EtatDuJeu.ECHEC;
                break;
            default:
                etat = EtatDuJeu.ENCOURS;
        }
        // if (scan.next().equals("SUCCES")){
        // etat = EtatDuJeu.SUCCES;
        // } else {
        // etat = EtatDuJeu.ECHEC;
        // }
        ConditionDeFinVivantDansPiece c = new ConditionDeFinVivantDansPiece(etat, (Vivant) monde.getEntite(scan.next()),
                (Piece) monde.getEntite(scan.next()));
        this.conditions.add(c);
    }

    /**
     * Instanciation de ConditionDeFinVivantPossedeObjet.
     * Permet de définir les conditions nécessaire que le JoueurHumain doit remplir
     * pour finir le jeu
     *
     * @param scan Scanner renseignant le nom du joueur et le nom de la Piece dans
     *             laquelle il doit se trouver.
     */
    private void constructeurCDFVPO(Scanner scan) {
        EtatDuJeu etat;
        if (scan.next().equals(EtatDuJeu.SUCCES)) {
            etat = EtatDuJeu.SUCCES;
        } else {
            etat = EtatDuJeu.ECHEC;
        }
        ConditionDeFinVivantPossedeObjets c = new ConditionDeFinVivantPossedeObjets(etat,
                (Vivant) monde.getEntite(scan.next()), (Objet) monde.getEntite(scan.next()));
        this.conditions.add(c);
    }

    /**
     * Instanciation de ConditionDeFinVivantDansPieceEtPossedeObjet.
     * Permet de définir les conditions nécessaire que le JoueurHumain doit remplir
     * pour finir le jeu
     *
     * @param scan Scanner renseignant le nom du joueur et le nom de la Piece dans
     *             laquelle il doit se trouver.
     */
    private void constructeurCDFVDPEPO(Scanner scan) {
        EtatDuJeu etat;
        if (scan.next().equals(EtatDuJeu.SUCCES)) {
            etat = EtatDuJeu.SUCCES;
        } else {
            etat = EtatDuJeu.ECHEC;
        }
        ConditionDeFinVivantDansPieceEtPossedeObjets c = new ConditionDeFinVivantDansPieceEtPossedeObjets(etat,
                (Vivant) monde.getEntite(scan.next()), (Piece) monde.getEntite(scan.next()),
                (Objet) monde.getEntite(scan.next()));
        this.conditions.add(c);
    }

    /**
     * Permet de récupérer le monde initialisé
     *
     * @return Monde
     */
    @Override
    public Monde getMonde() {
        return monde;
    }

    /**
     * Accesseur des conditons de fin de la partie
     *
     * @return L'ensemble des Conditions de fin
     */
    @Override
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }
}
