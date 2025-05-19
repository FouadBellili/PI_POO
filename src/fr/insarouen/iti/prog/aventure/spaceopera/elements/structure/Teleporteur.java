package fr.insarouen.iti.prog.aventure.spaceopera.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.LecteurBadge;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class Teleporteur extends Porte {

    public Teleporteur(String nom, Monde galaxie, LecteurBadge lecteur, VaisseauSpatial vaisseauA, VaisseauSpatial vaisseauB)
                        throws ITIAventureException{
        super(nom, galaxie, lecteur, vaisseauA, vaisseauB);
    }

    public Teleporteur(String nom, Monde galaxie, VaisseauSpatial vaisseauA, VaisseauSpatial vaisseauB)
                        throws ITIAventureException{
        super(nom, galaxie, vaisseauA, vaisseauB);
    }
}