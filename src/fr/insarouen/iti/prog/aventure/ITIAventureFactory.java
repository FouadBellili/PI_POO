package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Factory permettant la creation d'entites
 */
public class ITIAventureFactory implements ITIFactory{

    /**
     * Factory de Monde
     * @return Monde instance d'un Monde
     */
    @Override
    public Monde creerMonde(String nom) throws ITIAventureException{
        return new Monde(nom);
    }

    /**
     * Factory de Porte avec Serrure
     */
    @Override
    public void creerPorteSerrure(String nom, String nomPieceA, String nomPieceB, Monde m)
                                  throws ITIAventureException{
        new Porte(nom, m, new Serrure(m), (Piece)m.getEntite(nomPieceA), (Piece)m.getEntite(nomPieceB));
    }

    /**
     * Factory de Porte
     */
    @Override
    public void creerPorte(String nom, String nomPieceA, String nomPieceB, Monde m)
                          throws ITIAventureException{
        new Porte(nom, m, (Piece)m.getEntite(nomPieceA), (Piece)m.getEntite(nomPieceB));
    }

    /**
     * Factory de Cle
     */
    @Override
    public void creerCle(String nomPorte, String nomPiece, Monde m) throws ITIAventureException{
        Cle cle = ((Porte)m.getEntite(nomPorte)).getSerrure().creerCle();
        ((Piece)m.getEntite(nomPiece)).deposer(cle);
    } 

    /**
     * Factory de Piece
     */
    @Override
    public void creerPiece(String nom, Monde m) throws ITIAventureException{
        new Piece(nom, m);
    }

    /**
     * Factory de Monstre
     */
    @Override
    public void creerMonstre(String nom, int pointVie, int pointForce, String nomPiece, Monde m)
                            throws ITIAventureException{
        new Monstre(nom, m, pointVie, pointForce, (Piece)m.getEntite(nomPiece));
    }
}