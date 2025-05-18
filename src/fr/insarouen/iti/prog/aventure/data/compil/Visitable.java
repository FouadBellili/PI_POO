package fr.insarouen.iti.prog.aventure.data.compil;

/**
 * Interface pour les classes qui peuvent être visitées par un visiteur suivant 
 * le patron de conception Visiteur.
 */
public interface Visitable {
    /**
     * Permet d'acceper un visiteur.
     * @param v le visiteur
     * @throws Throwable exceptions
     */
    public void accepter(Visiteur v) throws Throwable;
}