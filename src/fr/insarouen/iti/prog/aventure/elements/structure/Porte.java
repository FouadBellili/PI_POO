package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurel;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.Activable;


/**
 * Modélise une porte d'un Monde. Une porte relie une Piece à une autre.
 * Possède plusieurs Etats possibles et peut être franchit par un Vivant.
 * @see ElementStructurel
 * @see Piece
 * @see Etat
 */
public class Porte extends ElementStructurel implements Activable{

    /**
     * Une Piece accessible par la Porte
     */
    private Piece pieceCoteA;

    /**
     * Une Piece accessible par la Porte
     */
    private Piece pieceCoteB;

    /**
     * Etat de la porte
     */
    private Etat etat;

    /**
     * Serrure (optionnelle) de la Porte
     */
    private Serrure serrure;

    /**
     * Constructeur de la Porte sans serrure.
     * @param nom Nom associé à la porte
     * @param monde Monde de la Porte
     * @param pieceP Une des deux pieces accessibles
     * @param pieceS Une des deux pieces accessibles
     * @exception NomDEntiteDejaUtiliseDansLeMondeException Nom deja utilisé.
     */
    public Porte(String nom, Monde monde, Piece pieceP, Piece pieceS) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this(nom, monde, null, pieceP, pieceS);
        this.etat = Etat.FERME;
    }

    /**
     * Constructeur de la Porte avec serrure.
     * @param nom Nom associé à la porte
     * @param m Monde de la Porte
     * @param pieceP Une des deux pieces accessibles
     * @param pieceS Une des deux pieces accessibles
     * @param serrure Serrure de la Porte
     * @exception NomDEntiteDejaUtiliseDansLeMondeException si le nom est deja dans le Monde
     *
     */
    public Porte(String nom, Monde m, Serrure serrure, Piece pieceP, Piece pieceS) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, m);
        this.pieceCoteA = pieceP;
        pieceP.addPorte(this);
        this.pieceCoteB = pieceS;
        pieceS.addPorte(this);
        this.etat = Etat.VERROUILLE;
        this.serrure = serrure;
    }

    /**
     * Accesseur de l'attribut Etat
     * @return L'Etat de la Porte
     */
    public Etat getEtat(){
        // if (this.serrure != null && this.serrure.getEtat() == Etat.VERROUILLE){
        //     return Etat.VERROUILLE;
        // } else {
            return this.etat;
        // }
    }

    /**
     * Etablit l'état de la porte.
     * @param e le nouvel état
     */
    public void setEtat(Etat e){
        this.etat = e;
    }

    /**
     * Accesseur de la Piece accessible par la Porte.
     * @param piece La Piece dans laquelle on se trouve.
     * @return La Piece dans laquelle un Vivant peut en franchissant la Porte.
     */
    public Piece getPieceAutreCote(Piece piece){
        if (piece.equals(this.pieceCoteA)){
            return this.pieceCoteB;
        }
        else{
            return this.pieceCoteA;
        }
    }

    /**
     * Accesseur de l'attribut Serrure
     * @return L'objet Serrure de la Porte
     */
    public Serrure getSerrure(){
        return this.serrure;
    }

    /**
     * Permet de changer d'Etat
     * @exception ActivationImpossibleException Si l'activation est impossible.
     */
    public void activer() throws ActivationImpossibleException {
        if (this.getEtat().equals(Etat.VERROUILLE)){
            throw new ActivationImpossibleException(String.format("---> %s est verrouillée", this.getNom()));
        }
        switch(this.getEtat()){
            case Etat.FERME:
                this.setEtat(Etat.OUVERT);
                break;
            case Etat.OUVERT:
                this.setEtat(Etat.FERME);
                break;
            default:
                break;
        }
    }

    /**
     * Permet d'activer avec un Objet
     * @param o un Objet
     * @exception ActivationImpossibleException L'Objet ne permert pas l'activation de la Porte.
     * Lève également l'exception si la porte est déjà ouverte (verrouilage inutile).
     */
    public void activerAvec(Objet o) throws ActivationImpossibleException {
        if (this.getSerrure() == null){
            throw new ActivationImpossibleAvecObjetException("---> La porte n'a pas de serrure");
        }
        if (!this.activableAvec(o)){
            throw new ActivationImpossibleAvecObjetException(String.format("---> Non activable avec %s", o.getNom()));
        }
        // if (this.getEtat() == Etat.OUVERT){
        //     throw new ActivationImpossibleException("Action inutile");
        // }
        if (o instanceof PiedDeBiche){
            this.serrure = null;
            this.setEtat(Etat.OUVERT);
        }
        if (o instanceof Cle){
            this.getSerrure().activerAvec(o);
            switch(this.getEtat()){
                case Etat.FERME:
                    this.setEtat(Etat.VERROUILLE);
                    break;
                case Etat.OUVERT:
                    this.setEtat(Etat.VERROUILLE);
                    break;
                case Etat.VERROUILLE:
                    this.setEtat(Etat.OUVERT);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Permet dde savoir si un Objet peut activer une Porte
     * @param o un Objet
     * @return Un booleén indiquant si on peut activer la Porte avec l'objet.
     */
    public boolean activableAvec(Objet o) {
        return o.getClass() == PiedDeBiche.class || o.getClass() == Cle.class;
    }

    /**
     * Accesseur de la première Piece référencée lors de l'instanciation.
     * @return la piece A
     */
    public Piece getPieceA() {
        return this.pieceCoteA;
    }

    /**
     * Accesseur de la deuxième Piece référencée lors de l'instanciation.
     * @return la piece B
     */
    public Piece getPieceB() {
        return this.pieceCoteB;
    }
}
