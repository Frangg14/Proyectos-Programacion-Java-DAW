package solucio.poo2;

import poo.*;

public class Dofi extends Cetaci {
    private final String especie;

    public Dofi(String especie, int longitud, String nom, int edat) {
        super(longitud, nom, edat);
        this.especie = especie;
    }
  
    @Override
    public String getTipus(){
        return "Dofí";
    }
    @Override
    public String toString() {
        return super.toString() + ", espècie=" + especie;
    }
}
