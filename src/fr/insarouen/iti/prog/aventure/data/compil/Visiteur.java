package fr.iti.prog.aventure.data.compil;

/**
 * Interface pour les classes qui peuvent visitées un Visitable suivant 
 * le patron de conception Visiteur.
 */
public interface Visiteur {

    public void visiter(Object o) throws Throwable;
}