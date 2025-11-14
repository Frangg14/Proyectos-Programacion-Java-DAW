/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package itv;

public enum TipusVehicle {
    COTXE, FURGONETA, MICROBUS, CAMIO, RES;
    
        
    @Override
    public String toString() {
        switch(this) {
            case COTXE:
                return "Cotxe";
                
            case FURGONETA:
                return "Furgoneta";
                
            case MICROBUS:
                return "Microbús";
                
            case CAMIO:
                return "Camió";
        }
        
        return null;
    }
}
