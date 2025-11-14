/**
 * Autor: Francisco Ganga Gras.
 * Descripció: Cuando encuentra el error no continua con el for. Puse el try dentro del
 * for y ya me lo imprime todo incluidos los errores.
 * 
 */
package ejercicio1;

import java.util.Random;


public class Ejercicio1 {

    public static void main(String[] args) {
        Random random = new Random();
        int n = 100;
        int[] arrayElementos = new int[n];
        
        for(int i=0; i < n; i++){
            arrayElementos[i] = random.nextInt(501);
        }
        
        /*try{
            for(int i = 0; i < 10; i++){
                int index = random.nextInt(201) -50;
                System.out.println("El valor del array de la posición " + index + " es " + arrayElementos[index]);
            }
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("El index " + e.getMessage() + " no pertenece al array");
        }*/
        
        for(int i = 0; i < 10; i++){
            try{
                int index = random.nextInt(201) -50;
                System.out.println("El valor del array de la posición " + index + " es " + arrayElementos[index]);
            } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("El index " + e.getMessage() + " no pertenece al array");
            }
        }
    }
}
