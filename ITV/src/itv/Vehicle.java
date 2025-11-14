/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package itv;

import static itv.TipusVehicle.*;

class Vehicle {

    private String matricula;
    private String model;
    private TipusVehicle tipusVehicle;
    private double cilindrada;
    private int cc;
    
    public static final String PATRO_MATRICULA = "\\d{4}[A-Z]{3}";

    public Vehicle(String matricula, String model, TipusVehicle tipusVehicle, double cilindrada, int cc) {
        if(matricula.trim().matches(PATRO_MATRICULA)){
            this.matricula = matricula;
        } else {
            this.matricula = null;
        }
        this.model = model;
        this.tipusVehicle = tipusVehicle;
        this.cilindrada = cilindrada;
        this.cc = cc;
    }
   
    public boolean teEsta(String matricula) {
        if(matricula != null) return this.matricula.equals(matricula);
        else throw new RuntimeException("ERROR. Matricula és null");
    }   
    
    @Override
    public String toString() {
        return "Matricula:" + matricula + " Model:" + model + " Tipus:" + tipusVehicle.toString();
    }

    String getMatricula() {
        return this.matricula;
    }

    public int getCc() {
        return this.cc;
    }

    public double getCilindrada() {
        if(this.tipusVehicle == COTXE || this.tipusVehicle == MICROBUS){
            if(this.cilindrada >= 2 || this.cilindrada <= 6){
                return this.cilindrada;
            } else {
                this.cilindrada = 0;
                return this.cilindrada;
            }
        }
        if(this.tipusVehicle == FURGONETA){
            if(this.cilindrada >= 4 || this.cilindrada <= 10){
                return this.cilindrada;
            } else {
                this.cilindrada = 0;
                return this.cilindrada;
            }
        }
        if(this.tipusVehicle == CAMIO){
            if(this.cilindrada >= 8 || this.cilindrada <= 16){
                return this.cilindrada;
            } else {
                this.cilindrada = 0;
                return this.cilindrada;
            }
        }
        return this.cilindrada; 
    }

    public String getModel() {
        return model;
    }

    public TipusVehicle getTipusVehicle() {
        return tipusVehicle;
    }
    
    
    
    public static TipusVehicle tipusSegonsIndex(int index) {
        
        switch(index) {
            case 1:
                return COTXE;
            case 2:
                return FURGONETA;
            case 3:
                return MICROBUS;
            case 4:
                return CAMIO;
        }
        
        return RES;
    }
    
    public double calcularPrecio(){
        return 15 * getCilindrada();
    }
}
