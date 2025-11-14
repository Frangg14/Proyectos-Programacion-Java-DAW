/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.ArrayList;

public class Pila {
    private ArrayList<Object> lista = new ArrayList();
    
    public boolean estaVacia(){
        return lista.isEmpty();
    }
    
    public int getTamanyo(){
        return lista.size();
    }
    
    public Object cima(){
        return lista.indexOf(getTamanyo() - 1);
    }
    
    public Object sacar(Object object){
        return lista.remove(object);
    }
    
    public void anyadir(Object object){
        lista.add(object);
    }
    
    public void imprimir(){
        for (Object listaCola : lista) {
            System.out.println(lista);
        }
    }
}
