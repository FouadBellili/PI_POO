package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

//Ordre : Monde - Piece - Porte - Objets - Vivant - Joueur

/**
 * Classe du Lecteur depuis la base de donnée
 */
 public class LecteurBD implements Lecteur {

    /**
     * Connection à la base de données
     */
    Connection connection;

    /**
     * Constructeur de la classe LecteurBD.
     * @param c Connection avec la base.
     * @exception SQLException exceptions liées à SQL.
     */
    public LecteurBD(Connection c) throws SQLException {
        this.connection = c;
    }

    /**
     * Fais la requête sql depuis la base de donnée renseignée par la classe.
     * @param nomClasse nom de la Table que l'ont veut récupérer.
     * @param nom nom du Monde renseignée par l'attribut nomMonde du tuple de la base.
     * @return Un set avec l'ensemble des tuples de la BD correspondant à la requête.
     * @see ResultSet
     * @see Connection#prepareStatement
     */
    private ResultSet getSQL(String nomClasse, String nom) throws SQLException{
        PreparedStatement pst = this.connection.prepareStatement(String.format("SELECT * FROM %s WHERE nomMonde = '%s'",
                                                                    nomClasse, nom));
        return pst.executeQuery();
    }

    /**
     * Reconstruction d'un monde à partir d'une base de donnée
     * @param nomMonde le nom du monde à reconstituer.
     * @return un Monde avec toutes les Entités présentes dans la base de données.
     * @exception SQLException Exceptions liées à SQL.
     * @exception ITIAventureException Exceptions liées à la création des Entités.
     * @see Monde
     */
    public Monde getMonde() throws SQLException, ITIAventureException {
        ResultSet tableObjets;
        ResultSet laTable = this.connection.prepareStatement(String.format("SELECT * FROM monde")).executeQuery();
        Monde m;
        if (laTable.next()){
            m = new Monde(laTable.getString("nom"));
        }
        else {
            m = new Monde("NouveauMonde");
        }

        laTable = this.getSQL("PiedDeBiche", m.getNom());
        while (laTable.next()){
            PiedDeBiche pdb = new PiedDeBiche(laTable.getString("nom"), m);
        }

        laTable = this.getSQL("Piece", m.getNom());
        while (laTable.next()){
            Piece p = new Piece(laTable.getString("nom"), m);
            tableObjets = this.connection.prepareStatement(String.format("SELECT * FROM PieceContient WHERE nomPiece = '%s'",
                                                            p.getNom())).executeQuery();
            while (tableObjets.next()){
                p.deposer((PiedDeBiche)m.getEntite(tableObjets.getString("nomPdb")));
            }
        }

        laTable = this.getSQL("Porte", m.getNom());
        while (laTable.next()){
            Porte p = new Porte(laTable.getString("nom"), m,
                                (Piece)m.getEntite(laTable.getString("nomPiece1")),
                                (Piece)m.getEntite(laTable.getString("nomPiece2")));
        }

        laTable = this.getSQL("JoueurHumain", m.getNom());
        while (laTable.next()){
            JoueurHumain joueur = new JoueurHumain(laTable.getString("nom"), m,
                                                    laTable.getInt("ptVie"),
                                                    laTable.getInt("ptForce"),
                                                    (Piece)m.getEntite(laTable.getString("nomPiece")));
            tableObjets = this.connection.prepareStatement(String.format("SELECT * FROM JoueurPossede WHERE nomJoueur = '%s'",
                                                            joueur.getNom())).executeQuery();
            while (tableObjets.next()){
                joueur.getPiece().deposer((PiedDeBiche)m.getEntite(tableObjets.getString("nomPdb")));
                joueur.prendre((PiedDeBiche)m.getEntite(tableObjets.getString("nomPdb")));
            }
        }

        return m;
    }

    @Override
    public Collection<ConditionDeFin> getConditionsDeFin() throws Throwable{
        return null;
    }

}
