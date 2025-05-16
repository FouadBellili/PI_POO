package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe abstraite des Conditions de fin de partie.
 * @see EtatDuJeu
 */
public class ConjonctionConditionDeFin extends ConditionDeFin{
    /**
     * Ensemble des conditions de fin
     */
    private List<ConditionDeFin> conditionsDeFin;


    /**
     * Constructeur de la classe
     * @param etat Etat du jeu au moment de l'instanciation
     * @param conditions Ensemble des conditions dont on fait la conjonction
     */
    public ConjonctionConditionDeFin(EtatDuJeu etat, ConditionDeFin...conditions){
        super(etat);
        this.conditionsDeFin = new ArrayList<ConditionDeFin>(conditions.length);
        for (ConditionDeFin c : conditions){
            this.conditionsDeFin.add(c);
        }
    }

    /**
     * Méthode de vérification des condition.
     * @return L'état du jeu
     */
    @Override
    public EtatDuJeu verifierCondition(){
        EtatDuJeu etatSuivant;

        if (this.conditionsDeFin.stream().filter(c -> c.verifierCondition() == EtatDuJeu.ENCOURS).count() == this.conditionsDeFin.size()){
            return EtatDuJeu.ENCOURS;
        }

        for (ConditionDeFin c : this.conditionsDeFin){
            if (c.verifierCondition() == EtatDuJeu.ECHEC){
                this.setMessage(c.getMessage());
                return EtatDuJeu.ECHEC;
            }
            else if (c.verifierCondition() == EtatDuJeu.SUCCES){
                this.setMessage(c.getMessage());
            }
        }
        return this.getEtatSiConditionVerifiee();
    }
}
