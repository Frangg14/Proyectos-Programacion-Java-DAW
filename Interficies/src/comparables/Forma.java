/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comparables;

/**
 *
 * @author jmas
 */
public abstract class Forma {
    protected String color;
    protected boolean farciment;
    
    public Forma(String color, boolean farciment) {
        this.color = color;
        this.farciment = farciment;
    }
    
    public abstract double getArea();
    public abstract double getPerimetre();
}
