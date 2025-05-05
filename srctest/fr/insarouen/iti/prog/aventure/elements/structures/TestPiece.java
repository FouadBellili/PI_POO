package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.MatcherAssert.assertThat;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.not;

public class TestPiece {

    public static Monde mon;

    public static Piece pie;
    public static Piece pie2;

    public static Porte porte;
    public static VivantTest viv1;
    public static VivantTest viv2;

    public static ObjetTestD obj1;
    public static ObjetTestD obj2;
    public static ObjetTestND obj3;

    @BeforeClass
    public static void avantTest() throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException{
        mon = new Monde("Polynésie française");
        pie = new Piece("Tahiti", mon);
        pie2 = new Piece("Polynésie", mon);

        porte = new Porte("barriereCorail", mon, pie, pie2);
        viv1 = new VivantTest("Maui", mon, 15, 15, pie);
        viv2 = new VivantTest("Vaiana", mon, 5, 5, new Piece("unePiece", mon));
        obj1 = new ObjetTestD("Hameçon", mon);
        obj2 = new ObjetTestD("Pirogue", mon);
        obj3 = new ObjetTestND("Truc", mon);
        pie.deposer(obj1);
        pie.deposer(obj3);

        pie.addPorte(porte);
        pie2.addPorte(porte);
    }

    @Before
    public void initTest() throws VivantAbsentDeLaPieceException{
        if (!pie.contientVivant(viv1)){
            pie.entrer(viv1);
        }
        if (!pie.contientObjet(obj1)){
            pie.deposer(obj1);
        }
    }

    @After
    public void cleanTest() throws VivantAbsentDeLaPieceException, ObjetAbsentDeLaPieceException,
                                   ObjetNonDeplacableException {
        if (pie.contientVivant(viv2)){
            pie.sortir(viv2);
        }
        if (pie.contientObjet(obj2)){
            pie.retirer(obj2);
        }
    }

    //Objet
    @Test
    public void testContientObjet() {
        assertThat(pie.contientObjet(obj1), is(true));
    }

    @Test
    public void testPasContientObjet() {
        assertThat(pie.contientObjet(obj2), is(false));
    }

    @Test
    public void testDeposer() {
        assertThat(pie.getObjets(), not(containsInAnyOrder(obj2, obj3, obj1)));
        pie.deposer(obj2);
        assertThat(pie.getObjets(), containsInAnyOrder(obj2, obj3, obj1));
    }

    @Test
    public void testRetirer() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        assertThat(pie.getObjets(), containsInAnyOrder(obj1, obj3));
        assertThat(pie.retirer(obj1), equalTo(obj1));
        assertThat(pie.getObjets(), not(containsInAnyOrder(obj1, obj3)));
    }

    @Test
    public void testGetObjet() {
        assertThat(pie.getObjets(), containsInAnyOrder(obj1, obj3));
    }

    //Vivant
    @Test
    public void testContientVivantV() {
        assertThat(pie.contientVivant(viv1), is(true));
    }

    @Test
    public void testContientVivantF() {
        assertThat(pie.contientVivant(viv2), is(false));
    }

    @Test
    public void testGetVivant() {
        assertThat(pie.getVivants(), containsInAnyOrder(viv1));
    }

    @Test (expected = ObjetNonDeplacableException.class)
    public void testRetirerException1() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        pie.retirer(obj3);
    }

    @Test (expected = ObjetAbsentDeLaPieceException.class)
    public void testRetirerException2() throws ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
        pie.retirer(obj1);
        pie.retirer(obj1);
    }

    @Test
    public void test_porte() {
        assertThat(pie.aLaPorte(porte), is(true));
    }

    @Test
    public void test_porteString() {
        assertThat(pie.aLaPorte(porte.getNom()), is(true));
    }

    @Test
    public void test_aLaPorteF() throws NomDEntiteDejaUtiliseDansLeMondeException{
        assertThat(pie.aLaPorte(new Porte("faussePorte", mon, new Piece("pieceTemp", mon), new Piece("pieceTemp2", mon))), is(false));
    }

    @Test
    public void test_aLaPorteStringF() {
        assertThat(pie.aLaPorte("faussePorte"), is(false));
    }

    @Test
    public void test_getPortes() {
        assertThat(pie.getPortes(), containsInAnyOrder(porte));
    }

   @Test
   public void testEntrer() throws VivantAbsentDeLaPieceException{
         pie.entrer(viv2);
         assertThat(pie.getVivants(), containsInAnyOrder(viv2, viv1));
         assertThat(viv2.getPiece(), equalTo(pie));
   }

    @Test
    public void testSortir() throws VivantAbsentDeLaPieceException{
        assertThat(pie.sortir(viv1), equalTo(viv1));
        assertThat(pie.getVivants(), is(empty()));
        assertThat(viv1.getPiece(), equalTo(null));
    }

    @Test
    public void testSortirString() throws VivantAbsentDeLaPieceException{
        assertThat(pie.sortir(viv1.getNom()), equalTo(viv1));
        assertThat(pie.getVivants(), is(empty()));
        assertThat(viv1.getPiece(), equalTo(null));
    }

    @Test(expected=VivantAbsentDeLaPieceException.class)
    public void testSortirStringEx() throws VivantAbsentDeLaPieceException{
        assertThat(pie.sortir(viv2.getNom()), equalTo(viv1));
    }

    @Test(expected=VivantAbsentDeLaPieceException.class)
    public void testSortirEx() throws VivantAbsentDeLaPieceException{
        assertThat(pie.sortir(viv2), equalTo(viv1));
    }
}

class ObjetTestD extends Objet{
    public ObjetTestD(String nom, Monde mon) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, mon);
    }

    @Override
    public boolean estDeplacable(){
        return true;
    }
}

class ObjetTestND extends Objet{
    public ObjetTestND(String nom, Monde mon) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, mon);
    }

    @Override
    public boolean estDeplacable(){
        return false;
    }
}

class VivantTest extends Vivant{

    public VivantTest(String nom, Monde m, int pForce, int pVie, Piece p, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                                              VivantAbsentDeLaPieceException{
        super(nom, m, pForce, pVie, p, objets);
    }

    public VivantTest(String nom, Monde m, int pForce, int pVie, Piece p) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                             VivantAbsentDeLaPieceException{
        this(nom, m, pForce, pVie, p, new Objet[0]); 
    }

    @Override
    public void executer(){}
}


// ========================================
//     NOTES GENERALES
// ========================================

// Tes tests peuvent evaluer des trucs simples (une egalite, la presence ou l'absence d'un objet dans un tableau ou si un booleen est vrai ou faux)
// Ils ne peuvent donc que s'assurer que l'etat apres l'execution d'une procedure est celui attendu (apparition d'un objet dans un tableau par exemple)
// Ou bien comparer le resultat d'une fonction mais seulement si celle-ci ne retourne pas void
//
//Il faut que tous tes tests soient indépendants parce qu'ils ne sont pas forcément exécutés dans l'ordre d'implémentation
//D'ou l'utilisation de @Before et @After
//
//Oublie pas de tester les exceptions. Pour cela il faut l'annotation @Test(expected = NomDeLException.class) à la place de @Test
//Puis tu lances la methode qui doit lever l'exception
//
//Oublie pas de rajouter les "throws Exception" à la fin de toutes les signatures des fonctions des tests lorsque c'est nécessaire
//Hesite pas à t'inspirer de TestVivant.java normalement il fonctionne bien
//
// Dernier truc !!!
// J'ai changé la signature de getObjet pour getObjets (aveec un s) parce que c'est semantiquement plus juste
// Mais normalement j'ai fait toutes les modifs nécessaires