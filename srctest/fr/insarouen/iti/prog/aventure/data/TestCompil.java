package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.FichierStructure;
import fr.insarouen.iti.prog.aventure.data.compil.analyseurs.semantique.VariableNonDéfinieException;
import fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait.*;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.conditions.ConjonctionConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantMort;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPieceEtPossedeObjets;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.Entite;

import fr.insarouen.iti.prog.aventure.data.LecteurCompil;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import java.io.FileReader;
import java.io.Reader;
import java.io.FileNotFoundException;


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


public class TestCompil{

    private static Reader fileReader;

    private static Monde m1Test;
    private static Piece bureau_nicosTest;
    private static Piece bureau_dirTest;
    private static Piece bureau_clementTest;
    private static Piece bureau_laurentTest;
    private static Piece couloirTest;
    private static Porte porte1Test;
    private static Porte porte2Test;
    private static Porte porte3Test;
    private static Porte porte4Test;
    private static Porte trapeTest;
    private static Porte passage_secretTest;
    private static Cle cle1Test;
    private static Cle cle2Test;
    private static JoueurHumain etudiantTest;
    private static ConditionDeFin cdf1Test;
    private static ConditionDeFin cdf2Test;
    private static LecteurCompil lecteur;
    private static Monde m1;
    private static Serrure s1;
    private static Serrure s2;

    @BeforeClass
    public static void  init() throws Throwable{

        fileReader = new FileReader("exemple.cfg");

        m1Test = new Monde("LeMondeImpitoyabledITI");
        bureau_nicosTest = new Piece("BureauDesNicolas", m1Test);
        bureau_dirTest = new Piece("BureauDuDirecteur", m1Test);
        bureau_clementTest = new Piece("BureauDeClement", m1Test);
        bureau_laurentTest = new Piece("BureauDeLaurent", m1Test);
        couloirTest = new Piece("Couloir",m1Test);
        s1 = new Serrure(m1Test);
        s2 = new Serrure(m1Test);
        porte1Test = new Porte( "Porte1",m1Test,s1, bureau_nicosTest, couloirTest);
        porte2Test = new Porte( "Porte2",m1Test,s2, bureau_dirTest, couloirTest);
        porte3Test= new Porte("Porte3", m1Test, bureau_clementTest, couloirTest);
        porte4Test = new Porte( "Porte4",m1Test, bureau_laurentTest, couloirTest);
        trapeTest = new Porte( "Trape",m1Test, bureau_clementTest, bureau_dirTest);
        passage_secretTest = new Porte( "PassageSecret",m1Test, bureau_nicosTest, bureau_laurentTest);
        cle1Test = s1.creerCle();
        cle2Test = s2.creerCle();
        bureau_clementTest.deposer(cle1Test);
        bureau_laurentTest.deposer(cle2Test);
        etudiantTest =new JoueurHumain( "Etudiant",m1Test, 10, 12, couloirTest);
        cdf1Test =new ConditionDeFinVivantDansPiece(EtatDuJeu.SUCCES, etudiantTest, bureau_nicosTest);
        cdf2Test =new ConditionDeFinVivantDansPiece(EtatDuJeu.ECHEC, etudiantTest, bureau_dirTest);
        lecteur = new LecteurCompil(fileReader);
        m1 = lecteur.getMonde();
    }

    @Test
    public void testLectureCompil() throws Throwable {
        Collection<Entite> listeEntites = m1.getEntites();
        for (Entite e : listeEntites) {
            Entite eTest = m1Test.getEntite(e.getNom());
            if (eTest != null) {
                if (!(e instanceof Cle) && !(e instanceof Serrure)) {
                    String eToString = e.toString();
                    String eTestToString = eTest.toString();

                    if (e instanceof Piece) {
                        eToString = eToString.replaceAll("cle@[0-9a-fA-F]+", "cle@xxx");
                        eTestToString = eTestToString.replaceAll("cle@[0-9a-fA-F]+", "cle@xxx");

                        eToString = eToString.replaceAll("serrure@[0-9a-fA-F]+", "serrure@xxx");
                        eTestToString = eTestToString.replaceAll("serrure@[0-9a-fA-F]+", "serrure@xxx");
                    }

                    assertThat(eToString, equalTo(eTestToString));
                }
            }
        }
    }


}
