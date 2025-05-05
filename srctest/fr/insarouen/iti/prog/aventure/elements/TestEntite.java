package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


public class TestEntite {

    public static Monde m;
    public static EntiteTest entite1;
    public static EntiteTest entite2;
    public static EntiteTest entite3;

    @BeforeClass 
    public static void avantTest() throws NomDEntiteDejaUtiliseDansLeMondeException {
        m = new Monde("Tchernobite");
        entite1 = new EntiteTest("Billy", m);
        entite2 = new EntiteTest("Bob", m);
    }

    @Test
    public void testGetNom() {
        assertThat(entite1.getNom(), equalTo("Billy")); 
    }

    @Test
    public void testGetmonde() {
        assertThat(entite1.getMonde(), equalTo(m));
    }

    @Test
    public void testEqualsV() {
        assertThat(entite1.equals(entite1), is(true));
    }

    @Test
    public void testEqualsF() {
        assertThat(entite1.equals(entite2), is(false));
    }

    @Test(expected = NomDEntiteDejaUtiliseDansLeMondeException.class)
    public void testNomDejaUtiliseException() throws NomDEntiteDejaUtiliseDansLeMondeException{
        EntiteTest e = new EntiteTest("Billy", m);
    }
}

class EntiteTest extends Entite{
    public EntiteTest(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, m);
    }
}