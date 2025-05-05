package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe définissant la condition de fin de jeu comme étant la posssession de certains Objets par un Vivant.
 * @see ConditionDeFin
 * @see Vivant
 * @see Objet
 */
public class ConditionDeFinVivantPossedeObjets extends ConditionDeFin {

    /**
     * Vivant qui doit posséder les objets
     */
    private Vivant vivantDeFin;
    /**
     * Ensemble des Objets à posséder
     */
    private List<Objet> objetsAPosseder;

    /**
     * Constructeur de la classe. Initialise l'etat du jeu, le vivant concerné et l'ensemble des objets à posséder.
     * @param etat L'état du jeu
     * @param v Vivant qui doit posséder les objets.
     * @param objets Tous les objets à posséder.
     */
    public ConditionDeFinVivantPossedeObjets(EtatDuJeu etat, Vivant v, Objet...objets){
        super(etat);
        
        this.vivantDeFin = v;
        this.objetsAPosseder = new ArrayList<Objet>();
        for (Objet o : objets){
            this.objetsAPosseder.add(o);
        }

        String strObjets = this.objetsAPosseder.stream().map(Objet::getNom).collect(Collectors.joining(", "));
        this.setMessage(String.format("%s possède (%s)", strObjets));
    }

    /**
     * Méthode de vérification de la condition.
     * Utilisation de la méthode Collection.containsAll de la classe Collection.
     * @return L'état du jeu
     * @see java.util.Collection
     */
    @Override
    public EtatDuJeu verifierCondition() {
        boolean res = this.vivantDeFin.getObjets().containsAll(this.objetsAPosseder);
        if (res){
            return super.getEtatSiConditionVerifiee();
        }
        return EtatDuJeu.ENCOURS;
    }
}