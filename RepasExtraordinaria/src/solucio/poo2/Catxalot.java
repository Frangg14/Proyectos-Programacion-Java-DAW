package solucio.poo2;

import poo.*;

public class Catxalot extends Cetaci {
    private final int pes;

    public Catxalot(int pes, int longitud, String nom, int edat) {
        super(longitud, nom, edat);
        this.pes = pes;
    }
    
    @Override
    public String getTipus(){
        return "Catxalot";
    }
    
    @Override
    public String toString() {
        return super.toString() + ", pes=" + pes;
    }
}
