/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class Camion extends TransporteCarga{
    
    public Camion(String matricula, String model, TipusVehicle tipusVehicle, double cilindrada, int cc, double pma) {
        super(matricula, model, tipusVehicle, cilindrada, cc, pma);
    }

    @Override
    public double calcularPrecio() {
        if(super.getCc() > 2000){
            return super.calcularPrecio() + 40 + (super.calcularPrecio() * 0.2) + 20;
        } else {
            return super.calcularPrecio() + 40 + (super.calcularPrecio() * 0.2);
        } 
    }
    
    
}
