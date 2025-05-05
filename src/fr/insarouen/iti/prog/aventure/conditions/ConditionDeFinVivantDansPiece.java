package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import java.util.Map;
import java.util.HashMap;

/**
 * Classe définissant la condition de fin de jeu comme étant la présence d'un Vivant dans une certaine Pièce.
 * @see ConditionDeFin
 * @see Vivant
 * @see Piece
 */
public class ConditionDeFinVivantDansPiece extends ConditionDeFin {

    /**
     * Le vivant devant finir dans la Pièce
     */
    private Vivant vivantDeFin;
    /**
     * La Pièce dans laquelle le Vivant doit finir
     */
    private Piece pieceDeFin;

    /**
     * Constructeur de la classe. Définit le Vivant, le Pièce et l'État du jeu.
     * @param etat L'état du jeu
     * @param v Le Vivant qui doit atteindre la Pièce.
     * @param p La Pièce à atteindre.
     */
    public ConditionDeFinVivantDansPiece(EtatDuJeu etat, Vivant v, Piece p){
        super(etat, String.format("%s est entré dans %s", v.getNom(), p.getNom()));
        this.vivantDeFin = v;
        this.pieceDeFin = p;
    }

    /**
     * Méthode de vérification de la condition.
     * Utilisation de la méthode Piece.contientVivant de la classe Piece.
     * @return L'état du jeu
     * @see Piece#contientVivant(Vivant)
     */
    @Override
    public EtatDuJeu verifierCondition(){
        if (this.pieceDeFin.contientVivant(vivantDeFin)){
            return super.getEtatSiConditionVerifiee();
        }
        return EtatDuJeu.ENCOURS;
    }
}