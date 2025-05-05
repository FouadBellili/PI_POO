package fr.insarouen.iti.prog.aventure.elements; 

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

import java.io.Serializable;

/**
 * La classe Entité modélise des entités vivantes ou non, qui évoluent dans un monde
 * @see Monde
 * @see Serializable
 */
public abstract class Entite implements Serializable{
    /**
     * nom de L'entité
     */
    private String nomEntite;
    /**
     * le monde dans auquel l'entité est affecté
     */
    private Monde monde;

    /**
     * Constructeur pour la classe Entite
     * @param nouveauNom le nom de l'entité une chaine de caractères
     * @param nouveauMonde le Monde de l'entité
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite existe déjà
     */
    public Entite(String nouveauNom, Monde nouveauMonde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this.nomEntite = nouveauNom;
        this.monde = nouveauMonde;
        try{
            nouveauMonde.ajouter(this);
        }
        catch(EntiteDejaDansUnAutreMondeException e){
            throw new Error("---> Les Entites ne peuvent entrer dans la 4e dimension", e);
        }
    }

    /**
     * Accesseur du nom de l'Entite.
     * @return le nom une chaine de cartactère
     */
    public String getNom() {
        return this.nomEntite;
    }

    /**
     * Accesseur du Monde de l'Entite.
     * @return le monde un Monde
     */
    public Monde getMonde() {
        return this.monde;
    } 

    /**
     * Methode pour obtenir une representation de l'Entite en chaîne de caractères.
     * @return le nom de l'Entité une chaine de caractères
     */
    public String toString() {
        return this.getNom();
    }

    /**
     * Methode qui compare l'Entité à un Objet.
     * On vérifie d'abord la classe puis le nom et le monde de l'Objet par rapport à ceux de l'Entite.
     * 
     * @param O l'objet à comparer un Objet
     * @return un booleen
     */
    public boolean equals(Object O) {
        if (O == null || O.getClass() != this.getClass()){
            return false;
        }
        Entite e = (Entite)O;
        return e.getNom().equals(this.getNom()) && e.getMonde().equals(this.getMonde());
    }
}