
package modelo;

public record Alumno(String nombre, double notaT1, double notaT2, double notaT3){
    @Override
    public String toString(){
        return String.format("%-40s", nombre) + "\t" + notaT1 + "\t\t" + notaT2 + "\t\t" + notaT3 + "\t\t" + String.format("%.2f",(notaT1 + notaT2 + notaT3)/3);
    }
}
