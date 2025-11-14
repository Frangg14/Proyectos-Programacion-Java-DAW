package figura;

public class Rectangle extends Figura{
    private double base;
    private double altura;

    public Rectangle(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Rectangle " + this.getColor() + " de base " + this.getBase() + " i altura " + this.getAltura();
                
    }

    @Override
    public double getArea() {
        return base * altura;
    }

    @Override
    public double getPerimetre() {
        return 2 * base + 2 * altura;
    }
    
}
