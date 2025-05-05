package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.Activable;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

/**
 * Modélise une Serrure du Jeu.
 * Une serrure est un Objet activable avec une Cle et qui est instancié et relié à une Porte.
 * Permet de verrouiller ou d'ouvrir des portes.
 * @see Objet
 * @see Cle
 * @see Activable
 */
public class Serrure extends Objet implements Activable {

    /**
     * Clé permettant d'activer la Serrure.
     * Elle est unique et instanciable seulement depuis cette classe (ce package).
     */
    private Cle laCle;
    /**
     * Etat de la serrure (Etat.VERROUILLEE Etat.DEVERROUILLEE)
     */
    private Etat etat;

    /**
     * Constructeur de la Serrure avec génération aléatoire du nom.
     * À l'instanciation, la Serrure est verrouillée et aucune clé n'est créée.
     * @param m monde d'appartenance
     * @exception NomDEntiteDejaUtiliseDansLeMondeException levée si le nom de la Serrure est déjà utilisé
     */
    public Serrure(Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(m.genererNom("serrure"), m);
        this.etat = Etat.VERROUILLE;
        this.laCle = null;
    }

    /**
     * Constructeur de la Serrure.
     * À l'instanciation, la Serrure est verrouillée et aucune clé n'est créée.
     * @param nom Nom de la Serrure
     * @param m monde d'appartenance
     * @exception NomDEntiteDejaUtiliseDansLeMondeException levée si le nom de la Serrure est déjà utilisé
     */
    public Serrure(String nom, Monde m) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, m);
        this.etat = Etat.VERROUILLE;
        this.laCle = null;
    }

    /**
     * Méthode de création de la clé. 
     * @return Une Cle permettant d'activer la Serrure si cette première n'est pas déjà instanciée, renvoie null sinon.
     * @exception NomDEntiteDejaUtiliseDansLeMondeException Levée si le nom de la Cle est déjà utilisé.
     */
    public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException{
        if (this.laCle == null) {
            return this.laCle = new Cle(super.getMonde().genererNom("cle"), super.getMonde());
        }
        else{
            return null;
        }
    }
    
    /**
     * Définit Serrure comme objet non déplaçable
     * @return false
     */
    @Override
    public boolean estDeplacable(){
        return false;
    }

    /**
     * Renvoie l'Etat de la Serrure.
     * @return Etat.VERROUILLEE ou Etat.DEVERROUILLEE
     */
    public Etat getEtat(){
        return this.etat;
    }

    /**
     * Setter de l'etat de la Serrure
     * @param e Etat de la Serrure à appliquer.
     */
    public void setEtat(Etat e){
        this.etat = e;
    }

    /**
     * Méthode permettant d'activer la Serrure avec un Objet.
     * Si l'objet est compatible avec la Serrure (activableAvec), un toggle est effectué sur son Etat.
     * @param obj L'objet avec lequel on active la Serrure
     * @exception ActivationImpossibleAvecObjetException levée si l'objet est incompatible avec la Serrure.
     */
    public void activerAvec(Objet obj) throws ActivationImpossibleAvecObjetException{
        if (!this.activableAvec(obj)){
            throw new ActivationImpossibleAvecObjetException(String.format("---> Impossible d'ouvrir avec %s", obj.getNom()));
        }
        switch(this.getEtat()){
            case Etat.VERROUILLE :
                this.setEtat(Etat.DEVERROUILLE);
                break;
            
            case Etat.DEVERROUILLE :
                this.setEtat(Etat.VERROUILLE);
                break;
        }
    }

    /**
     * Méthode permettant de savoir si un Objet peut activer la Serrure.
     * @param obj l'objet dont on veut vérifier la possibilité d'activation
     * @return true si l'Objet correspond à la Clé de la Serrure, false sinon.
     */
    public boolean activableAvec (Objet obj){
        if (obj.equals(this.laCle)){
            return true;
        }
        return false;
    }

    /**
     * Méthode d'activation simple de la Serrure. Action impossible.
     * @exception ActivationImpossibleException toujours levée
     */
    public void activer() throws ActivationImpossibleException{
        throw new ActivationImpossibleException("---> Il faut un objet pour l'activer");
    }
}