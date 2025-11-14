package model;

import java.io.Serializable;

public class Producte implements Comparable<Producte>, Serializable{
    private int codi;
    private String nom;
    private double preu;
    private int iva;

    public Producte(int codi, String nom, double preu, int iva) {
        this.codi = codi;
        this.nom = nom;
        this.preu = preu;
        this.iva = iva;
    }

    @Override
    public int compareTo(Producte o) {
        return getCodi() - o.getCodi();
    }

    public int getCodi() {
        return codi;
    }

    public void setCodi(int codi) {
        this.codi = codi;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPreu() {
        return preu;
    }

    public double getPVP(){
        return preu * (1 + iva/100.);
    }
    public void setPreu(double preu) {
        this.preu = preu;
    }

    public int getIva() {
        return iva;
    }

    public void setIva(int iva) {
        this.iva = iva;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + this.codi;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Producte other = (Producte) obj;
        return this.codi == other.codi;
    }
    
    public String toLinia(){
        return codi + ";" + nom + ";" + preu + ";" + iva;
    }
    
    public static Producte toProducte(String linia){
        String[] dades = linia.split(";");
        return new Producte(
                Integer.parseInt(dades[0]),
                dades[1],
                Double.parseDouble(dades[2]),
                Integer.parseInt(dades[3])
        );
    }
    
    
    
}
