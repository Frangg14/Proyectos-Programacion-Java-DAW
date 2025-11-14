/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriugenerica;

public class TestMatrizEnteros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MatrizEnteros matriz = new MatrizEnteros(2);
        Integer suma = matriz.suma(2, 4);
        Integer multi = matriz.multiplicacion(5, 9);
        
        System.out.println(suma);
        System.out.println(multi);
    }
    
}
