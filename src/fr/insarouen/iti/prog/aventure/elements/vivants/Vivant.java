package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Cette classe modélise un être vivant évoluant dans un monde
 * Il peut contenir des Objets et a des points de vie et de force.
 * @see Entite
 * @see Monde
 * @see Objet
 * @see Piece
 */
public abstract class Vivant extends Entite implements Executable{
    /**
     * Les points de vie est les ponts de force du Vivant, des entiers positifs
     */
    private int pointVie, pointForce;

    /**
     * La Piece dans laquelle se trouve le Vivant
     * @see Piece
     */
    private Piece piece;

    /**
     * Tableau contenant l'ensemble des Objet possédés par le Vivant
     */
    private Map<String, Objet> inventaire; 

    /**
     * Constructeur de la classe Vivant
     * @param nom le nom une chaine de caractères
     * @param m le monde du Vivant
     * @param pForce les points de Force un entier positif
     * @param pVie les points de Vie un entier positif
     * @param p la Piece où se situe le Vivant
     * @param objets l'inventaire du Vivant un tableau d'Objet ou une suite d'Objet 
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite Vivant existe déjà
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Piece.entrer()
     */
    public Vivant(String nom, Monde m, int pVie, int pForce, Piece p, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                                              VivantAbsentDeLaPieceException{
        super(nom, m);
        if (p != null){
            p.entrer(this);
        }
        this.pointVie = pVie; 
        this.pointForce = pForce;
        this.inventaire = new HashMap<String, Objet>();

        for (Objet o : objets){
            this.inventaire.put(o.getNom(), o);
        }
    }

    /**
     * Constructeur alternatif de la classe Vivant si l'inventaire de départ est vide
     * @param nom le nom une chaine de caractères
     * @param m le monde du Vivant
     * @param pForce les points de Force un entier positif
     * @param pVie les points de Vie un entier positif
     * @param p la Piece où se situe le Vivant
     * @exception NomDEntiteDejaUtiliseDansLeMondeException Levée si le nom existe déjà dans le Monde.
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Piece.entrer()
     */
    public Vivant(String nom, Monde m, int pVie, int pForce, Piece p) throws NomDEntiteDejaUtiliseDansLeMondeException,
                                                                             VivantAbsentDeLaPieceException{
        this(nom, m, pForce, pVie, p, new Objet[0]); 
    }

    /**
     * Accesseur des points de vie du Vivant
     * @return les points de vie du Vivant
     */
    public int getPointVie(){
        return this.pointVie;
    }

    /**
     * Accesseur des points de force du Vivant
     * @return les points de force du Vivant
     */
    public int getPointForce(){
        return this.pointForce;
    }

    /**
     * Accesseur de la Piece du Vivant
     * @return la Piece dans laquelle se trouve le Vivant 
     */
    public Piece getPiece(){
        return this.piece;
    }

    /**
     * Accesseur de l'inventaire du Vivant
     * @return Collection contenant l'inventaire du Vivant
     * @see Collection
     */
    public Collection<Objet> getObjets() {
        return new ArrayList<Objet>(this.inventaire.values());
    }

    /**
     * Accesseur d'un des objets de l'inventaire du Vivant
     * @param nomObjet le nom de l'Objet une chaine de caractères
     * @return L'Objet dont le nom est recherché.
     */
    public Objet getObjet(String nomObjet){
        if (!this.possede(nomObjet)){
            return null;
        }
        return this.inventaire.get(nomObjet);
    }

    /**
     * Modificateur de la piece dans laquelle est le Vivant.
     * @param p une Piece
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Piece.sortir().
     * @see Piece#sortir(Vivant)
     */
    public void setPiece(Piece p) throws VivantAbsentDeLaPieceException{
        if (p == null){
            this.piece = p;
        }

        //p n'est pas null donc on peut verifier qu'il n'est pas egal à la Piece courante
        else if (!p.equals(this.getPiece())){
            if (this.getPiece() != null){
                this.getPiece().sortir(this);   //Si la piece courante n'est pas null on sort
            }
            this.piece = p;
            p.entrer(this);                     //On rentre dans la nouvelle Piece apres etre sorti de l'ancienne
        }
    }

    /**
     * Setteur des points de Vie
     * @param pdv les nouveaux Points de Vie
     */
    public void setPointVie(int pdv){
        this.pointVie = pdv; 
    }

    /**
     * Setteur des points de Force
     * @param pdf les nouveaux Points de Force
     */
    public void setPointForce(int pdf){
        this.pointVie = pdf; 
    }

    /**
     * Méthodes retournant si le Vivant est mort i.e. ses points de vie sont nuls
     * @return un booléen
     */
    public boolean estMort(){
        return this.getPointVie() == 0; 
    }

    /**
     * Methode permettant de recupérer un Objet d'une Piece pour le mettre dans l'inventaire du Vivant.
     * Retire l'Objet de la Piece.
     * Appelle la méthode Vivant.prendre(String nomObjet) pour son exécution.
     * @param o l'Objet à recuperer
     * @exception ObjetAbsentDeLaPieceException l'Objet à retirer n'est pas dans la Piece
     * @exception ObjetNonDeplacableException l'Objet à retirer n'est pas déplaçable
     */
    public void prendre(Objet o) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        this.prendre(o.getNom());
    }

    /**
     * Methode permettant de recupérer un Objet d'une Piece pour le mettre dans l'inventaire du Vivant.
     * L'objet est identifié par son nom.
     * Retire l'Objet de la Piece
     * @param nomObjet le nom de l'Objet une chaîne de Caractère
     * @exception ObjetAbsentDeLaPieceException l'Objet à retirer n'est pas dans la Piece
     * @exception ObjetNonDeplacableException l'Objet à retirer n'est pas déplaçable
     */
    public void prendre(String nomObjet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
        Objet objet = this.piece.retirer(nomObjet);
        this.inventaire.put(nomObjet, objet);
    }

    /**
     * Methode permettant de prendre un Objet de l'inventaire du Vivant pour le mettre dans la Piece.
     * L'objet est identifié par son nom.
     * @param nomObjet le nom de l'Objet une chaîne de Caractère
     * @exception ObjetNonPossedeParLeVivantException l'Objet à retirer n'est pas dans l'inventaire du Vivant
     */
    public void deposer(String nomObjet) throws ObjetNonPossedeParLeVivantException{
        if (!this.possede(nomObjet)){
            throw new ObjetNonPossedeParLeVivantException(String.format("---> %s ne possède pas %s", this.getNom(), nomObjet));
        }
        this.getPiece().deposer(this.inventaire.remove(nomObjet));
    }

    /**
     * Methode permettant de prendre un Objet de l'inventaire du Vivant pour le mettre dans la Piece.
     * @param o l'Objet à déposer
     * @exception ObjetNonPossedeParLeVivantException  l'Objet à retirer n'est pas dans l'inventaire du Vivant
     */
    public void deposer(Objet o) throws ObjetNonPossedeParLeVivantException {
        if (!this.possede(o)){
            throw new ObjetNonPossedeParLeVivantException(String.format("---> %s ne possède pas %s", this.getNom(), o.getNom()));
        }
        this.deposer(o.getNom());
    }

    /**
     * Methode permettant de savoir si le Vivant possede un Objet
     * @param o l'Objet à rechercher
     * @return true si un Objet se trouve dans une Piece
     */
    public boolean possede(Objet o){
        return this.possede(o.getNom()); 
    }

    /**
     * Methode permettant de savoir si le Vivant possede un Objet
     * @param nomObjet Le nom de l'Objet à rechercher
     * @return true si un Objet se trouve dans une Piece
     */
    public boolean possede(String nomObjet){ 
        return this.inventaire.containsKey(nomObjet); 
    }

    /**
     * Methode pour faire passer le Vivant d'une piece à l'autre en passant par une porte
     * @param nomPorte String, nom de la porte à franchir
     * @exception PorteFermeException Levée si l'Etat de la porte est FERME.
     * @exception PorteInexistanteDansLaPieceException Levée si la Porte n'est pas dans la Piece courante.
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Vivant.setPiece().
     * @see Porte
     * @see #setPiece(Piece)
     */
    public void franchir(String nomPorte) throws PorteFermeException, PorteInexistanteDansLaPieceException,
                                                 VivantAbsentDeLaPieceException{
        if (!this.getPiece().aLaPorte(nomPorte)){
            throw new PorteInexistanteDansLaPieceException(String.format("---> La %s ne se trouve pas dans %s", this.getNom(), this.getPiece().getNom()));
        }

        Porte porte = this.getPiece().getPorte(nomPorte);
        
        if (porte.getEtat().equals(Etat.FERME)) {
            throw new PorteFermeException(String.format("---> %s est fermée", nomPorte));
        }
        this.setPiece(porte.getPieceAutreCote(this.getPiece()));
    }

    /**
     * Methode pour faire passer le Vivant d'une piece à l'autre en passant par une porte.
     * Appel Vivant.franchir(String nomPorte)
     * @param porte String, nom de la porte à franchir
     * @exception PorteFermeException Levée si l'Etat de la porte est FERME.
     * @exception PorteInexistanteDansLaPieceException Levée si la Porte n'est pas dans la Piece courante.
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Vivant.setPiece().
     * @see Porte
     */
    public void franchir(Porte porte) throws PorteFermeException, PorteInexistanteDansLaPieceException,
                                             VivantAbsentDeLaPieceException{
        this.franchir(porte.getNom());
    }

    /**
     * Methode pour obtenir une representation du Vivant en chaîne de caractères.
     * @return le nom du Vivant et ses points de vie et de force en chaine de caractères
     */
    public String toString(){
        StringBuilder res = new StringBuilder(String.format("%s(PV : %d -- PF : %d)", this.getNom(),
                                                            this.getPointVie(), this.getPointForce()));

        if (!this.getObjets().isEmpty()){
            res.append("\n Inventaire {");
            for (Objet o : this.getObjets()){
                res.append(String.format("\n \t - %s", o.getNom()));
            }
            res.append("}");
        }

        return res.toString();
    }
}
