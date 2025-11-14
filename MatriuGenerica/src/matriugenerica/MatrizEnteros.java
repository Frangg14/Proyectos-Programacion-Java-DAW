/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matriugenerica;

import java.util.Random;

public class MatrizEnteros extends MatriuGenerica<Integer>{

    public MatrizEnteros(int tamany) {
        super(tamany);
    }

    @Override
    public Integer suma(Integer a, Integer b) {
        return a+b;
    }

    @Override
    public Integer multiplicacion(Integer a, Integer b) {
        return a*b;
    }

    @Override
    public Integer cero() {
        return 0;
    }

    @Override
    public Integer aleatorio() {
        Random random = new Random();
        return random.nextInt();
    }
    
}
