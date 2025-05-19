package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;


public interface ITIFactory {

    public Monde creerMonde(String nom) throws ITIAventureException;

    public void creerPorteSerrure(String nom, String nomPieceA, String nomPieceB, Monde m)
                                  throws ITIAventureException;

    public void creerPorte(String nom, String nomPieceA, String nomPieceB, Monde m)
                           throws ITIAventureException;
    
    public void creerPiece(String nom, Monde m) throws ITIAventureException;

    public void creerCle(String nomPorte, String NomPiece, Monde m) throws ITIAventureException;

    public void creerMonstre(String nom, int pointVie, int pointForce, String nomPiece, Monde m)
                            throws ITIAventureException;
}