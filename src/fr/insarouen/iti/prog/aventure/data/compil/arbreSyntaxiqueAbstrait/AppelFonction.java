package fr.insarouen.iti.prog.aventure.data.compil.arbreSyntaxiqueAbstrait;

import java.util.Collection;

public class AppelFonction {
     private Collection<Argument> arguments;
     private NomFonction nomFonction;

     public AppelFonction(NomFonction nomFonction, Collection<Argument> arguments) {
          this.nomFonction = nomFonction;
          this.arguments = arguments;
     }

     public Collection<Argument> getArguments(){
          return this.arguments;
     }

     public NomFonction getNomFonction(){
          return this.nomFonction;
     }
}
