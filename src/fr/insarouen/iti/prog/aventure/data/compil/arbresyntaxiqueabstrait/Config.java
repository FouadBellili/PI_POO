package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import java.util.List;
import java.util.ArrayList;


public class Config {
    private List<Affectation> affectations;

    public Config(List<Affectation> affectations){
        this.affectations = new ArrayList<Affectation>(affectations);
    }

    public List<Affectation> getAffectations(){
        return List.copyOf(this.affectations);
    }
}
