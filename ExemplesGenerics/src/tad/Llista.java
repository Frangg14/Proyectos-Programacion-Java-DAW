package tad;

public class Llista<T> {

    private Node<T> primer;
    private Node<T> ultim;

    public Llista(Node<T> primer) {
        this.primer = primer;
        this.ultim = primer;
    }
    
    public void afegirAlPrincipi(T element){
        // Completar
    }

    public void afegirAlFinal(T element) {
        if (primer == null) {
            this.primer = new Node<>(element);
            this.ultim = primer;
        } else {
            ultim.setSeguent(new Node<>(element));
            ultim = ultim.getSeguent();
        }
    }

    public void mostrar() {
        Node<T> aux = primer;
        System.out.print("[ ");
        while (aux != null) {
            System.out.print(aux.getElement() + " ");
            aux = aux.getSeguent();
        }
        System.out.println("]");
    }

    public T eliminarPrimer() {
        if (primer == null) {
            return null;
        }
        T eliminat = primer.getElement();
        primer = primer.getSeguent();
        if(primer == null) ultim = null;
        return eliminat;
    }
    
    public T eliminarUltim(){
        if(primer == null) return null;
        T eliminat = ultim.getElement();
        if(primer == ultim){
            primer = null; ultim = null;
            return eliminat;
        }
        Node<T> aux = primer;
        // aux es posiciona en la penúltima posició
        while(aux.getSeguent().getSeguent() != null){
            aux = aux.getSeguent();
        }
        ultim = aux;
        ultim.setSeguent(null);
        return eliminat;
        
    }

}
