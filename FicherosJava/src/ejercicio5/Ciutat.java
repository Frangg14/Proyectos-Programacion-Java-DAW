/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

import java.io.Serializable;

public class Ciutat implements Serializable{
    private String nom;
    private String provincia;

    public Ciutat(String nom, String provincia) {
        this.nom = nom;
        this.provincia = provincia;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
    
    public String toLinia(){
        return nom + ";" + provincia;
    }

    @Override
    public String toString() {
        return nom + "( " + provincia + " )";
    }
    
    
    
    public static Ciutat toCiutat(String linia){
        String[] dades = linia.split(";");
        return new Ciutat(
                dades[0],
                dades[1]
        );
    }
}
