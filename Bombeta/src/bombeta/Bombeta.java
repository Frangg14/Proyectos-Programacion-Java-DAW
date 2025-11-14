package bombeta;

public class Bombeta {

    // Atributs de classe o estàtics
    private static boolean interruptorGeneral = true;
    // Atributs d'objecte o d'instància
    private boolean interruptor;

    // Constructors
    public Bombeta() {
        this.interruptor = false;
    }

    // Mètodes de classe o estàtics
    public static void enecendreGeneral() {
        interruptorGeneral = true;
    }

    public static void apagarGeneral() {
        interruptorGeneral = false;
    }

    // Mètodes d'objecte o d'instància
    public void encendre() {
        this.interruptor = true;
    }

    public void apagar() {
        this.interruptor = false;
    }

    public boolean estat() {
        return interruptorGeneral && interruptor;
    }

    public String mostrarEstat() {
        return estat() ? "Encesa" : "Apagada";
    }

}
