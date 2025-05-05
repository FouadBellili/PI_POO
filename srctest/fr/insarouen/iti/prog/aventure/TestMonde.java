package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

import org.junit.BeforeClass;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;


public class TestMonde {

    public static Monde mondeCool;
    public static Monde mondeNul;

    @BeforeClass 
    public static void avantTest() throws NomDEntiteDejaUtiliseDansLeMondeException {
        mondeCool = new Monde("Monde Cool");
        mondeNul = new Monde("Monde Nul");
    }

    @Test
    public void test_constructeur(){
        assertThat(mondeCool.getNom(), equalTo("Monde Cool"));
    }

    @Test
    public void test_ajouterEntite() throws NomDEntiteDejaUtiliseDansLeMondeException,
                                            EntiteDejaDansUnAutreMondeException {
        EntiteTest entite = new EntiteTest("entite Cool", mondeCool);
        assertThat(mondeCool.getEntite("entite Cool"), equalTo(entite));
    }

    @Test (expected = EntiteDejaDansUnAutreMondeException.class)
    public void test_ajouterEntiteExceptionMonde () throws NomDEntiteDejaUtiliseDansLeMondeException,
                                            EntiteDejaDansUnAutreMondeException {
        EntiteTest entite2 = new EntiteTest("entite Nulle", mondeNul);
        mondeCool.ajouter(entite2);
    }

    @Test (expected = NomDEntiteDejaUtiliseDansLeMondeException.class)
    public void test_ajouterEntiteExceptionNom () throws NomDEntiteDejaUtiliseDansLeMondeException,
                                            EntiteDejaDansUnAutreMondeException {
        EntiteTest entite3 = new EntiteTest("entite Cool", mondeCool);
    }

    // @Test
    // public void test_genererNom(){
    //     for (int i = 0; i<50; i++){
    //         mondeCool.ajouter(new Entite(mondeCool.genererNom()){});
    //         assertThat(mondeCool.getEntite(mondeCool.genererNom()), equalTo(null));
    //     }
    // }
}

class EntiteTest extends Entite{
    public EntiteTest(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, m);
    }
}