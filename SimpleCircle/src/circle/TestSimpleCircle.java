/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circle;

/**
 *
 * @author frane
 */
public class TestSimpleCircle {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SimpleCircle circulo1 = new SimpleCircle();
        System.out.println("El aréa del círculo " + circulo1.getRadius() + " es " + circulo1.getArea());
        
        SimpleCircle c2 = new SimpleCircle(25);
        System.out.println("El aréa del círculo " + c2.getRadius() + " es " + c2.getArea());
    }
    
}
