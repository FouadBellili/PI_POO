package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

import java.util.List;
import java.util.ArrayList;

/**
 * Représente la configuration principale de l'aventure sous forme d'une liste d'affectations.
 *
 * Une configuration regroupe un ensemble d'instructions d'initialisation (affectations)
 * qui décrivent les entités du monde, telles que les pièces, portes, objets, etc.,
 * sous la forme d'appels de fonctions affectés à des identifiants.
 *
 * Cette classe implémente {@link Visitable} pour permettre le passage
 * d'un visiteur (par exemple, pour la vérification sémantique ou la génération de code).
 */
public class Config implements Visitable {

    /** Liste des affectations constituant la configuration. */
    private List<Affectation> affectations;

    /**
     * Construit une configuration à partir d'une liste d'affectations.
     *
     * @param affectations la liste des affectations représentant les instructions de configuration.
     */
    public Config(List<Affectation> affectations){
        this.affectations = new ArrayList<Affectation>(affectations);
    }

    /**
     * Retourne une copie immuable de la liste des affectations de cette configuration.
     *
     * @return une liste non modifiable d'affectations.
     */
    public List<Affectation> getAffectations(){
        return List.copyOf(this.affectations);
    }

    /**
     * Accepte un visiteur pour traiter cette configuration.
     *
     * @param v le visiteur à accepter.
     * @throws Throwable si une exception est levée pendant la visite.
     */
    @Override
    public void accepter(Visiteur v) throws Throwable {
        v.visiter(this);
    }
}
