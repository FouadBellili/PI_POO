package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetTestD;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;

import java.util.Collection;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestMonstre {

    public static Monde m;
    public static Piece p1;
    public static Piece p2;
    public static Piece pieceSansPorte;
    public static Porte porte;

    public static Monstre Moehau;
    public static PiedDeBiche piedDeCerf;
    public static PiedDeBiche piedDeSerf;
    public static ObjetTestD obj1;
    public static ObjetTestD obj2;

    @BeforeClass
    public static void test_init() throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException,
                                   ObjetNonDeplacableException, ObjetAbsentDeLaPieceException{
        m = new Monde("4546B");
        p1 = new Piece("Sparse Reef", m);
        p2 = new Piece("Lost River", m);
        pieceSansPorte = new Piece(m.genererNom("Piece"), m);
        porte = new Porte(m.genererNom("Porte"), m, p1, p2);

        piedDeCerf = new PiedDeBiche("Pied De Cerf", m);
        piedDeSerf = new PiedDeBiche("Pied De Serf", m);
        obj1 = new ObjetTestD(m.genererNom("Objet"), m);
        obj2 = new ObjetTestD(m.genererNom("Objet"), m);
        Moehau = new Monstre("Grand Mechant Moyé-Ho", m, 10, 10, p1);

        p1.deposer(piedDeCerf);
        p1.deposer(obj1);
        p2.deposer(piedDeSerf);
        p2.deposer(obj2);

        Moehau.prendre(piedDeCerf);
        Moehau.prendre(obj1);
    }

    @Before
    public void test_clean() throws VivantAbsentDeLaPieceException, ActivationException, PorteFermeException,
                                        ObjetNonPossedeParLeVivantException, ObjetAbsentDeLaPieceException,
                                        ObjetNonDeplacableException, PorteInexistanteDansLaPieceException{
        if (!p1.contientVivant(Moehau)){
            Moehau.executer();
        }
    }

    @Test
    public void test_executer() throws VivantAbsentDeLaPieceException, ActivationException, PorteFermeException,
                                        ObjetNonPossedeParLeVivantException, ObjetAbsentDeLaPieceException,
                                        ObjetNonDeplacableException, PorteInexistanteDansLaPieceException {
        int pv = Moehau.getPointVie()-1;
        Collection<Objet> nouveauxObjets = p2.getObjets();
        Moehau.executer();
        assertThat(Moehau.getPiece(), equalTo(p2));
        assertThat(Moehau.getPointVie(), equalTo(pv));
        assertThat(Moehau.getObjets(), containsInAnyOrder(piedDeSerf, obj2));
        assertThat(p1.getObjets(), containsInAnyOrder(piedDeCerf, obj1));
    }

    @Test
    public void test_executerMemePiece() throws VivantAbsentDeLaPieceException, ActivationException, PorteFermeException,
                                                ObjetNonPossedeParLeVivantException, ObjetAbsentDeLaPieceException,
                                                ObjetNonDeplacableException, PorteInexistanteDansLaPieceException{
        Moehau.setPiece(pieceSansPorte);
        int pv = Moehau.getPointVie()-1;
        Collection<Objet> anciensObjets = Moehau.getObjets();
        Moehau.executer();
        assertThat(Moehau.getPiece(), equalTo(pieceSansPorte));
        assertThat(Moehau.getPointVie(), equalTo(pv));
        assertThat(Moehau.getObjets(), containsInAnyOrder(piedDeCerf, obj1));
    }
}