package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.CommandeImpossibleParLeVivantException;
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import java.lang.reflect.InvocationTargetException;

import org.junit.BeforeClass;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestJoueurHumain {

    private static Monde monde;
    private static Piece piece;
    private static Piece autrePiece;
    private static PiedDeBiche pdb;
    private static Cle cle;
    private static Porte porte;
    private static JoueurHumain joueur;

    @BeforeClass
    public static void setUp() throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException {
        monde = new Monde("MondeTest");
        piece = new Piece("PieceTest", monde);
        autrePiece = new Piece("DeuxiemePiece", monde);
        pdb = new PiedDeBiche("pied", monde);
        Serrure serrure = new Serrure(monde);
        porte = new Porte("porteTest", monde, serrure, piece, autrePiece); // Porte boucle sur la même pièce pour simplifier
        cle = serrure.creerCle();

        piece.deposer(pdb);

        joueur = new JoueurHumain("Hero", monde, 10, 5, piece, cle);
    }

    @Before
    public void clean() throws ITIAventureException{
        if (!joueur.getPiece().equals(piece)){
            joueur.setPiece(piece);
        }

        if (joueur.possede("pied")){
            joueur.deposer("pied");
        }

        if (porte.getEtat() == Etat.OUVERT || porte.getEtat() == Etat.FERME){
            porte.activerAvec(cle);
        }
    }

    @Test
    public void testCommandePrendre() throws ITIAventureException, InvocationTargetException {
        joueur.setOrdre("Prendre pied");
        joueur.executer();

        assertThat(joueur.possede("pied"), is(true));
    }

    @Test
    public void testCommandePoser() throws ITIAventureException, InvocationTargetException {
        joueur.setOrdre("Prendre pied");
        joueur.executer();

        joueur.setOrdre("Poser pied");
        joueur.executer();

        assertThat(joueur.possede("pied"), is(false));
        assertThat(piece.contientNomObjet("pied"), is(true));
    }

    @Test
    public void testCommandeFranchirPorteFermee() throws ITIAventureException, InvocationTargetException {
        joueur.setOrdre("Franchir porteTest");

        try {
            joueur.executer();
        } catch (ITIAventureException e){
            assertThat(e.getMessage(), equalTo("---> porteTest est fermée"));
        }
    }

    @Test
    public void testCommandeOuvrirPorteSansObjet() {
        joueur.setOrdre("OuvrirPorte porteTest");

        try {
            joueur.executer();
        } catch (ITIAventureException e){
            assertThat(e.getMessage(), equalTo("---> porteTest est verrouillée"));
        }
    }

    @Test
    public void testCommandeOuvrirPorteAvecObjet() throws ITIAventureException, InvocationTargetException {

        joueur.setOrdre(String.format("OuvrirPorte porteTest avec %s", cle.getNom()));
        joueur.executer();

        assertThat(porte.getEtat(), equalTo(Etat.OUVERT));
    }

    @Test(expected = CommandeImpossibleParLeVivantException.class)
    public void testCommandeInvalide() throws ITIAventureException, InvocationTargetException {
        joueur.setOrdre("voler tresor");

        joueur.executer();
    }
}
