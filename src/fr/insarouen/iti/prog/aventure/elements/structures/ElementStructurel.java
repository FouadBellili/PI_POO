package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Modélise une structure ou un lieu d'un Monde dans lequel des Objet ou des Vivant peuvent se trouver
 * @see Entite
 * @see Monde
 */
public abstract class ElementStructurel extends Entite{

    /**
     * Constructeur de la classe ElementStructurel
     * @param nom le nom une chaine de caractere
     * @param monde le monde un Monde
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite ElementStructurel existe déjà
     */
    public ElementStructurel(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde); 
    }
}