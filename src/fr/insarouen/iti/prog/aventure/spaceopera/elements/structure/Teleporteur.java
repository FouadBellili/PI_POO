package fr.insarouen.iti.prog.aventure.spaceopera.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.spaceopera.Galaxie;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.objets.LecteurBadge;
import fr.insarouen.iti.prog.aventure.spaceopera.elements.structure.VaisseauSpatial;
import fr.insarouen.iti.prog.aventure.ITIAventureException;


/**
 * Classe de Teleporteur, possède le même fonctionnement que Porte, sa classe mère
 * @see Porte
 */
public class Teleporteur extends Porte {

    /**
     * Constructeur de Teleporteur avec un LecteurBadge.
     * @param nom un String du nom du Teleporteur
     * @param galaxie un Monde contenant le Teleporteur
     * @param lecteur un LecteurBadge permettant de verrouiller le Teleporteur
     * @param vaisseauA le premier VaiseauSpatial
     * @param vaisseauB le deuxième VaiseauSpatial
     * @exception ITIAventureException
     */
    public Teleporteur(String nom, Monde galaxie, LecteurBadge lecteur, VaisseauSpatial vaisseauA, VaisseauSpatial vaisseauB)
                        throws ITIAventureException{
        super(nom, galaxie, lecteur, vaisseauA, vaisseauB);
    }

    /**
     * Constructeur de Teleporteur sans un LecteurBadge.
     * @param nom un String du nom du Teleporteur
     * @param galaxie un Monde contenant le Teleporteur
     * @param vaisseauA le premier VaiseauSpatial
     * @param vaiseauB le deuxième VaiseauSpatial
     * @exception ITIAventureException
     */
    public Teleporteur(String nom, Monde galaxie, VaisseauSpatial vaisseauA, VaisseauSpatial vaisseauB)
                        throws ITIAventureException{
        super(nom, galaxie, vaisseauA, vaisseauB);
    }
}