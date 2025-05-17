package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

/**
 * Représente une affectation dans l'arbre syntaxique abstrait d'un programme.
 * Une affectation associe une variable (identifiant) à un résultat de fonction (appel).
 *
 * Par exemple, dans un langage de description de monde :
 * {@code porte1 = porte(monde, "porte nord", piece1, piece2)}
 * "porte1" est l'identifiant et "porte(...)" est l'appel de fonction.
 */
public class Affectation implements Visitable {

    /** Identifiant de la variable à laquelle le résultat est affecté. */
    private ID id;

    /** Appel de fonction dont le résultat sera affecté à la variable. */
    private AppelFonction appel;

    /**
     * Construit une nouvelle affectation.
     *
     * @param id Identifiant de la variable à affecter.
     * @param appel Appel de fonction à évaluer.
     */
    public Affectation(ID id, AppelFonction appel) {
        this.id = id;
        this.appel = appel;
    }

    /**
     * Retourne l'identifiant de la variable cible de l'affectation.
     *
     * @return L'identifiant.
     */
    public ID getId() {
        return this.id;
    }

    /**
     * Retourne l'appel de fonction à affecter à la variable.
     *
     * @return L'appel de fonction.
     */
    public AppelFonction getAppel() {
        return this.appel;
    }

    /**
     * Accepte un visiteur dans le cadre du patron de conception Visiteur.
     * Permet de déléguer le traitement de cette affectation à un objet externe.
     *
     * @param v Le visiteur à accepter.
     * @throws Throwable Toute exception levée lors du traitement.
     */
    @Override
    public void accepter(Visiteur v) throws Throwable {
        v.visiter(this);
    }
}
