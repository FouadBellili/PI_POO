package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

import fr.insarouen.iti.prog.aventure.data.compil.Visitable;
import fr.insarouen.iti.prog.aventure.data.compil.Visiteur;

public class Affectation implements Visitable{
    private ID id;
    private AppelFonction appel;

    public Affectation(ID id, AppelFonction appel){
        this.id = id;
        this.appel = appel;
    }

    public ID getId(){
        return this.id;
    }

    public AppelFonction getAppel(){
        return this.appel;
    }

    @Override
    public void accepter(Visiteur v) throws Throwable {
        v.visiter(this);
    }
}
