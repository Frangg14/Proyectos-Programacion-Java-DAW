package dto;

public class Producte extends TaulaBD{
    private String nomProducte;
    private double preu;
    private int iva;

    public Producte(int id, String nomProducte, double preu, int iva) {
        super(id, "Productes");
        this.nomProducte = nomProducte;
        this.preu = preu;
        this.iva = iva;
    }
    
    

    public String getNomProducte() {
        return nomProducte;
    }

    public double getPreu() {
        return preu;
    }

    public int getIva() {
        return iva;
    }
    
    
}
