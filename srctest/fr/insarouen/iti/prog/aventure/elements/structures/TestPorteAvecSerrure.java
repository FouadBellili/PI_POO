package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

public class TestPorteAvecSerrure {

    public static Monde m;
    public static Piece pA;
    public static Piece pB;
    public static Serrure serrure;
    public static Porte porte;
    public static Porte portePDB;
    public static Porte porte2;
    public static PiedDeBiche piedDB;
    public static Cle cle;

    @BeforeClass
    public static void beforeClass_test() throws NomDEntiteDejaUtiliseDansLeMondeException{
        m = new Monde("MondePorte");
        pA = new Piece("pieceEntree", m);
        pB = new Piece("pieceSortie", m);
        piedDB = new PiedDeBiche("Pied de Biche", m);

        serrure = new Serrure(m);
        porte = new Porte("laPorte", m, serrure, pA, pB);
        portePDB = new Porte("PorteAEnfoncer", m, new Serrure(m), pA, pB);
        porte2 = new Porte("laPorteSansSerrure", m, pA, pB);
        cle = serrure.creerCle();
    }

    @Test
    public void test_constructeur() throws NomDEntiteDejaUtiliseDansLeMondeException{
        Porte porteTest = new Porte("laPorte_TestConstruct", m, new Serrure(m), pA, pB);
        assertThat(porteTest.getSerrure().getEtat(), equalTo(Etat.VERROUILLE));
    }

    @Test
    public void test_getSerrure() {
        assertThat(porte.getSerrure(), equalTo(serrure));
    }

    @Test
    public void test_activerAvec() throws ActivationImpossibleException {
        assertThat(porte.getEtat(), equalTo(Etat.VERROUILLE));
        porte.activerAvec(cle);
        assertThat(porte.getSerrure().getEtat(), equalTo(Etat.DEVERROUILLE));
        assertThat(porte.getEtat(), equalTo(Etat.OUVERT));
        porte.activer();
        assertThat(porte.getEtat(), equalTo(Etat.FERME));
        porte.activerAvec(cle);
        assertThat(porte.getSerrure().getEtat(), equalTo(Etat.VERROUILLE));
        assertThat(porte.getEtat(), equalTo(Etat.VERROUILLE));
    }

    @Test
    public void test_activerAvecPdB() throws ActivationImpossibleException {
        portePDB.activerAvec(piedDB);
        assertThat(portePDB.getSerrure(), equalTo(null));
        assertThat(portePDB.getEtat(), equalTo(Etat.OUVERT));
        portePDB.activer();
        assertThat(portePDB.getEtat(), equalTo(Etat.FERME));
    }

    @Test (expected = ActivationImpossibleException.class)
    public void test_activableAvecException() throws NomDEntiteDejaUtiliseDansLeMondeException, ActivationImpossibleException{
        porte.activerAvec(new ObjetTest_PorteAvecS_D("un objet", m));
    }

    @Test (expected = ActivationImpossibleException.class)
    public void test_activableAvecSansSerrureException() throws ActivationImpossibleException{
        porte2.activerAvec(cle);
    }

    @Test 
    public void test_activableAvec () throws NomDEntiteDejaUtiliseDansLeMondeException, ActivationImpossibleException {
        assertThat(porte.activableAvec(cle), is(true));
        assertThat(porte.activableAvec(new ObjetTest_PorteAvecS_D("un objet2", m)), is(false));
    }
}

class ObjetTest_PorteAvecS_D extends Objet{
    public ObjetTest_PorteAvecS_D(String nom, Monde mon) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, mon);
    }

    @Override
    public boolean estDeplacable(){
        return true;
    }
}