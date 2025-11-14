/**
 * Autor: Francisco Ganga Gras.
 * Descripció: El programa copila hasta que pongo un dato incorrecto. Cuando encuentra el error no imprime más.
 * La solución que he visto es hacer un try-catch en cada triángulo que se vaya a crear.
 * 
 */
package ejercicio2;


public class Triangulo {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double lado1, double lado2, double lado3) throws TriangleIlegalException{
        if(lado1 <= 0 || lado2 <= 0 || lado3 <= 0){
            throw new TriangleIlegalException("¡ERROR! Los lados del triángulo deben ser mayores a cero.");
        }
        if(lado1 + lado2 <= lado3 || lado1 + lado3 <= lado2 || lado2 + lado3 <= lado1){
            throw new TriangleIlegalException("¡ERROR! Los lados proporcionados no forman un triángulo válido.");
        }
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double getLado1() {
        return lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public double getLado3() {
        return lado3;
    }
 
    
    public static void main(String[] args) {
        try {
            Triangulo t1 = new Triangulo(3, 4, 5);
            System.out.println("El triángulo t1 es válido.");
            
        } catch (TriangleIlegalException e) {
            System.out.println("Se ha producido una excepción en t1: " + e.getMessage());
        }
        try {
            Triangulo t2 = new Triangulo(1, 1, 3);
            System.out.println("El triángulo t2 es válido.");
        } catch (TriangleIlegalException e){
            System.out.println("Se ha producido una excepción en t2: " + e.getMessage());
        }
        try {
            Triangulo t3 = new Triangulo(4.2, 8, 10);
            System.out.println("El triángulo t3 es válido.");
        } catch (TriangleIlegalException e){
            System.out.println("Se ha producido una excepción en t3: " + e.getMessage());
        }
        try {
            Triangulo t4 = new Triangulo(-4.2, 8, 10);
            System.out.println("El triángulo t4 es válido.");
        } catch (TriangleIlegalException e){
            System.out.println("Se ha producido una excepción en t4: " + e.getMessage());
        }
        
        
            
    }
}
