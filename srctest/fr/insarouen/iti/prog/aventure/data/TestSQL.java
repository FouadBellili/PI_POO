package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde; 
import fr.insarouen.iti.prog.aventure.elements.Entite; 
import fr.insarouen.iti.prog.aventure.elements.structure.Piece; 
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain; 
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

import fr.insarouen.iti.prog.aventure.data.EnregistreurBD;
import fr.insarouen.iti.prog.aventure.data.LecteurBD;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

import java.util.Collection;
import java.util.ArrayList;

import org.junit.BeforeClass;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestSQL { 

    private static Monde monde;
    private static Monde monde2;
    private static Piece piece2;
    private static Piece piece1;
    private static PiedDeBiche pdb1;
    private static PiedDeBiche pdb2;
    private static Porte porte;
    private static JoueurHumain joueur;

    private static EnregistreurBD record; 
    private static LecteurBD reader; 

    @BeforeClass
    public static void  init() throws ITIAventureException, SQLException{
        monde = new Monde("testmonde_2");
        piece1 = new Piece("piece", monde);
        piece2 = new Piece("piece2", monde);

        porte = new Porte(monde.genererNom("Porte"), monde, piece1, piece2);

        pdb1 = new PiedDeBiche(monde.genererNom("PDB"), monde);
        pdb2 = new PiedDeBiche(monde.genererNom("PDB"), monde);
        piece1.deposer(pdb1);
        joueur = new JoueurHumain("j1", monde, 10, 20, piece2, pdb2);

        Connection conn = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt5", "grtt5", "grtt5");

        record = new EnregistreurBD(conn);
        reader = new LecteurBD(conn);

        record.enregistrer(monde, null);
        monde2 = reader.getMonde();
    }

    @Test
    public void testLecture(){
        Collection<Entite> listeEntites = new ArrayList<Entite>();
        listeEntites = monde2.getEntites();
        // System.out.println("");
        // System.out.println(monde);
        // System.out.println(monde2);
        for (Entite e : listeEntites){
            // System.out.println(e);
            assertThat(e.toString(), equalTo(monde.getEntite(e.getNom()).toString()));
        }
    }
}