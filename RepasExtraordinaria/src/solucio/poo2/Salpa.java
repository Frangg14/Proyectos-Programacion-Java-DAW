
package solucio.poo2;

public class Salpa extends Peix implements Amagable {

    public Salpa(String color, String nom, int edat) {
        super(color, nom, edat);
    }

    @Override
    public void amagarse() {
        System.out.println("Amagant-me...");
    }
    
    @Override
    public String getTipus(){
        return "Salpa";
    }
    
}
