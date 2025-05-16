package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;


public class AppelFonction implements Argument {
     private List<Argument> arguments;
     private NomFonction nomFonction;

     public AppelFonction(NomFonction nomFonction, Collection<Argument> arguments) {
          this.nomFonction = nomFonction;
          this.arguments = new ArrayList<Argument>(arguments);
     }

     public List<Argument> getArguments(){
          return List.copyOf(this.arguments);
     }

     public NomFonction getNomFonction(){
          return this.nomFonction;
     }

     public void accepter(Visiteur v) throws Throwable{
          v.visiter(this);
     }
}
