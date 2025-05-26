package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.vivants.CommandeImpossibleParLeVivantException;

import java.util.Arrays;
import java.lang.reflect.InvocationTargetException;

/**
 * Modélise le JoueurHumain et pouvant effectuer des actions.
 * Il peut consulter ses caractéristiques.
 * Il peut intérargir avec des Portes et des Objets
 * @see Monde
 * @see Vivant
 * @see Objet
 * @see Piece
 * @see fr.insarouen.iti.prog.aventure.elements.structure.Porte
 */
public class JoueurHumain extends Vivant {
    /**
     * Un String contenant l'ordre à effectuer.
     */
    private String ordre;

    /**
     * Constrcuteur de la classe JoueurHumain
     * @param nom le nom de JoueurHumain
     * @param monde le Monde où se trouve le joueur
     * @param pointsVie les points de vie de JoueurHumain
     * @param pointsForce les points de force de JoueurHumain
     * @param piece la Piece où il apparait
     * @param objets un ou plusieurs Objet lui servant d'inventaire
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Piece.entrer()
     * @exception NomDEntiteDejaUtiliseDansLeMondeException Si le nom de l'entite existe déjà
     */
    public JoueurHumain(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws
                                                                            NomDEntiteDejaUtiliseDansLeMondeException,
                                                                            VivantAbsentDeLaPieceException {
	    super(nom, monde, pointsVie, pointsForce, piece, objets);
    }

    /**
     * Methode pour obtenir l'ordre
     * @return un String de l'ordre
     */
    public String getOrdre() {
	    return this.ordre;
    }

    /**
     * Methode pour définir l'ordre
     * @param ordre un String du nouvel ordre
     */
    public void setOrdre(String ordre) {
	    this.ordre = ordre;
    }

    /**
     * Methode permettant d'exécuter la commande prendre.
     * L'objet désigné sera mis dans l'inventaire du JoueurHumain.
     * @param nomObjet un String désignant un Objet
     * @exception ObjetAbsentDeLaPieceException l'Objet à retirer n'est pas dans la Piece
     * @exception ObjetNonDeplacableException l'Objet à retirer n'est pas déplaçable
     */
    private void commandePrendre(String nomObjet) throws ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
	    this.prendre(nomObjet);
        // System.out.println(String.format(">>> %s a pris %s", this.getNom(), nomObjet));
    }

    /**
     * Méthode permettant d'éxécuter la commande deposer
     * L'objet désigné sera retiré de l'invetaire et mis dans celle de la Piece
     * @param nomObjet un String désignant un Objet
     * @exception ObjetNonPossedeParLeVivantException l'Objet à retirer n'est pas dans l'inventaire du Vivant
    */
    private void commandePoser(String nomObjet) throws ObjetNonPossedeParLeVivantException {
	    this.deposer(nomObjet);
        // System.out.println(String.format(">>> %s a déposé %s", this.getNom(), nomObjet));
    }

    /**
     * Méthode permettant d'éxécuter la commande franchir
     * @param nomPorte un String désignant la Porte à franchir
     * @exception PorteFermeException Levée si l'Etat de la porte est FERME.
     * @exception PorteInexistanteDansLaPieceException Levée si la Porte n'est pas dans la Piece courante.
     * @exception VivantAbsentDeLaPieceException Levée par la méthode Vivant.setPiece().
     */
    private void commandeFranchir(String nomPorte) throws PorteFermeException, PorteInexistanteDansLaPieceException,
                                                          VivantAbsentDeLaPieceException {
	    this.franchir(nomPorte);
        // System.out.println(String.format(">>> %s entre dans %s", this.getNom(), this.getPiece().getNom()));
    }

    /**
     * Méthode peremettant d'éxécuter la commande ouvrir sans Objet
     * @param nomPorte un String désignant la Porte à ouvrir
     * @exception ActivationImpossibleException Si l'activation est impossible.
     * @exception PorteInexistanteDansLaPieceException Levée si la Porte n'est pas dans la Piece courante.
     */
    private void commandeOuvrirPorte(String nomPorte) throws ITIAventureException {
        if (!this.getPiece().aLaPorte(nomPorte)){
            throw new PorteInexistanteDansLaPieceException(String.format("---> %s ne possède pas %s",
                                                                         this.getPiece().getNom(), nomPorte));
        }
        this.getPiece().getPorte(nomPorte).activer();
        // System.out.println(String.format(">>> %s a ouvert %s\n", this.getNom(), nomPorte));
    }

    /**
     * Méthode peremettant d'éxécuter la commande ouvrir avec un Objet
     * @param nomPorte un String désignant la Porte à ouvrir
     * @param nomObjet un String de l'Objet à utiliser
     * @exception ITIAventureException toutes les exceptions
     */
    private void commandeOuvrirPorte(String nomPorte, String nomObjet) throws ITIAventureException {
        if (!this.possede(nomObjet))
            throw new ObjetNonPossedeParLeVivantException(String.format("---> %s ne possède pas %s", this.getNom(),
                                                                        nomObjet));
        if (!this.getPiece().aLaPorte(nomPorte))
            throw new PorteInexistanteDansLaPieceException(String.format("---> %s ne possède pas %s",
                                                                         this.getPiece().getNom(), nomPorte));
        this.getPiece().getPorte(nomPorte).activerAvec(this.getObjet(nomObjet));
        // System.out.println(String.format(">>> %s a ouvert %s avec %s\n", this.getNom(), nomPorte, nomObjet));
    }

    /**
     * Méthode étant le programme principale afin que l'utilisateur puisse jouer en tant que JoueurHumain.
     * @exception ITIAventureException toutes les exceptions
     * @exception CommandeImpossibleParLeVivantException exception si la commande n'est pas valide
     * @see java.lang.reflect.Method#invoke(Object, Object[])
     */
    @Override
    public void executer() throws ITIAventureException, CommandeImpossibleParLeVivantException {
        String[] parts = Arrays.stream(this.getOrdre().split(" ")).toArray(String[]::new);
        if (parts.length == 0) {
            throw new CommandeImpossibleParLeVivantException("---> Commande invalide (no target)");
        }

        //On récupère le nom de la commande et on concatène à "commande"
        String commande = parts[0];
        String methode = String.format("commande%s", commande);

        //On récupère les paramètres et on crée un tableau de Classe à partir de ceux-ci.
        //Le Tableau de classe permet de compléter la signature de la méthode.
        String[] params = Arrays.stream(parts).skip(1).filter(s -> !s.equalsIgnoreCase("avec")).toArray(String[]::new);
        Class<?>[] paramClasses = new Class[params.length];
        Arrays.fill(paramClasses, String.class);

        try {
            //On lance la methode que l'on cherche avec l'introspection (Method.invoke())
            this.getClass().getDeclaredMethod(methode, paramClasses).invoke(this, (Object[])params);

        } catch(InvocationTargetException e) { // 2 types d'exception possibles
            // 1 - ITIAventureException : on transtype et on renvoie
            if (e.getCause() instanceof ITIAventureException) {
                throw new ITIAventureException(e.getCause().getMessage(), e.getCause());
            } else {
            //2 - L'exception ne vient pas du jeu mais d'un pb dans l'invocation de la methode
                e.getCause().printStackTrace();
            }
        } catch (Exception e) {
            throw new CommandeImpossibleParLeVivantException("---> Commande incorrecte", e);
        }
    }
}
