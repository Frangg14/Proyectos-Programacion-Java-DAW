/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tv;

/**
 *
 * @author frane
 */
public class TestTV {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        TV tv1 = new TV(1,0,false);
        TV tv2 = new TV(1,0,false);
        
        tv1.encender();
        
        tv1.subirVolumen();
        tv1.bajarCanal();
        
        tv2.encender();
        tv2.subirVolumen();
        tv2.subirVolumen();
        
        System.out.println("Tele 1 : " + tv1.getCanal() + " canal | " + tv1.getVolumen() + " volumen | " + tv1.isEncendido());
    }
    
}
