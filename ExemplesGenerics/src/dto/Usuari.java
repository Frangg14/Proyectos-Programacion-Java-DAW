package dto;

public class Usuari extends TaulaBD{
    private String nomComplet;
    private int edat;

    public Usuari(int id, String nomComplet, int edat) {
        super(id, "Usuaris");
        this.nomComplet = nomComplet;
        this.edat = edat;
    }
    
    

    public String getNomComplet() {
        return nomComplet;
    }

    public int getEdat() {
        return edat;
    }
    
    
}
