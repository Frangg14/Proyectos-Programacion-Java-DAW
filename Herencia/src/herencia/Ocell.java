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
public class Ocell extends Animal{
    private int metresVol;

    public Ocell() {
        this.metresVol = 5;
        //this.nom = "Pepito";
        //this.setNom("Pepito");
    }

    public void imprimir(){
        System.out.println(this + ", metres de vol=" + metresVol);
    }
    
    
    
    
    

    
    
    
}
