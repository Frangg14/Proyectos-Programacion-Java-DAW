/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package geometricobject;

/**
 *
 * @author jrmd
 */
public class Circle extends GeometricObject {
    private double radius;
    public Circle(){
        
    }
    
    public Circle(double radius){
        this.radius = radius;
    }
    
    public Circle(double radius, String color, boolean filled){
        this.radius = radius;
        this.setColor(color);
        this.setFilled(filled);
    }

    @Override
    public String toString() {
        return "Circle{" + "radius=" + radius + " ,color=" + this.getColor() + " ,filled=" + this.isFilled() + " ,date=" + this.getDateCreated() + '}';
    }
}
