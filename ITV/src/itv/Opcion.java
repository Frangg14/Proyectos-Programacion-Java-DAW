/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

import itv.util.GestorIO;

public abstract class Opcion {

    protected String titulo;

    public Opcion(String titulo) {
        this.titulo = titulo;
    }
    
    public void mostrarOpcion(int numOpcion){
        GestorIO cs = new GestorIO();
        switch(numOpcion){
            case 1:
                cs.out("Alta y recepción de vehículos.");
                break;
            case 2:
                cs.out("Reclamar vehículo para entrar al box.");
                break;
            case 3:
                cs.out("Mover vehículo de fase en el box.");
                break;
            case 4:
                cs.out("Información del estado de un box concreto.");
                break;
            case 5:
                cs.out("Información general de los boxes");
                break;
            case 6:
                cs.out("Calcular y pagar el vehiculo revisado");
                break;
            case 7:
                cs.out("Cálculo de ingresos.");
                break;
            case 8:
                cs.out("Salir del programa");
                break;
        }
    }
    
    public abstract void ejecutar();
}
