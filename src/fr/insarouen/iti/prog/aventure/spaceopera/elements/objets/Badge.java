package fr.insarouen.iti.prog.aventure.spaceopera.elements.objets;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;


/**
 * Classe de Badge, possède le même fonctionnement que la classe Cle.
 * @see Cle
 */
public class Badge extends Cle {

    /**
     * Constructeur de Badge.
     * @param nom un String représentant le nom du Badge
     * @param galaxie le Monde qui possède le Badge
     * @exception ITIAventureException
     * @see LecteurBadge#creerBadge 
     */
    protected Badge(String nom, Monde galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }
}