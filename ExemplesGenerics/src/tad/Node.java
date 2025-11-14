package tad;

public class Node<T> {
    private T element;
    private Node seguent;

    public Node(T element) {
        this.element = element;
        this.seguent = null;
    }

    public T getElement() {
        return element;
    }

    public Node getSeguent() {
        return seguent;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public void setSeguent(Node seguent) {
        this.seguent = seguent;
    }
    
    
    
    
    
    
}
