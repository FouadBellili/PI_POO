package fr.insarouen.iti.prog.aventure.elements;

/**
 * Interface des Entités pouvant exécuter une action.
 */
public interface Executable{

    /**
     * Méthode générale d'exécution.
     * @throws Throwable levées lors de l'exécution des actions.
     */
    public abstract void executer() throws Throwable;
}