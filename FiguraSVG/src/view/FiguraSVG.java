package view;

import controller.ShapeDAO;
import java.util.List;
import model.Shape;

public class FiguraSVG {

    public static void main(String[] args) {
        List<Shape> llista = ShapeDAO.fileToShapes();
        ShapeDAO.shapesToFile(llista);
    }
    
}
