package solucio.poo2;

import poo.*;

public abstract class CriaturaMarina {
    private final int edat;
    private final String nom;

    public CriaturaMarina(String nom, int edat) {
        this.nom = nom;
        this.edat = edat;
    }

    public abstract void alimentar();
    public abstract String getTipus();
    public abstract void nadar();

    @Override
    public String toString() {
        return getTipus() + ": nom=" + nom + ", edat=" + edat;
    }
   
}
