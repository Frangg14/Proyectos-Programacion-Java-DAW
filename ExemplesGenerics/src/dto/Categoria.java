package dto;

public class Categoria extends TaulaBD{
    private final String nomCategoria;

    public Categoria(int id, String nomCategoria) {
        super(id, "Categories");
        this.nomCategoria = nomCategoria;
    }
    
    public String getNomCategoria() {
        return nomCategoria;
    }
}
