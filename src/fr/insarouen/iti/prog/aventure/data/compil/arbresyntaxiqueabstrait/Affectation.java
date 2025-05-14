package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

public class Affectation {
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
}
