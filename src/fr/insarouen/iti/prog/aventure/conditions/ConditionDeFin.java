package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;

import java.io.Serializable;

/**
 * Classe abstraite des Conditions de fin de partie.
 * @see EtatDuJeu
 */
public abstract class ConditionDeFin implements Serializable {

    /**
     * Precise si la partie est finie, en cours etc...
     */
    private EtatDuJeu etatDuJeu;

    /**
     * Condition Explicite
     */
    private String message;

    /**
     * Constructeur de la classe
     * @param etat Etat du jeu au moment de l'instanciation.
     * @param msg Message à afficher à la fin de la partie.
     */
    public ConditionDeFin(EtatDuJeu etat, String msg){
        this.etatDuJeu = etat;
        this.message = msg;
    }

    /**
     * Constructeur de la classe sans message
     * @param etat Etat du jeu au moment de l'instanciation
     */
    public ConditionDeFin(EtatDuJeu etat){
        this.etatDuJeu = etat;
        this.message = null;
    }


    /**
     * Accesseur de l'état du jeu
     * @return L'état du jeu
     */
    public EtatDuJeu getEtatSiConditionVerifiee(){
        return this.etatDuJeu;
    }

    /**Accesseur du message
     * @return le message de fin
     */
    public String getMessage(){
        return this.message;
    }
    
    /**Setteur du message
     * @param msg le nouveau message de fin.
     */
    public void setMessage(String msg){
        this.message = msg;
    }


    /**
     * Méthode de vérification des conditions de fin
     * @return L'état du jeu
     */
    public abstract EtatDuJeu verifierCondition();
}