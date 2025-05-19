package fr.insarouen.iti.prog.aventure.spaceopera.elements.objets;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.Teleporteur;

import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.Badge;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Lecteur de Badge qui permet d'activer un Teleporteur.
 * @see Badge
 * @see Teleporteur
 */
public class LecteurBadge extends Serrure {

    /**
     * Le badge relié au lecteur.
     */
    private Badge leBadge; 

    /**
     * Constructeur de la classe.
     * @param nom nom du Lecteur.
     * @param galaxie Monde du Lecteur
     * @exception ITIAventureException Exceptions de l'instanciation.
     */
    public LecteurBadge(String nom, Monde galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }

    /**
     * Constructeur avec génération automatique du nom.
     * @param galaxie Monde du Lecteur
     * @exception ITIAventureException Exceptions de l'instanciation.
     */
    public LecteurBadge(Monde galaxie) throws ITIAventureException{
        super(galaxie);
    }

    /**
     * Creation du Badge qui passe le Lecteur
     * @return Un nouveau Badge s'il n'a pas ete instancié null sinon
     * @exception ITIAventureException pour les exceptions liées à l'instanciation
     */
    public Badge creerBadge() throws ITIAventureException{
        if (this.leBadge == null) {
            return this.leBadge = new Badge(super.getMonde().genererNom("Badge"), super.getMonde());
        }
        else{
            return null;
        }
    }
}