/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package geometricobject;

import geometricobject.Circle;
import geometricobject.GeometricObject;
import static java.lang.Thread.sleep;

/**
 *
 * @author jrmd
 */
public class TestGO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException{
        GeometricObject go1 = new GeometricObject();
        go1.setColor("blue");
        
        System.out.println(go1);
        sleep(2000);
        
        GeometricObject go2 = new GeometricObject("red",true);
        System.out.println(go2);
        
        Circle c1 = new Circle();
        Circle c2 = new Circle(30,"green",true);
        
        System.out.println(c1 + "\n" + c2);
    }
    
}
