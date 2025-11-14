package dto;

public abstract class TaulaBD {
    
    private final int id;
    private final String nomTaula;

    public TaulaBD(int id, String nomTaula) {
        this.id = id;
        this.nomTaula = nomTaula;
    }
  
    
    public int getId(){
        return id;
    }
    
    public String getNomTaula(){
        return nomTaula;
    }
    
}
