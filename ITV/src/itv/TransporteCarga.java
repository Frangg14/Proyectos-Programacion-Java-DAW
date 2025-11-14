/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class TransporteCarga extends Vehicle{
    private double pma;

    public TransporteCarga(String matricula, String model, TipusVehicle tipusVehicle, double cilindrada, int cc, double pma) {
        super(matricula, model, tipusVehicle, cilindrada, cc);
        this.pma = pma;
    }

    public double getPma() {
        return this.pma;
    }
    
    

    @Override
    public double calcularPrecio() {
        if(super.getCilindrada() < 10){
            return super.calcularPrecio() + 3 * getPma();
        } else {
            return super.calcularPrecio() + 4 * getPma();
        }
    }
}
