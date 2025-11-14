package persona;
public class Persona {
    protected String dni;
    protected String nom;
    protected int edat;

    public Persona(String dni, String nom, int edat) {
        this.dni = dni;
        this.nom = nom;
        this.edat = edat;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getEdat() {
        return edat;
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    @Override
    public String toString() {
        return this.dni + " - " + this.nom + " - " + this.edat;
    }
    
    public void saludar(){
        System.out.println("Hola sóc una persona: " + this);
    }
    
    
}
