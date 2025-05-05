package fr.insarouen.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;
import java.util.Scanner;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

//Ordre : Monde - Piece - Porte - Objets - Vivant - Joueur

/**
 * Classe du Lecteur depuis la base de donnée
 * @see Lecteur
 */
 public class LecteurBD implements Lecteur{

    /**
     * Connection à la base
     */
    Connection connection;

    /**
     * Statement
     */
    PreparedStatement pst;

    public LecteurBD(String url){
        this.connection = DriverManager.getConnection(url);
    }

    private getSQL(String nomClass, String nom){
        this.pst = this.connection.preparedStatement(String.format("SELECT *
                                                                    FROM %s
                                                                    WHERE nomMonde = %s",
                                                                    nomClass, nom));
    }

    @Override
    public Monde getMonde(String nomMonde) throws SQLException {
        this.getSQL("Monde", nomMonde);
        Monde m = new Monde("unMonde");
        
        this.getSQL("Piece", nomMonde);
        ResultSet laTable = this.pst.executeQuery();
        while (laTable.next()){
            Piece p = new Piece(laTable.getString("nom"), nomMonde);
        }

        this.getSQL("Porte", nomMonde);
        laTable = this.pst.executeQuery();
        while (laTable.next()){
            Piece p = new Porte(laTable.getString("nom"),
                                nomMonde,
                                laTable.getString("nomPiece1"),
                                laTable.getString("nomPiece1"));
        }

        this.getSQL("PiedDeBiche", nomMonde);
        laTable = this.pst.executeQuery();
        while (laTable.next()){
            Piece p = new PiedDeBiche(laTable.getString("nom"), nomMonde);
        }

        // this.getSQL("JoueurHumain", nomMonde);
        // laTable = this.pst.executeQuery();
        // while (laTable.next()){
        //     Piece p = new JoueurHumain(laTable.getString("nom"),
        //                                 nomMonde, 
        //                                 laTable.getString("nom"));
        // }
    }
}