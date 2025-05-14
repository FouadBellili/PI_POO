package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import java.util.Collection;

public class Config {
    private Collection<Affectation> affectations;

    public Config(Collection<Affectation> affectations){
        this.affectations = affectations;
    }

    public Collection<Affectation> getAffectations(){
        return this.affectations;
    }
}
