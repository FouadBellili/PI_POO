package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.Executable;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import java.util.HashMap;
import java.util.Collection;
import java.util.stream.Collectors;
import java.io.Serializable;

/**
 * La classe Monde modélise un monde dans lequel évoluent des entités
 * @see Entite
 */
public class Monde implements Serializable{
    /**
     * le nom du monde
     */
    private String nom;
    /**
     * tableau d'entités contenant toutes les entités du Monde
     */
    private HashMap<String, Entite> entites;

    /**
     * Attribut de classe statique pour la generation aléatoire de nom
     */
    private static int sid = 42;

    /**
     * Constructeur de Monde
     * Il n'y a aucune entité à la creation du Monde
     * @param s un string correspondant au nom du Monde
     */
    public Monde(String s){
        this.nom = s;
        this.entites = new HashMap<String, Entite>();
    }

    /**
    * Accesseur du nom du Monde
    * @return Le nom du monde en chaine de caractères
    */
    public String getNom() {
        return this.nom;
    }

    /**
    * Accesseur d'une entite du Monde
    * @param nom le nom de l'Entite une chaine de caractères
    * @return L'entite correspondante au nom ou null si elle n'est pas présente
    */
    public Entite getEntite(String nom) {
        return this.entites.get(nom);
    }

    /**
    * Accesseur de toutes les entites du Monde
    * @return Collection Collection contenant toutes les Entite
    * @see Collection
    */
    public Collection<Entite> getEntites(){
        return this.entites.values();
    }

    /**
     * Méthode générique pour obtenir toutes les entités d'une certaine classe
     * @param classe La classe des entités que l'on souhaite récupérer
     * @return Une collection d'Entite de la classe spécifiée
     */
    private <T> Collection<T> getEntites(Class<T> classe) {
        return this.getEntites().stream().filter(classe::isInstance).map(classe::cast).collect(Collectors.toList());
    }

    /**
     * Renvoie toutes les Entités exécutables.
     * @return L'ensemble des Entités exécutables du monde.
     */
    public Collection<Executable> getExecutables(){
        return this.getEntites(Executable.class);
    }

    /**
     * Renvoie toutes les Joueurs.
     * @return L'ensemble des JoueurHumains du monde.
     */
    public Collection<JoueurHumain> getJoueurHumains(){
        return this.getEntites(JoueurHumain.class);
    }

    /**
     * Renvoie toutes les Pieces.
     * @return L'ensemble des Piece du monde.
     */
    public Collection<Piece> getPieces(){
        return this.getEntites(Piece.class);
    }

    /**
     * Renvoie toutes les PiedDeBiche.
     * @return L'ensemble des PiedDeBiche du monde.
     */
    public Collection<PiedDeBiche> getPiedDeBiches(){
        return this.getEntites(PiedDeBiche.class);
    }

    /**
     * Renvoie toutes les Porte.
     * @return L'ensemble des Porte du monde.
     */
    public Collection<Porte> getPortes(){
        return this.getEntites(Porte.class);
    }

    /**
     * Methode pour ajouter une Entité dans le Monde
     * @param entite l'entité à rajouter
     * @exception NomDEntiteDejaUtiliseDansLeMondeException le nom de l'Entite existe déjà dans ce Monde
     * @exception EntiteDejaDansUnAutreMondeException l'Entite existe déjà dans un autre Monde
     */
    public void ajouter(Entite entite) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        if (this != entite.getMonde()){
            throw  new EntiteDejaDansUnAutreMondeException("---> Les Entites ne peuvent entrer dans la 4e dimension");
        }
        if (this.getEntite(entite.getNom()) != null){
            throw new NomDEntiteDejaUtiliseDansLeMondeException(String.format("---> Nom d'Entite (%s) déjà utilisé", entite.getNom()));
        }
        this.entites.put(entite.getNom(), entite);
    }

    /**
     * Générateur de noms prefixés n'existant pas déjà dans le Monde.
     * @param prefixe Le préfixe du nom à générer
     * @return nom généré aléatoirement
     */
    public String genererNom(String prefixe){
        String nomGenere = String.format("%s@%d", prefixe, this.sid+(int)(100*Math.random()));

        while (this.getEntite(nomGenere) != null){
            nomGenere = String.format("%s@%d", prefixe, this.sid+(int)(100*Math.random()));
        }
        return nomGenere;
    }

    /**
     * Methode pour obtenir une representation du Monde en chaîne de caractères.
     * @return le nom du Monde et l'ensemble des Entites sous forme de chaine de caractères
     */
    public String toString(){
        StringBuilder res = new StringBuilder(this.getNom());

        res.append(" {");
        if (!this.entites.isEmpty()){
            for (String nomEntite : this.entites.keySet()){
                res.append(nomEntite);
                res.append(" - ");
            }
        }
        res.append("}");
        return res.toString();
    }
}
