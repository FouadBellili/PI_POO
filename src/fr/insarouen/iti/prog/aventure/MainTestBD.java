package fr.insarouen.iti.prog.aventure;

import java.sql.*;
import fr.insarouen.iti.prog.aventure.data.EnregistreurBD;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

public class MainTestBD{

    public static void main(String[] args) throws SQLException, ITIAventureException{
        EnregistreurBD enr = new EnregistreurBD();
        Monde monde = new Monde("Test");
        Piece piece = new Piece("TestPiece", monde);
        enr.enregistrer(monde, null);

    }
}
