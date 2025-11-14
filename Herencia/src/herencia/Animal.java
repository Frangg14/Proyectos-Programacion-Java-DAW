/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package herencia;

/**
 *
 * @author jmas
 */
public class Animal {
    private String nom;
    private int edat;

    public Animal() {
        this.nom = "Anònim";
        this.edat = 10;
    }

    @Override
    public String toString() {
        return "nom=" + nom + ", edat=" + edat;
    }
    
    
    
}
