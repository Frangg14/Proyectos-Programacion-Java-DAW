package persona;

public class Treballador extends Persona{
    private String empresa;
    private String ofici;

    public Treballador(String empresa, String ofici, String dni, String nom, int edat) {
        super(dni, nom, edat);
        this.empresa = empresa;
        this.ofici = ofici;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getOfici() {
        return ofici;
    }

    public void setOfici(String ofici) {
        this.ofici = ofici;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + this.empresa + " - " + this.ofici;
    }
    
    public void saludar(){
        System.out.println("Hola sóc un treballador: " + this);
    }
    
    
}
