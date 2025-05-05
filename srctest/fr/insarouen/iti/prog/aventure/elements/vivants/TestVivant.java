package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException; 

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.arrayContainingInAnyOrder;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestVivant {

    public static Monde m;
    public static ObjetTestD objet;
    public static ObjetTestD objetDeplacable;
    public static ObjetTestND objetNonDeplacable;
    public static VivantTest lui;
    public static VivantTest him;

    public static Piece p1;
    public static Piece p2;
    public static Porte porte;
    public static Porte faussePorte;

    @BeforeClass
    public static void declaStatic() throws NomDEntiteDejaUtiliseDansLeMondeException, ActivationException,
                                            VivantAbsentDeLaPieceException{
        m = new Monde("4546B");
        objet = new ObjetTestD("chose", m);
        objetDeplacable = new ObjetTestD("chose_deux", m);
        objetNonDeplacable = new ObjetTestND("choseLourde", m);

        p1 = new Piece("salle", m);
        p2 = new Piece("Jevaismourir", m);
        porte = new Porte("Portail", m, p1, p2);
        faussePorte = new Porte("faussePorte", m, new Piece("pieceNulle1", m), new Piece("pieceNulle2", m));
        faussePorte.activer();
        porte.activer();
        lui = new VivantTest("Willy", m, 20, 10, p1);
        him = new VivantTest("Heehee", m, 0, 10, p2, objet);
    }

    @After
    public void nettoyage() throws ActivationException, VivantAbsentDeLaPieceException {
        if (!lui.getPiece().equals(p1)){
            lui.setPiece(p1);
        }
        if (!him.getPiece().equals(p2)){
            him.setPiece(p2);
        }

        if (porte.getEtat() == Etat.FERME){
            porte.activer();
        }
    }

    @Test
    public void test_ConstructeurSansObjet(){
        assertThat(lui.getPointVie(), equalTo(20));
        assertThat(lui.getPointForce(), equalTo(10));
        assertThat(lui.getPiece(), equalTo(p1));
    }

    @Test
    public void test_ConstructeurAvecObjet() throws NomDEntiteDejaUtiliseDansLeMondeException {
        assertThat(him.getPointVie(), equalTo(0));
        assertThat(him.getPointForce(), equalTo(10));
        assertThat(him.getPiece(), equalTo(p2));
        assertThat(him.getObjets(), contains(objet));
    }

    @Test
    public void test_estMortV() throws NomDEntiteDejaUtiliseDansLeMondeException {
        assertThat(him.estMort(), is(true)); 
    }

    @Test
    public void test_estMortF() {
        assertThat(lui.estMort(), is(false)); 
    }

    @Test
    public void test_getObjet() {
        assertThat(him.getObjet(objet.getNom()), equalTo(objet));
    }

    @Test
    public void test_getObjet_ObjetNonPossede() {
        assertThat(him.getObjet(objetDeplacable.getNom()), equalTo(null));
    }

    @Test
    public void test_setPiece() throws VivantAbsentDeLaPieceException{
        lui.setPiece(p2);
        assertThat(lui.getPiece(), equalTo(p2));
    }

    @Test
    public void test_prendre() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException,
                                      ObjetNonPossedeParLeVivantException {
        p1.deposer(objetDeplacable);
        lui.prendre(objetDeplacable);
        assertThat(lui.getObjets(), contains(objetDeplacable));
        lui.deposer(objetDeplacable);
        p1.retirer(objetDeplacable);
    }

    @Test
    public void test_prendreString() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException,
                                            ObjetNonPossedeParLeVivantException{
        p1.deposer(objetDeplacable);
        lui.prendre(objetDeplacable.getNom());
        assertThat(lui.getObjets(), contains(objetDeplacable));
        lui.deposer(objetDeplacable.getNom());
        p1.retirer(objetDeplacable);
    }

    @Test (expected = ObjetNonDeplacableException.class)
    public void test_prendreExceptionNonDeplacable() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        p1.deposer(objetNonDeplacable);
        lui.prendre(objetNonDeplacable);
        p1.retirer(objetNonDeplacable);
    }

    @Test (expected = ObjetAbsentDeLaPieceException.class)
    public void test_prendreExceptionAbsent() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        p1.deposer(objetNonDeplacable);
        lui.prendre(objet);
        p1.retirer(objetNonDeplacable);
    }

    @Test(expected = ObjetNonPossedeParLeVivantException.class)
    public void test_deposerException() throws ObjetNonPossedeParLeVivantException {
        lui.deposer(objet);
    }

    @Test(expected = ObjetNonPossedeParLeVivantException.class)
    public void test_deposerStrException() throws ObjetNonPossedeParLeVivantException {
        lui.deposer(objet.getNom());
    }

    @Test
    public void test_deposer() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException, 
                                      ObjetNonPossedeParLeVivantException {
        assertThat(him.getObjets(), contains(objet));
        him.deposer(objet);
        assertThat(him.getObjets(), not(contains(objet)));
        him.prendre(objet);
    }

    @Test
    public void test_deposerString() throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException, 
                                            ObjetNonPossedeParLeVivantException {
        assertThat(him.getObjets(), contains(objet));
        him.deposer(objet.getNom());
        assertThat(him.getObjets(), not(contains(objet)));
        him.prendre(objet.getNom());
    }

    @Test
    public void test_possede() {
        assertThat(him.possede(objet), is(true));
        assertThat(lui.possede(objet), is (false));
    }

    @Test
    public void test_franchir() throws PorteFermeException, PorteInexistanteDansLaPieceException,
                                       VivantAbsentDeLaPieceException{
        lui.franchir(porte);
        assertThat(lui.getPiece(), equalTo(p2));
        assertThat(p1.contientVivant(lui), is(false));
    }

    @Test
    public void test_franchirString() throws PorteFermeException, PorteInexistanteDansLaPieceException,
                                             VivantAbsentDeLaPieceException{
        lui.franchir(porte.getNom());
        assertThat(lui.getPiece(), equalTo(p2));
        assertThat(p1.contientVivant(lui), is(false));
    }

    @Test(expected = PorteInexistanteDansLaPieceException.class)
    public void test_franchirException() throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException,
                                                PorteFermeException, PorteInexistanteDansLaPieceException {
        lui.franchir(faussePorte);
    }

    @Test(expected = PorteInexistanteDansLaPieceException.class)
    public void test_franchirStringException() throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException,
                                                PorteFermeException, PorteInexistanteDansLaPieceException {
        lui.franchir(faussePorte.getNom());
    }

    @Test(expected = PorteFermeException.class)
    public void test_franchirFermeeException() throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                      ActivationException, VivantAbsentDeLaPieceException,
                                                      PorteFermeException, PorteInexistanteDansLaPieceException {
        porte.activer();
        lui.franchir(porte);
    }

    @Test(expected = PorteFermeException.class)
    public void test_franchirStringFermeeException() throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                      ActivationException, VivantAbsentDeLaPieceException,
                                                      PorteFermeException, PorteInexistanteDansLaPieceException {
        porte.activer();
        lui.franchir(porte.getNom());
    }
}


class ObjetTestD extends Objet{
    public ObjetTestD(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, m);
    }

    @Override
    public boolean estDeplacable(){
        return true;
    }
}

class ObjetTestND extends Objet{
    public ObjetTestND(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, m);
    }

    @Override
    public boolean estDeplacable(){
        return false;
    }
}

class VivantTest extends Vivant{

    public VivantTest(String nom, Monde m, int pVie, int pForce, Piece p, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                                              VivantAbsentDeLaPieceException{
        super(nom, m, pVie, pForce, p, objets);
    }

    public VivantTest(String nom, Monde m, int pVie, int pForce, Piece p) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                             VivantAbsentDeLaPieceException{
        this(nom, m, pVie, pForce, p, new Objet[0]); 
    }

    @Override
    public void executer(){}
}