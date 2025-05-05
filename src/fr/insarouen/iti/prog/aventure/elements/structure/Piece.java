package fr.insarouen.iti.prog.aventure.elements.structure;

import java.util.Arrays;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurel;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;

/**
 * Modélise une Piece d'un Monde.
 * Une Pice peut contenir des Objet et des Vivant. 
 * Les Portes permettent de passer d'une Piece à l'autre.
 * @see Monde
 * @see ElementStructurel
 * @see Objet
 * @see Vivant
 */
public class Piece extends ElementStructurel{
    /**
     * La liste contenant des Objet présents dans la pièce.
     */
    private Map<String, Objet> tableauObjet;
    private Map<String, Vivant> tableauVivant;
    private Map<String, Porte> tableauPorte;

    /** 
     * Constructeur de la classe Piece
     * @param nomPiece le nom de la piece
     * @param nomMonde le nom du monde de la pièce
     * @exception NomDEntiteDejaUtiliseDansLeMondeException Si le nom de l'entite existe déjà
     */
    public Piece(String nomPiece, Monde nomMonde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nomPiece, nomMonde);
        this.tableauObjet = new HashMap<String, Objet>();
        this.tableauVivant = new HashMap<String, Vivant>();
        this.tableauPorte = new HashMap<String, Porte>();

    }

    //Methode
    //Porte
    /**Rajoute une Porte à la pièce à partir d'un Porte
     * @param p la Porte à ajouter
    */
    protected void addPorte(Porte p){
        this.tableauPorte.put(p.getNom(), p);
    }

    /**
     * Permet de savoir si la Piece possède une Porte
     * @param nomPorte un String du nom d'une Porte
     * @return true si la Porte se trouve dans une Piece
     */
    public boolean aLaPorte(String nomPorte){
        return this.tableauPorte.containsKey(nomPorte);
    }

    /**
     * Permet de savoir si la Piece possède une Porte
     * @param p une Porte
     * @return true si la Porte se trouve dans une Piece
     */
    public boolean aLaPorte(Porte p){
        return aLaPorte(p.getNom());
    }

    /**
     * Renvoie une Collection de toutes de Porte de la Piece
     * @return Les Portes communiquant avec la Piece
     */
    public Collection<Porte> getPortes(){
        return new ArrayList<Porte>(this.tableauPorte.values());
    }

    /**
     * Renvoie la Porte correspondant au nom renseigné
     * @param nomPorte nom de la Porte à recevoir
     * @return La Porte recherchée
     * @exception PorteInexistanteDansLaPieceException si la Porte ne se trouve pas dans la Piece
     */
    public Porte getPorte(String nomPorte) throws PorteInexistanteDansLaPieceException{
        if (! aLaPorte(nomPorte)){
            throw new PorteInexistanteDansLaPieceException(String.format("---> %s ne possede pas %s", this.getNom(), nomPorte));
        }
        return this.tableauPorte.get(nomPorte);
    }

    //Objet
    /**
     * Vérifie si l'Objet se trouve d'une Piece à partir d'une chaine de caractère. 
     * @param nomObjet une chaine de caractère
     * @return true si l'Objet s'y trouve, false sinon
     */
    public boolean contientNomObjet(String nomObjet){
        return this.tableauObjet.containsKey(nomObjet);
    }

    /**
     * Méthode qui vérifie si l'Objet se trouve dans une Piece à partir d'un Objet. 
     * @param objet un Objet
     * @return true si l'Objet s'y trouve, false sinon
     */
    public boolean contientObjet(Objet objet){
        return contientNomObjet(objet.getNom());
    }

    /**
     * Méthode qui dépose un Objet dans la Piece
     * @param objet L'Objet à déposer
     */
    public void deposer(Objet objet){
        this.tableauObjet.put(objet.getNom(), objet);
    }

    /**
     * Méthode permettant de retirer un Objet d'une Piece à partir d'une chaine de caractère
     * @param nomObjet une chaine de caractère
     * @return L'Objet que l'on retire de la Piece.
     * @exception ObjetAbsentDeLaPieceException l'Objet à retirer n'est pas dans la Piece
     * @exception ObjetNonDeplacableException l'Objet à retirer n'est pas déplaçable
     */
    public Objet retirer(String nomObjet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{

        if (!contientNomObjet(nomObjet)){
            throw new ObjetAbsentDeLaPieceException(String.format("---> %s non présent dans %s", nomObjet, this.getNom()));
        }

        if (!this.tableauObjet.get(nomObjet).estDeplacable()){
            throw new ObjetNonDeplacableException("---> Tu es trop faible pour le soulever");
        }

        return this.tableauObjet.remove(nomObjet);

    }

     /** 
     * Méthode permettant de retirer un Objet d'une Piece à partir d'un Objet
     * @param objet L'objet que l'on souhaite retirer de la Piece
     * @return L'Objet que l'on retire de la Piece.
     * @exception ObjetAbsentDeLaPieceException l'Objet à retirer n'est pas dans la Piece
     * @exception ObjetNonDeplacableException l'Objet à retirer n'est pas déplaçable 
     */
    public Objet retirer(Objet objet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        return retirer(objet.getNom());
    }

    /**
     * Méthode donnant la liste d'Objet d'une Piece
     * @return La liste des Objets de la Piece.
     */
    public Collection<Objet> getObjets() {
        return new ArrayList<Objet>(this.tableauObjet.values());
    }

    //Vivant
    /**
     * Methode permettant de verifier si un Vivant est dans la Piece
     * @param vivant le Vivant à verifer
     * @return Un Booléen indiqant la présence ou l'absence du Vivant dans la Piece.
     */
    public boolean contientVivant(Vivant vivant){
        return(this.contientVivant(vivant.getNom()));
    }
    
    /**
     * Methode permettant de verifier si un Vivant est dans la Piece
     * @param nomVivant le nom du Vivant une chaîne de caractères
     * @return Un Booléen indiqant la présence ou l'absence du Vivant dans la Piece.
     */
    public boolean contientVivant(String nomVivant){
        return this.tableauVivant.containsKey(nomVivant);
    }

    /**
     * Méthode donnant tous les Vivant d'une Piece
     * @return Une collection les Vivant de la Piece
     */
    public Collection<Vivant> getVivants() {
        return new ArrayList<Vivant>(this.tableauVivant.values());
    }
    
    /**
     * Méthode permettant de faire entrer un Vivant dans une Piece
     * @param nouveauVivant Vivant à rajouter
     * @exception VivantAbsentDeLaPieceException Levée par la methode Vivant.setPiece()
     * @see Vivant#setPiece(Piece)
     */
    public void entrer(Vivant nouveauVivant) throws VivantAbsentDeLaPieceException{
        if (!this.contientVivant(nouveauVivant)){
            this.tableauVivant.put(nouveauVivant.getNom(), nouveauVivant);
            nouveauVivant.setPiece(this);                                              //Gestion de sortie dans Vivant.setPiece()
        }
    }

    /**
     * Méthode permettant de faire sortir un Vivant d'une Piece
     * @param ancienVivant Vivant à retirer
     * @return Le Vivant retiré.
     * @exception VivantAbsentDeLaPieceException Levée si le Vivant n'est pas dans la Piece
     * @see Vivant
     */
    public Vivant sortir(Vivant ancienVivant) throws VivantAbsentDeLaPieceException{
        if (!this.contientVivant(ancienVivant)){
            throw new VivantAbsentDeLaPieceException(String.format("---> %s n'est pas dans %s", ancienVivant.getNom(), this.getNom()));
        }
        this.tableauVivant.remove(ancienVivant.getNom());
        ancienVivant.setPiece(null);                        //une sortie de Piece met momentanément (ou non) à null la piece du Vivant (facilite les controles)
        return ancienVivant;
    }

    /**
     * Méthode permettant de faire sortir un Vivant d'une Piece
     * @param nomVivant nom du Vivant à retirer
     * @return Le Vivant retiré.
     * @exception VivantAbsentDeLaPieceException Levée si le Vivant n'est pas dans la Piece
     * @see Vivant
     */
    public Vivant sortir(String nomVivant) throws VivantAbsentDeLaPieceException{
        if (!this.contientVivant(nomVivant)){
            throw new VivantAbsentDeLaPieceException(String.format("---> %s n'est pas dans %s", nomVivant, this.getNom()));
        }
        return this.sortir(this.tableauVivant.get(nomVivant));
    }

    /**
     * Methode pour obtenir une representation de la Piece en chaîne de caractères.
     * @return le nom de la Piece une chaine de caractères
     */
    public String toString(){
        StringBuilder res = new StringBuilder(this.getNom());


        if (!this.getVivants().isEmpty()){
            res.append("\n Vivants présents {");
            for (Vivant v : this.getVivants()){
                res.append(String.format("\n \t - %s", v.getNom()));
            }
                res.append("}");
        }

        if (!this.getObjets().isEmpty()){
            res.append("\n Objets présents {");
            for (Objet o : this.getObjets()){
                res.append(String.format("\n \t - %s", o.getNom()));
            }
            res.append("}");
        }

        if (!this.getPortes().isEmpty()){
            res.append("\n Portes présentes {");
            for (Porte p : this.getPortes()){
                res.append(String.format("\n \t - %s(%s)", p.getNom(), p.getEtat().toString()));
            }
            res.append("}");
        }

        return res.toString();
    }
}