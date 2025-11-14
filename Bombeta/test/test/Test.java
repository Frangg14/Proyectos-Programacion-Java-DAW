package test;

import bombeta.Bombeta;

public class Test {

    public static void main(String[] args) {
        Bombeta b1, b2;
        b1 = new Bombeta();
        b2 = new Bombeta();
        b1.encendre();
        b2.apagar();
        System.out.println("b1: " + b1.mostrarEstat());
        System.out.println("b2: " + b2.mostrarEstat());
        Bombeta.apagarGeneral();
        System.out.println("\nTallem la llum general.");
        System.out.println("b1: " + b1.mostrarEstat());
        System.out.println("b2: " + b2.mostrarEstat());
        Bombeta.enecendreGeneral();
        System.out.println("\nActivem la llum general.");
        System.out.println("b1: " + b1.mostrarEstat());
        System.out.println("b2: " + b2.mostrarEstat());   
    }
    
}
