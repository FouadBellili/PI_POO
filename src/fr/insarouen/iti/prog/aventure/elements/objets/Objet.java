package fr.insarouen.iti.prog.aventure.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import java.util.*;

/**
 * Modélise un Objet présent dans un monde
 * @see Entite
 * @see Monde
 */
public abstract class Objet extends Entite{

    /**
     * Constructeur de la classe Objet
     * @param nom nom de l'objet une chaîne de caractères
     * @param monde Monde de l'Objet
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite Objet existe déjà
     */
    public Objet(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    /**
     * Methode abstraite permettant de savoir si l'Objet est déplaçable ou non
     * @return un booléen
     */
    public abstract boolean estDeplacable();

    /**
     * Methode pour obtenir une representation de l'Objet en chaîne de caractères.
     * @return le nom de l'Objet et s'il est déplaçable
     */
    public String toString() {
        StringBuilder res = new StringBuilder(super.getNom());

        if (this.estDeplacable()) {
            res.append("_(déplaçable)");
        } else {
            res.append("_(non déplaçable)");
        }

        return res.toString();
    }
}