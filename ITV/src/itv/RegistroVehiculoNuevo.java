/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itv;

import static itv.TipusVehicle.CAMIO;
import static itv.TipusVehicle.COTXE;
import static itv.TipusVehicle.FURGONETA;
import static itv.TipusVehicle.MICROBUS;
import static itv.Vehicle.PATRO_MATRICULA;
import itv.util.GestorIO;

public class RegistroVehiculoNuevo extends OpcionTaller{
    private String modelo;
    private String matricula;
    private TipusVehicle tipoVehiculo;
    private int cc;
    private int cilindros;
    private int numPlazas;
    private double pma;

    public RegistroVehiculoNuevo(String modelo, String matricula, TipusVehicle tipoVehiculo, int cc, int cilindros, int numPlazas, double pma, String titulo, Taller taller) {
        super(titulo, taller);
        this.modelo = modelo;
        if(matricula.trim().matches(PATRO_MATRICULA)){
            this.matricula = matricula;
        } else {
            this.matricula = null;
        }
        this.tipoVehiculo = tipoVehiculo;
        this.cc = cc;
        this.cilindros = cilindros;
        this.numPlazas = numPlazas;
        this.pma = pma;
    }

    private String getModelo() {
        return modelo;
    }

    private String getMatricula() {
        return matricula;
    }

    private TipusVehicle getTipoVehiculo() {
        return tipoVehiculo;
    }

    private int getCc() {
        return cc;
    }

    private int getCilindros() {
        if(this.tipoVehiculo == COTXE || this.tipoVehiculo == MICROBUS){
            if(this.cilindros >= 2 || this.cilindros <= 6){
                return this.cilindros;
            } else {
                this.cilindros = 0;
                return this.cilindros;
            }
        }
        if(this.tipoVehiculo == FURGONETA){
            if(this.cilindros >= 4 || this.cilindros <= 10){
                return this.cilindros;
            } else {
                this.cilindros = 0;
                return this.cilindros;
            }
        }
        if(this.tipoVehiculo == CAMIO){
            if(this.cilindros >= 8 || this.cilindros <= 16){
                return this.cilindros;
            } else {
                this.cilindros = 0;
                return this.cilindros;
            }
        }
        return this.cilindros;
    }

    private int getNumPlazas() {
        return numPlazas;
    }

    private double getPma() {
        return pma;
    }
    
    private Vehicle recogerNuevoVehiculo(){
        Vehicle vehiculoRecogido = new Vehicle(this.getMatricula(),this.getModelo(),
                this.getTipoVehiculo(),this.getCilindros(),this.getCc());
        switch(this.getTipoVehiculo()){
            case COTXE:
                Coche cocheRecogido = new Coche(this.getMatricula(),this.getModelo(),this.getTipoVehiculo(),this.getCc(),
                        this.getCilindros(),this.getNumPlazas());
                return cocheRecogido;
            case MICROBUS:
                Microbus microbusRecogido = new Microbus(this.getMatricula(),this.getModelo(),this.getTipoVehiculo(),this.getCc(),
                this.getCilindros(),this.getNumPlazas());
                return microbusRecogido;
            case FURGONETA:
                Furgoneta furgonetaRecogida = new Furgoneta(this.getMatricula(),this.getModelo(),this.getTipoVehiculo(),this.getCilindros(),
                this.getCc(),this.getPma());
                return furgonetaRecogida;
            case CAMIO:
                Camion camionRecogido = new Camion(this.getMatricula(),this.getModelo(),this.getTipoVehiculo(),this.getCilindros(),
                this.getCc(),this.getPma());
                return camionRecogido;
        }
        return vehiculoRecogido;
    }
    
    @Override
    public void ejecutar() {

    }
    
}
