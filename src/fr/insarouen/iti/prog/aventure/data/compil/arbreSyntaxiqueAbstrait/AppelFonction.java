package fr.insarouen.iti.prog.aventure.data.compil.arbreSyntaxiqueAbstrait;

import java.util.Collection;

public class AppelFonction {
   private Collection<Argument> arguments;

   public AppelFonction(Collection<Argument> arguments) {
        this.arguments = arguments;
   }

   public Collection<Argument> getArguments(){
        return this.arguments;
   }
}
