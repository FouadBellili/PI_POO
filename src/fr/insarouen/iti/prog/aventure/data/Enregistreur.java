package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;

/**
 * Interface de la Sérialisation des objets du jeu.
 */
public interface Enregistreur{

    /**
     * Méthode permettant de sérialiser un Monde
     * @param monde Monde à enregistrer.
     * @param conditions Conditions de Fin de la Partie. 
     * @exception Throwable ensemble des exceptions liées à l'utilisation des flux de sortie.
     */
    public abstract void enregistrer(Monde monde, Collection<ConditionDeFin> conditions) throws Throwable;
}