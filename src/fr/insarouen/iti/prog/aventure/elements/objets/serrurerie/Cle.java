package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Modélise une clé dans le Jeu
 * Une Clé est un objet déplaçable permettant d'ouvrir des portes qui ont des serrures en les activant avec la Clé.
 * @see Objet
 * @see Serrure
 */
public class Cle extends Objet {

    /**
     * Constructeur de la clé.
     * Méthode protégée car l'instanciation des clés est contrôlée par son appartenance à une serrure et son unicité.
     * @param n nom de la clé
     * @param m monde de la clé
     * @exception NomDEntiteDejaUtiliseDansLeMondeException levée si le nom de clé est déjà utilisé.
     */
    protected Cle(String n, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(n, m);
    }

    /**
     * Méthode définissant la clé comme objet dépplaçable.
     * @return true
     * @see Objet
     */
    @Override
    public boolean estDeplacable(){
        return true;
    }
}