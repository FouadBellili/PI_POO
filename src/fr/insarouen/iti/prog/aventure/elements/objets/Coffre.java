package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Modélise un pied de biche.
 * @see Objet
 */

public class Coffre extends Objet{

    /**
     * Constructeur du Coffre
     * @param nom le nom une chaine de caractere
     * @param monde le monde un Monde
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite Coffre existe déjà
     */
    public  Coffre(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    /**
     * Methode héritée de la classe abstraite Objet définissant si le Coffre est Déplaçable
     * @see Objet
     * @return un booléen faux car le coffre n'est pas déplaçable
     */
    public boolean estDeplacable() {
        return false;
    }
}