package fr.insarouen.iti.prog.aventure.spaceopera.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Monstre dans spaceopera
 * @see Monstre 
 */
public class Alien extends Monstre {

    /**
     * Constructeur de l'Alien.
     * @param nom Nom de l'Alien.
     * @param galaxie Monde auquel l'Alien est rattaché.
     * @param pForce point de Force de l'Alien.
     * @param pVie point de Vie de l'Alien.
     * @param VaisseauSpatial Vaisseau dans laquelle apparait l'Alien.
     */
    public Alien(String nom, Monde galaxie, int pForce, int pVie, VaisseauSpatial vaisseau)
        throws ITIAventureException{
        super(nom, galaxie, pForce, pVie, vaisseau);
    }
}