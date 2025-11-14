package persona;

public class Alumne extends Persona {
    private int nia;
    private String estudis;

    public Alumne(int nia, String estudis, String dni, String nom, int edat) {
        super(dni, nom, edat);
        this.nia = nia;
        this.estudis = estudis;
    }

    public int getNia() {
        return nia;
    }

    public void setNia(int nia) {
        this.nia = nia;
    }

    public String getEstudis() {
        return estudis;
    }

    public void setEstudis(String estudis) {
        this.estudis = estudis;
    }

    @Override
    public String toString() {
        return super.toString() + " - NIA(" + this.nia + ") - " + this.estudis;
    }
    
    public void saludar(){
        System.out.println("Hola sóc un alumne: " + this);
    }
    
    
}
