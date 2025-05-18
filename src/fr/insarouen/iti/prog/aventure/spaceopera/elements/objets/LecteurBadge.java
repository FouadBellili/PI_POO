package fr.insarouen.iti.prog.aventure.spaceopera.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class LecteurBadge extends Serrure {

    public LecteurBadge(String nom, Galaxie galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }

    public LecteurBadge(Galaxie galaxie) throws ITIAventureException{
        super(galaxie);
    }
}