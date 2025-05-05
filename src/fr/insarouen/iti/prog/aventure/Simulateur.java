package fr.insarouen.iti.prog.aventure; 

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConjonctionConditionDeFin;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.elements.vivants.CommandeImpossibleParLeVivantException;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Permet de jouer une partie jusqu'à ce que les conditions de fin soient réunies ou bien d'executer un seul tour.
 */

public class Simulateur{

    private static Scanner scan = new Scanner(System.in);
    private Monde monde;
    private ConjonctionConditionDeFin conditionDeFin;
    private EtatDuJeu etat;

    /**
     * Constructeur du Simulateur.
     * @param m Monde dans lequel on commence/continue le jeu.
     * @param conditions Conditions de fin de partie.
     */
    public Simulateur(Monde m, Collection<ConditionDeFin> conditions){
        this.monde = m; 
        this.conditionDeFin = new ConjonctionConditionDeFin(EtatDuJeu.SUCCES, conditions.toArray(ConditionDeFin[]::new));
        this.etat = this.conditionDeFin.verifierCondition();
    }

    /**
     * Affichage des stats des joueurs. 
     * Affiche leurs noms, leurs points de vie et de force, leurs objets, la pièce dans laquelle ils sont ainsi que les 
     * objets et les vivants présents dans cette pièce.
     * @param joueurs Ensemble des joueurs dont on affiche les stats.
     */
    private void afficherStatsJoueurs(Collection<JoueurHumain> joueurs){
        System.out.println("##########SITUATION DES JOUEURS##########");
        
        for (JoueurHumain j : joueurs){
            System.out.println(String.format("\n %s", j));
            System.out.println("");
            System.out.println("Actuellement dans :");
            System.out.println(j.getPiece());
        }
        
        System.out.println("#########################################\n");
    }

    /**
     * Exécute une tour du jeu.
     * Si l'etat du jeu est ENCOURS, on affiche les stats des joueurs, on récupères leurs actions et on exécute tous les
     * exécutables du Monde.
     * @return l'Etat de jeu une fois le tour joué.
     */
    public EtatDuJeu executerUnTour() {
        if (this.etat != EtatDuJeu.ENCOURS){
            System.out.println("Partie déjà finie");
            return this.etat;
        }

        Collection<JoueurHumain> joueurs = this.monde.getJoueurHumains();

        this.afficherStatsJoueurs(joueurs);
        System.out.println("--------------DEBUT DU TOUR--------------");
        for (JoueurHumain j : joueurs){
            System.out.println(String.format("%s, que souhaites-tu faire ?", j.getNom()));
            j.setOrdre(Simulateur.scan.nextLine());
            System.out.println("");
        }

        for (Executable ex : this.monde.getExecutables()){
            try {
                ex.executer();
            }catch (Throwable t) {
                System.out.println(t.getMessage());
            }
        }
        System.out.println("---------------FIN DU TOUR---------------\n");

        this.etat = this.conditionDeFin.verifierCondition();

        return this.etat;
    }

    /**
     * Fais tourner une partie tour après tour jusqu'à ce que l'Etat du jeu passe à SUCCES ou ECHEC.
     */
    public void executerJusquALaFin() {
        System.out.println("==============DEBUT DE PARTIE============");
        while (this.executerUnTour() == EtatDuJeu.ENCOURS){}
        if (this.etat == EtatDuJeu.SUCCES){
            System.out.println(String.format("\n Partie terminée avec succès car %s !!",
                                            this.conditionDeFin.getMessage()));
        }
        else {
            System.out.println(String.format("\n Partie perdue car %s ", this.conditionDeFin.getMessage()));
        }
        System.out.println("===============FIN DE PARTIE=============");
    }

}