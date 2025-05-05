package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;

public class testNom {

    public static void main(String[] args) throws NomDEntiteDejaUtiliseDansLeMondeException{
        Monde m = new Monde("é");
        for (int i = 0; i<100; i++){
            Entite e = new Entite(m.genererNom("prefixe"), m){};
            System.out.println(e.getNom());
        }
    }
}