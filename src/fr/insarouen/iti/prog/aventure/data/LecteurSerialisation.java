package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;
import java.util.Scanner;

import java.io.Reader;
import java.io.Serializable;
import java.io.ObjectInputStream;
import java.io.IOException;

/**
 * Classe du Lecteur d'une partie sérialisée
 * @see Lecteur
 */
public class LecteurSerialisation implements Lecteur{

    /**
     * Flux d'entrée d'objets.
     */
    private ObjectInputStream ois_f;

    /**
     * Constructeur du Lecteur.
     * @param ois ObjectInputStream flux d'entrée des objets à désérialiser.
     */
    public LecteurSerialisation(ObjectInputStream ois){
        this.ois_f = ois;
    }

    /**
     * Méthode de création d'un monde à partir de la désérialisation.
     * @return Monde
     * @exception IOException levée s'il y a une erreur de lecture.
     * @exception ClassNotFoundException levée s'il y a une classe non reconnue
     */
    @Override
    public Monde getMonde() throws IOException, java.lang.ClassNotFoundException{
        return (Monde)this.ois_f.readObject();
    }

    /**
     * Lecture des Conditions de fin
     * @return Collection des conditions de fin.
     * @exception IOException levée s'il y a une erreur de lecture.
     * @exception ClassNotFoundException levée s'il y a une classe non reconnue
     */
    @Override
    @SuppressWarnings("unchecked")
    public Collection<ConditionDeFin> getConditionsDeFin() throws IOException, java.lang.ClassNotFoundException{
        Object obj = this.ois_f.readObject();
        if (obj instanceof Collection<?>) {
            Collection<?> collection = (Collection<?>) obj;
            for (Object o : collection) {
                if (!(o instanceof ConditionDeFin)) {
                    throw new ClassCastException("---> L'élément n'est pas de type ConditionDeFin");
                }
            }
            return (Collection<ConditionDeFin>) collection;
        } else {
            throw new ClassCastException("---> L'objet lu n'est pas une Collection");
        }
    }
}