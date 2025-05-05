package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Modélise un pied de biche.
 * Les PiedDeBiche permettent de forcer les serrures des portes.
 * @see Objet
 */

public class PiedDeBiche extends Objet{

    /**
     * Constructeur du PiedDeBiche
     * @param nom le nom une chaine de caractere
     * @param monde le monde un Monde
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite PiedDeBiche existe déjà
     */
    public  PiedDeBiche(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    /**
     * Methode héritée de la classe abstraite Objet définissant si le PiedDeBiche est Déplaçable
     * @see Objet
     * @return un booléen Vrai car le PiedDeBiche est déplaçable
     */
    public boolean estDeplacable() {
        return true;
    }
}