package solucio.poo2;


public class Tortuga extends CriaturaMarina implements Amagable{

    public Tortuga(String nom, int edat) {
        super(nom, edat);
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentant-me lentament.");
    }

    @Override
    public void amagarse() {
        System.out.println("Amagant-me lentament...");
    }

    @Override
    public String getTipus() {
        return "Tortuga";
    }

    @Override
    public void nadar() {
        System.out.println("Nadant lentament...");
    }
    
}
