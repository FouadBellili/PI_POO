package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;

import java.util.Scanner;
import java.io.Reader;
import java.io.Serializable;
import java.io.ObjectOutputStream;
import java.io.IOException;

/**
 * Classe de l'enregistreur d'une partie en cours.
 * @see Enregistreur
 */
public class EnregistreurSerialisation implements Enregistreur {

    /**
     * Flux de sortie d'Objets
     */
    private ObjectOutputStream oos_f;

    /**
     * Constructeur de l'enregistreur 
     * @param oos ObjectOutputStream flux de sortie des objets.
     */
    public EnregistreurSerialisation(ObjectOutputStream oos){
        this.oos_f = oos;
    }

    /**
     * Methode d'enregistrement
     * @param m le Monde à enregistrer
     * @see Enregistreur
     */
    @Override
    public void enregistrer(Monde m, Collection<ConditionDeFin> conditions){
        try {
            this.oos_f.writeObject(m);
            this.oos_f.writeObject(conditions);
        } catch (IOException e){
            throw new Error("Impossible de charger le Monde", e);
        }
    }
}