package fr.insarouen.iti.prog.aventure;

import java.sql.*;
import fr.insarouen.iti.prog.aventure.data.EnregistreurBD;
import fr.insarouen.iti.prog.aventure.Monde;

public class MainTestBD{

    public static void main(String[] args) throws SQLException{
        EnregistreurBD enr = new EnregistreurBD();
        Monde monde = new Monde("Test");
        enr.enregistrer(monde, null);
        
    }
}
