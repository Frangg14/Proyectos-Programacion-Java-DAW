package figura;

public class Cercle extends Figura {

    private double radi;

    public Cercle(double radi, String color) {
        super(color);
        this.radi = radi;
    }

    public double getRadi() {
        return radi;
    }

    public void setRadi(double radi) {
        this.radi = radi;
    }

    @Override
    public String toString() {
        return "Cercle " + this.getColor() + " de radi " + this.getRadi();
    }

    @Override
    public double getArea() {
        return Math.PI * Math.pow(radi, 2);
    }

    @Override
    public double getPerimetre() {
        return 2 * Math.PI * radi;
    }

}
