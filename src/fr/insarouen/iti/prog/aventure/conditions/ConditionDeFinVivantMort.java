package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import java.util.Map;
import java.util.HashMap;

/**
 * Classe définissant la condition de fin de jeu comme étant la mort d'un Vivant.
 * @see ConditionDeFin
 * @see Vivant
 */
public class ConditionDeFinVivantMort extends ConditionDeFin {

    /**
     * Le Vivant qui doit mourir
     */
    private Vivant vivantDeFin;

    /**
     * Constructeur de la classe.
     * @param etat L'état du jeu
     * @param vivant Vivant qui doit mourir.
     */
    public ConditionDeFinVivantMort(EtatDuJeu etat, Vivant vivant ){
        super(etat, String.format("%s est mort", vivant.getNom()));
        this.vivantDeFin = vivant;   
    }
    
    /**
     * Méthode de vérification de la condition.
     * @return L'état du jeu
     * @see Vivant#estMort()
     */
    @Override
    public EtatDuJeu verifierCondition() {
        if (this.vivantDeFin.estMort()){
            return super.getEtatSiConditionVerifiee();
        }
        return EtatDuJeu.ENCOURS;
    }
}