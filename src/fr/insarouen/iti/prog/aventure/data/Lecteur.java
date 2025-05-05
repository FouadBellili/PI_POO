package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;


/**
 * Interface permettant la création d'un monde.
 */
public interface Lecteur{

    /**
     * Méthode de création d'un Monde.
     * @return Le monde lu.
     * @exception Throwable ensemble des exceptions liées à l'utilisation des flux d'entrée et des instanciations.
     */
    public abstract Monde getMonde() throws Throwable;

    /**
     * Accesseur des conditons de fin de la partie.
     * @return L'ensemble des Conditions de fin.
     * @throws Throwable pour les erreurs de lecture.
     */
    public abstract Collection<ConditionDeFin> getConditionsDeFin() throws Throwable;
}