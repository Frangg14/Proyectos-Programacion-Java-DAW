package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Persona {
    private final int codi;
    private final String nom;
    private final String cognoms;
    private final LocalDate dataNaixement;

    public Persona(int codi, String nom, String cognoms, LocalDate dataNaixement) {
        this.codi = codi;
        this.nom = nom;
        this.cognoms = cognoms;
        this.dataNaixement = dataNaixement;
    }

    public int getCodi() {
        return codi;
    }

    public String getNom() {
        return nom;
    }

    public String getCognoms() {
        return cognoms;
    }

    public LocalDate getDataNaixement() {
        return dataNaixement;
    }

    @Override
    public String toString() {
        return "Persona{" + "codi=" + codi + ", nom=" + nom + ", cognoms=" + cognoms + ", dataNaixement=" + dataNaixement + '}';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 41 * hash + this.codi;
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
        final Persona other = (Persona) obj;
        return this.codi == other.codi;
    }
    
    public static int seguentCodi(ArrayList<Persona> llista){
        int max = 0;
        for (Persona persona : llista) {
            if(persona.getCodi() > max) max = persona.getCodi();
        }
        return max + 1;
    }
    
    
    
    
}
