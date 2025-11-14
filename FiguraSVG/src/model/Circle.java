
package model;

public class Circle implements Shape{
    private final int xCoordinate;
    private final int yCoordinate;
    private final int radius;
    private final String strokeColor;
    private final int strokeWidth;
    private final String fillColor;

    public Circle(int xCoordinate, int yCoordinate, int radius, String strokeColor, int strokeWidth, String fillColor) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.radius = radius;
        this.strokeColor = strokeColor;
        this.strokeWidth = strokeWidth;
        this.fillColor = fillColor;
    }

    public int getxCoordinate() {
        return xCoordinate;
    }

    public int getyCoordinate() {
        return yCoordinate;
    }

    public int getRadius() {
        return radius;
    }

    public String getStrokeColor() {
        return strokeColor;
    }

    public int getStrokeWidth() {
        return strokeWidth;
    }

    public String getFillColor() {
        return fillColor;
    }
    
    @Override
    public String toSVG() {
        return "<circle cx='"+ getxCoordinate() + "' cy='" + getyCoordinate() + "' r='" + getRadius() + "' stroke='" + getStrokeColor() + "' stroke-width='" + getStrokeWidth() + "' fill='" + getFillColor() + "' />\n";
    }
    
}
