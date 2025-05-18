package fr.insarouen.iti.prog.aventure.data.compil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Interface pour les classes qui peuvent visitées un Visitable suivant 
 * le patron de conception Visiteur.
 */
public interface Visiteur {

    /**
     * Methode par défaut de l'interface Visiteur.
     * Cherche si la méthode viositer est implémenter pour l'objet visitable.
     * @param leVisitable l'objet à visiter.
     * @exception Throwable toute exception susceptioble d'être levée pendant la visite. 
     */
    default public void visiter(Object leVisitable) throws Throwable{
        Class typeDuVisitable = leVisitable.getClass();
        boolean methodeInvoquee = false;
        Method methode;
        do {    
            try {
                methode = getClass().getMethod("visiter", new Class[] {typeDuVisitable});
                methodeInvoquee = true;
                methode.invoke(this, new Object[] {leVisitable});
            } catch (NoSuchMethodException e) {
                if (typeDuVisitable != Object.class)
                    typeDuVisitable = typeDuVisitable.getSuperclass();                
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } while (!methodeInvoquee && typeDuVisitable != Object.class);
        if (!methodeInvoquee){
            throw new NoSuchMethodException("Impossible de trouver la bonne méthode visiter");
    }
    }
}