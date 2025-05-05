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
import java.sql.*;

/**
 * Classe de l'enregistreur d'une partie en cours.
 * @see Enregistreur
 */
public class EnregistreurBD implements Enregistreur {

    /**
     * Flux de sortie d'Objets
     */
    private Connection connection;
    private PreparedStatement pst;

    /**
     * Constructeur de l'enregistreur 
     * @param oos ObjectOutputStream flux de sortie des objets.
     */
    public EnregistreurBD() throws SQLException{
        this.connection = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt5","grtt5","grtt5");
        this.pst = connection.prepareStatement("SELECT * FROM Monde");
        ResultSet laTable = this.pst.executeQuery();
        while ( laTable.next()){
            
            String monde = laTable.getString( "nom" );
            System.out.println( String.format( ("%s" ) , monde));
        }
        this.pst.close();
        connection.close();
    }

    /**
     * Methode d'enregistrement
     * @param m le Monde à enregistrer
     * @see Enregistreur
     */
    @Override
    public void enregistrer(Monde m, Collection<ConditionDeFin> conditions){
       
    }
}