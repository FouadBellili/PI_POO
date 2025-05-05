package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.ActivationException;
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

public class TestPorte {

    public static Monde m;
    public static Piece pA;
    public static Piece pB;
    public static Porte porte;

    @BeforeClass
    public static void beforeClass_test() throws NomDEntiteDejaUtiliseDansLeMondeException{
        m = new Monde("MondePorte");
        pA = new Piece("pieceEntree", m);
        pB = new Piece("pieceSortie", m);

        porte = new Porte("laPorte", m, pA, pB);
    }

    @Test
    public void test_constructeur(){
        assertThat(porte.getEtat(), equalTo(Etat.FERME));
        assertThat(porte.getSerrure(), equalTo(null));
    }

    @Test
    public void test_getPieceAutreCote(){
        assertThat(porte.getPieceAutreCote(pA), equalTo(pB));
        assertThat(porte.getPieceAutreCote(pB), equalTo(pA));
    }

    @Test
    public void test_activer() throws ActivationException {
        porte.activer();
        assertThat(porte.getEtat(), equalTo(Etat.OUVERT));
        porte.activer();
        assertThat(porte.getEtat(), equalTo(Etat.FERME));
    }

    @Test
    public void test_activable() throws NomDEntiteDejaUtiliseDansLeMondeException, ActivationException {
        assertThat(porte.activableAvec(new ObjetTest_PorteD("objetTest", m)), is(false));
    }

    @Test(expected = ActivationImpossibleAvecObjetException.class)
    public void test_activerException() throws NomDEntiteDejaUtiliseDansLeMondeException,
                                               ActivationImpossibleException{
        porte.activerAvec(new ObjetTest_PorteD("objetTest2", m));
    }
}

class ObjetTest_PorteD extends Objet{
    public ObjetTest_PorteD(String nom, Monde mon) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, mon);
    }

    @Override
    public boolean estDeplacable(){
        return true;
    }
}