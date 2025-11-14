package model;

public class Rectangle implements Shape{
    private final int xCoordinate;
    private final int yCoordinate;
    private final int width;
    private final int height;
    private final String strokeColor;
    private final int strokeWidth;
    private final String fillColor;

    public Rectangle(int xCoordinate, int yCoordinate, int width, int height, String strokeColor, int strokeWidth, String fillColor) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.width = width;
        this.height = height;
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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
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
        return "<rect x='" + getxCoordinate() + "' y='" + getyCoordinate() + "' width='" + getWidth() + "' height='" + getHeight() + "' stroke='" + getStrokeColor() + "' stroke-width='" + getStrokeWidth() + "' fill='" + getFillColor() + "' />\n";
    }
    
    
}
