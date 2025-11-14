/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

public class Coche extends TransportePersonas{

    public Coche(String matricula, String model, TipusVehicle tipusVehicle, int cc, double cilindrada, int plazas) {
        super(matricula, model, tipusVehicle, cilindrada, cc, plazas);
    }
    
    @Override
    public double calcularPrecio() {
        if(super.getPlazas() <= 3 && super.getPlazas() >= 2){
            if(super.getCilindrada() > 1200){
                return super.calcularPrecio() + 10;
            } else {
            return super.calcularPrecio();
            }
        }
        
        if(super.getPlazas() > 3 && super.getPlazas() <= 7){
            if(super.getCc() >= 1200){
                return super.calcularPrecio() + 10 + (double) super.getPlazas() * 1.5;
            } else {
            return super.calcularPrecio() + (double) super.getPlazas() * 1.5;
            }
        } else {
            return 0;
        }
    }
}
