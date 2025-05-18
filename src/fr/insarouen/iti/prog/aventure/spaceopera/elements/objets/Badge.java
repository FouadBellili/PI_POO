package fr.insarouen.iti.prog.aventure.spaceopera.elements.objets;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class Badge extends Cle {

    protected Badge(String nom, Galaxie galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }
}