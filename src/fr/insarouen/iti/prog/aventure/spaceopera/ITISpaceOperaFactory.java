
package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.ITIFactory;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.Teleporteur;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.vivants.Alien;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.LecteurBadge;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.Badge;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Factory permettant la creation d'entites
 */
public class ITISpaceOperaFactory implements ITIFactory{

    /**
     * Factory de Galaxie
     * @return Galaxie instance d'un Galaxie
     */
    @Override
    public Monde creerMonde(String nom) throws ITIAventureException{
        return new Galaxie(nom);
    }

    /**
     * Factory de Teleporteuravec LecteurBadge
     */
    @Override
    public void creerPorteSerrure(String nom, String nomVaisseauA, String nomVaisseauB, Monde m)
                                  throws ITIAventureException{
        new Teleporteur(nom, m, new LecteurBadge(m), (VaisseauSpatial)m.getEntite(nomVaisseauA), (VaisseauSpatial)m.getEntite(nomVaisseauB));
    }

    /**
     * Factory de Porte
     */
    @Override
    public void creerPorte(String nom, String nomVaisseauA, String nomVaisseauB, Monde m)
                          throws ITIAventureException{
        new Teleporteur(nom, m, (VaisseauSpatial)m.getEntite(nomVaisseauA), (VaisseauSpatial)m.getEntite(nomVaisseauB));
    }

    /**
     * Factory de Badge
     */
    @Override
    public void creerCle(String nomPorte, String nomVaisseau, Monde m) throws ITIAventureException{
        Badge badge = ((LecteurBadge)((Teleporteur)m.getEntite(nomPorte)).getSerrure()).creerBadge();
        ((VaisseauSpatial)m.getEntite(nomVaisseau)).deposer(badge);
    }

    /**
     * Factory de VaisseauSpatial
     */
    @Override
    public void creerPiece(String nom, Monde m) throws ITIAventureException{
        new VaisseauSpatial(nom, m);
    }

    /**
     * Factory de Alien
     */
    @Override
    public void creerMonstre(String nom, int pointVie, int pointForce, String nomVaisseau, Monde m)
                            throws ITIAventureException{
        new Alien(nom, m, pointVie, pointForce, (VaisseauSpatial)m.getEntite(nomVaisseau));
    }
}
