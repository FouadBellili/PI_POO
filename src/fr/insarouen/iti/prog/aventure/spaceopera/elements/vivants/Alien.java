package fr.insarouen.iti.prog.aventure.spaceopera.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class Alien extends Monstre {

    public Alien(String nom, Monde galaxie, int pForce, int pVie, VaisseauSpatial vaisseau)
        throws ITIAventureException{
        super(nom, galaxie, pForce, pVie, vaisseau);
    }
}