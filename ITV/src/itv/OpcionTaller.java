/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public abstract class OpcionTaller extends Opcion{
    protected Taller taller;

    public OpcionTaller(String titulo, Taller taller) {
        super(titulo);
        this.taller = taller;
    }
    
    public double getValorDouble(String nombre, double min, double max){
        return (min+max) / 2;
    }
    
    public int getValorInt(String nombre, int min, int max){
        return (min+max) / 2;
    }
}
