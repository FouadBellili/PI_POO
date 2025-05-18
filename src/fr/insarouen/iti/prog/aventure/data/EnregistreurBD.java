package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;


import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

import java.util.Collection;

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
    private PreparedStatement insertMonde;
    private PreparedStatement insertPiece;
    private PreparedStatement insertPorte;
    private PreparedStatement insertPdb;
    private PreparedStatement insertJoueurHumain;
    private PreparedStatement insertJoueurPossede;
    private PreparedStatement insertPieceContient;
    private String[] tables = {"JoueurPossede", "PieceContient", "JoueurHumain", "PiedDeBiche", "Porte", "Piece", "Monde"};

    /**
     * Constructeur de l'enregistreur
     * @param c la connection à la base de données
     * @exception SQLException erreurs liées à la connection SQL.
     */
    public EnregistreurBD(Connection c) throws SQLException {
        this.connection = c;

        for (String nom : tables){
            this.dropTable(this.connection, nom);
        }

        this.insertMonde = connection.prepareStatement("INSERT INTO Monde(nom) VALUES (?)");
        this.insertPiece = connection.prepareStatement("INSERT INTO Piece(nom,nomMonde) VALUES (?,?)");
        this.insertPorte = connection.prepareStatement("INSERT INTO Porte(nom,nomMonde,nomPiece1,nomPiece2,etat) VALUES (?,?,?,?,?)");
        this.insertPdb = connection.prepareStatement("INSERT INTO PiedDeBiche(nom,estDeplacable,nomMonde) VALUES (?,?,?)");
        this.insertJoueurHumain = connection.prepareStatement("INSERT INTO JoueurHumain(nom,ptVie,ptForce,nomMonde,nomPiece) VALUES (?,?,?,?,?)") ;
        this.insertJoueurPossede = connection.prepareStatement("INSERT INTO JoueurPossede(nomJoueur,nomPdb) VALUES (?,?)");
        this.insertPieceContient = connection.prepareStatement("INSERT INTO PieceContient(nomPiece,nomPdb) VALUES (?,?)");

    }

    private void dropTable(Connection connection, String table) throws SQLException {
        connection.prepareStatement(String.format("DELETE FROM %s;", table)).executeUpdate();
    }


    /**
     * Methode d'enregistrement
     * @param m le Monde à enregistrer
     * @param conditions conditions de fin de jeu
     * @see Enregistreur
     * @exception SQLException erreurs liées à la connection SQL.
     */
    @Override
    public void enregistrer(Monde m, Collection<ConditionDeFin> conditions) throws SQLException{

        this.enregistrerMonde(m);
        for(Piece piece : m.getPieces()){
            this.enregistrerPiece(piece);
            }
        for(Porte p : m.getPortes()){
            this.enregistrerPorte(p);
            }
        for(JoueurHumain jh : m.getJoueurHumains()){
            this.enregistrerJoueurHumain(jh);
            }
    }

    private void enregistrerMonde(Monde monde) throws SQLException{
        this.insertMonde.setString(1, monde.getNom());
        this.insertMonde.executeUpdate();
    }

    private void enregistrerPiece(Piece piece)throws SQLException{

        this.insertPiece.setString(1, piece.getNom());
        this.insertPiece.setString(2, piece.getMonde().getNom());
        this.insertPiece.executeUpdate();
        for(Objet o : piece.getObjets()){
            if(o.getClass().equals(PiedDeBiche.class)){
                this.enregistrerPdb(((PiedDeBiche)o));
                this.enregistrerPiecePossede(piece,((PiedDeBiche)o));
            }
        }

    }

    private void enregistrerPorte(Porte porte)throws SQLException{

        this.insertPorte.setString(1, porte.getNom());
        this.insertPorte.setString(2, porte.getMonde().getNom());
        this.insertPorte.setString(3, porte.getPieceA().getNom());
        this.insertPorte.setString(4, porte.getPieceB().getNom());
        this.insertPorte.setString(5, porte.getEtat().toString());
        this.insertPorte.executeUpdate();

    }

    private void enregistrerPdb(PiedDeBiche pdb)throws SQLException{
        this.insertPdb.setString(1, pdb.getNom());
        this.insertPdb.setBoolean(2, pdb.estDeplacable());
        this.insertPdb.setString(3, pdb.getMonde().getNom());
        this.insertPdb.executeUpdate();

    }

    private void enregistrerJoueurHumain(JoueurHumain jh) throws SQLException{

        this.insertJoueurHumain.setString(1, jh.getNom());
        this.insertJoueurHumain.setInt(2, jh.getPointVie());
        this.insertJoueurHumain.setInt(3, jh.getPointForce());
        this.insertJoueurHumain.setString(4, jh.getMonde().getNom());
        this.insertJoueurHumain.setString(5, jh.getPiece().getNom());
        this.insertJoueurHumain.executeUpdate();
        for(Objet o : jh.getObjets()){
            if(o.getClass().equals(PiedDeBiche.class)){
                this.enregistrerPdb(((PiedDeBiche)o));
                this.enregistrerJoueurPossede(jh,((PiedDeBiche)o));
            }
        }

    }

    private void enregistrerJoueurPossede(JoueurHumain jh, PiedDeBiche pdb) throws SQLException{

        this.insertJoueurPossede.setString(1, jh.getNom());
        this.insertJoueurPossede.setString(2, pdb.getNom());
        this.insertJoueurPossede.executeUpdate();

    }

    private void enregistrerPiecePossede(Piece piece, PiedDeBiche pdb) throws SQLException{

        this.insertPieceContient.setString(1, piece.getNom());
        this.insertPieceContient.setString(2, pdb.getNom());
        this.insertPieceContient.executeUpdate();

    }

    private void close()throws SQLException{
        this.insertMonde.close();
        this.insertPiece.close();
        this.insertPorte.close();
        connection.close();
    }
}
