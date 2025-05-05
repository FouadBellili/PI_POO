package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie; 

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;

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
import static org.hamcrest.CoreMatchers.not;

public class TestSerrure {

    public static Monde m;
    public static Serrure serr;
    public static Serrure serr2;
    public static Cle cle1;
    public static Cle cle2;

    @BeforeClass
    public static void test_init() throws NomDEntiteDejaUtiliseDansLeMondeException{
        m = new Monde("Cordonnerie");
        serr = new Serrure(m);
        serr2 = new Serrure("maSerrure", m);
        cle1 = serr.creerCle();
        cle2 = serr2.creerCle();
    }

    @Before
    public void test_clean() throws ActivationException {
        if (serr.getEtat().equals(Etat.DEVERROUILLE)){
            serr.activerAvec(cle1);
        }
    }

    @Test
    public void test_constructeurCle() throws NomDEntiteDejaUtiliseDansLeMondeException{
        assertThat(serr.getEtat(), equalTo(Etat.VERROUILLE));
        assertThat(serr.estDeplacable(), is(false));
        assertThat(serr.creerCle(), equalTo(null));
    }

    @Test
    public void test_activation() throws ActivationException {
        assertThat(serr.getEtat(), equalTo(Etat.VERROUILLE));
        serr.activerAvec(cle1);
        assertThat(serr.getEtat(), equalTo(Etat.DEVERROUILLE));
        serr.activerAvec(cle1);
        assertThat(serr.getEtat(), equalTo(Etat.VERROUILLE));
    }

    @Test
    public void test_activableAvec(){
        assertThat(serr.activableAvec(cle1), is(true));
        assertThat(serr.activableAvec(cle2), is(false));
    }

    @Test(expected=ActivationImpossibleAvecObjetException.class)
    public void test_activationObjetException() throws ActivationException{
        serr.activerAvec(cle2);
    }

    @Test(expected=ActivationImpossibleException.class)
    public void test_activationException() throws ActivationException {
        serr.activer();
    }

}