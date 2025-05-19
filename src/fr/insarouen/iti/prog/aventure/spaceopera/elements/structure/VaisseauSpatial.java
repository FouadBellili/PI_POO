package fr.insarouen.iti.prog.aventure.spaceopera.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Pieces de l'univers SpaceOpera
 * @see Piece
 */
public class VaisseauSpatial extends Piece {

    /**
     * Constructeur de la classe Vaisseau.
     * @param nom nom du Vaisseau
     * @param galaxie Monde du vaisseau
     * @exception ITIAventureException Exceptions d'instanciation
     */
    public VaisseauSpatial(String nom, Monde galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }
}