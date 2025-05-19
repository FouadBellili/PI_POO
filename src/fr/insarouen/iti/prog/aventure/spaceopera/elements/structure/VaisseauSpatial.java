package fr.insarouen.iti.prog.aventure.spaceopera.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class VaisseauSpatial extends Piece {

    public VaisseauSpatial(String nom, Monde galaxie) throws ITIAventureException{
        super(nom, galaxie);
    }
}