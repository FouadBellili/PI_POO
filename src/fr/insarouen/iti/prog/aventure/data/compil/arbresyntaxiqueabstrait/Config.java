package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

import java.util.List;
import java.util.ArrayList;


public class Config implements Visitable {
    private List<Affectation> affectations;

    public Config(List<Affectation> affectations){
        this.affectations = new ArrayList<Affectation>(affectations);
    }

    public List<Affectation> getAffectations(){
        return List.copyOf(this.affectations);
    }

    @Override
    public void accepter(Visiteur v) throws Throwable {
        v.visiter(this);
    }
}
