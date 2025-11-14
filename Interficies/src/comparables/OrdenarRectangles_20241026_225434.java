/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comparables;

import java.util.Arrays;

/**
 *
 * @author jmas
 */
public class OrdenarRectangles {
    public static void main(String[] args) {
        RectangleComparable[] rectangles = {
            new RectangleComparable(3, 5, "Azul", true),
            new RectangleComparable(2, 5, "Rojo", true),
            new RectangleComparable(8, 9, "Verde", true),
            new RectangleComparable(1, 2, "Amarillo", true)};
        
        Arrays.sort(rectangles);
        
        for (RectangleComparable rectangle : rectangles) {
            System.out.println(rectangle);
        }
    }
}
