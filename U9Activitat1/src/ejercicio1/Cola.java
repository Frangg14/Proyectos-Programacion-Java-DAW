/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.ArrayList;

public class Cola {
    private ArrayList<Object> lista = new ArrayList();
    
    public boolean estaVacia(){
        return lista.isEmpty();
    }
    
    public int getTamanyo(){
        return lista.size();
    }
    
    public Object primero(){
        return lista.getFirst();
    }
    
    public Object sacar(Object object){
        return lista.remove(object);
    }
    
    public void anyadir(Object object){
        lista.add(object);
    }
    
    public void imprimir(){
        System.out.println(lista);
    }
}
