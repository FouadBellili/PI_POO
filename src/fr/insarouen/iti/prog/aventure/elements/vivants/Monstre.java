package fr.insarouen.iti.prog.aventure.elements.vivants; 

import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import java.util.NoSuchElementException;

import java.util.Collection;

/**
 * Modélise une structure d'un Monstre.
 * Peut contenir des Objet.
 * Il se déplace de Piece en Piece et échange son inventaire dans laquelle il rentre.
 * @see Objet
 * @see Piece
 */
public class Monstre extends Vivant{

    /**
     * Constructeur du Monstre. Instancie un Vivant sans Objets.
     * @param nom Nom du Monstre.
     * @param monde Monde auquel le Monstre est rattaché.
     * @param pForce point de Force du Monstre.
     * @param pVie point de Vie du Monstre.
     * @param piece Piece dans laquelle apparait le Monstre.
     * @exception NomDEntiteDejaUtiliseDansLeMondeException levée si le nom existe déjà
     * @exception VivantAbsentDeLaPieceException pour mettre le Monstre dans la Piece.
     */
    public Monstre(String nom, Monde monde, int pForce, int pVie, Piece piece)
        throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException{
        super(nom, monde, pForce, pVie, piece);
    }

    /**
     * Méthode regardant si une Porte non verrouillée est présente dans la piece du Monstre.
     * Si oui, le Monstre dépose ses objets et franchit la porte.
     * @return true si le Monstre a franchit une porte, false sinon.
     * @exception VivantAbsentDeLaPieceException levée lors du changement de Piece
     * @exception PorteFermeException levée lors du franchissement de la Porte
     * @exception ActivationImpossibleException levée lors de l'activation de la Porte
     * @exception PorteInexistanteDansLaPieceException levée lors du franchissement de la Porte
     * @exception ObjetNonPossedeParLeVivantException levée lors du dépos des objets.
     */
    private boolean franchissementDePorte() throws VivantAbsentDeLaPieceException, PorteFermeException, 
                                                   ActivationImpossibleException, PorteInexistanteDansLaPieceException,
                                                   ObjetNonPossedeParLeVivantException{
        Porte porte;
        try{
            porte = this.getPiece().getPortes()
                            .stream().filter(p-> (p.getEtat().equals(Etat.OUVERT) || p.getEtat().equals(Etat.FERME)))
                            .findAny().get();
        } catch(NoSuchElementException e){
            return false;
        }
        if (porte.getEtat().equals(Etat.FERME)){
            porte.activer();
        }
        for (Objet objet : this.getObjets()) {
            this.deposer(objet);
        }
        this.franchir(porte);
        return true;
    }

    /**
     * Méthode décrivant le comportement du Monstre.
     * À chaque exécution, le monstre perd un point de vie, cherche une porte dans sa Piece courante.
     * S'il y en a une, il dépose ses objets, franchit la porte et récupère les objets présents dans sa nouvelle Pièce.
     * @exception ActivationImpossibleException levée si une porte ne peut s'ouvrir.
     * @exception PorteFermeException levée si une porte est fermée.
     * @exception ObjetNonPossedeParLeVivantException levée lors du dépos des objets
     * @exception ObjetAbsentDeLaPieceException levée lors de la prise des objets
     * @exception ObjetNonDeplacableException levée lors de la prise des objets
     * @exception PorteInexistanteDansLaPieceException levée si une Port n'est pas dans la Piece
     * @exception VivantAbsentDeLaPieceException levée lors de la sortie d'une piece.
     */
    public void executer() throws ActivationImpossibleException, PorteFermeException,
                                  ObjetNonPossedeParLeVivantException, ObjetAbsentDeLaPieceException,
                                  ObjetNonDeplacableException, PorteInexistanteDansLaPieceException,
                                  VivantAbsentDeLaPieceException {
        if (this.getPointVie() >= 1){
            this.setPointVie(this.getPointVie() - 1);
            if (this.franchissementDePorte()){
                for (Objet objet : this.getPiece().getObjets()) {
                    this.prendre(objet);
                }
            }
        }
    }
}