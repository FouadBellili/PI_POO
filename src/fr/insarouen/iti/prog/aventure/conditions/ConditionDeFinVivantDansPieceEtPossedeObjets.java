package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;

/**
 * Classe définissant la condition de fin de jeu comme étant la présence d'un Vivant dans une certaine Pièce 
 * tout en possédabnt certains Objets.
 * @see ConditionDeFin
 * @see ConditionDeFinVivantPossedeObjets
 * @see ConditionDeFinVivantDansPiece
 * @see Objet
 */
public class ConditionDeFinVivantDansPieceEtPossedeObjets extends ConditionDeFin {

    /**
     * Condition liée à la possession des Objets.
     */
    private ConditionDeFinVivantPossedeObjets CDFVPO;
    /**
     * Condition liée à la présence dans la Pièce.
     */
    private ConditionDeFinVivantDansPiece CDFVDP;

    /**
     * Constructeur de la classe. Initialise les deux conditions à vérifier.
     * @param etat L'état du jeu
     * @param v Vivant devant posséder les objets et être dans la pièce.
     * @param p Piece dans laquelle le vivant doit se retrouver.
     * @param objets Objet[] contenant l'ensemble des Objets que doit posséder la vivant.
     */
    public ConditionDeFinVivantDansPieceEtPossedeObjets(EtatDuJeu etat, Vivant v, Piece p, Objet... objets){
        super(etat);
        this.CDFVPO = new ConditionDeFinVivantPossedeObjets(etat, v, objets);
        this.CDFVDP = new ConditionDeFinVivantDansPiece(etat, v, p);

        this.setMessage(String.format("%s et %s", this.CDFVDP.getMessage(), this.CDFVPO.getMessage()));
    }

    /**
     * Méthode de vérification des conditions.
     * @return L'état du jeu
     */
    @Override
    public EtatDuJeu verifierCondition(){
        if (CDFVDP.verifierCondition().equals(EtatDuJeu.SUCCES) && CDFVPO.verifierCondition().equals(EtatDuJeu.SUCCES)){
            return super.getEtatSiConditionVerifiee();
        }
        return EtatDuJeu.ENCOURS;
    }
}