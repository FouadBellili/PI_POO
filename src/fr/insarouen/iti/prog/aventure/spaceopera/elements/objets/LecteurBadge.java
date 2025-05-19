package fr.insarouen.iti.prog.aventure.spaceopera.elements.objets;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.Badge;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class LecteurBadge extends Serrure {

    private Badge leBadge; 

    public LecteurBadge(String nom, Monde galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }

    public LecteurBadge(Monde galaxie) throws ITIAventureException{
        super(galaxie);
    }

    public Badge creerBadge() throws ITIAventureException{
        if (this.leBadge == null) {
            return this.leBadge = new Badge(super.getMonde().genererNom("Badge"), super.getMonde());
        }
        else{
            return null;
        }
    }
}