/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trigonometria;

public class Angle {
    private double grados;
    
    //Métodos de instancia

    public Angle(double grados) {
        if(grados > 0 && grados < 360){
            this.grados = grados;
        } else {
            this.grados = 0.0;
        }
    }
    
    public Angle clonar(){
        return new Angle(this.grados);
    } /*Es la única solución que se me ha ocurrido, poner el método clonar()*/
    
    public double toRadians(){
        return this.grados * (180/Math.PI);
    }

    public double getGrados() {
        return grados;
    }

    public void setGrados(double grados) {
        this.grados = grados;
    }
    
    public double getSinus(){
        double anguloEnRadianes = Math.toRadians(this.grados);
        return Math.sin(anguloEnRadianes);
    }
    
    public double getCosinus(){
        double anguloEnRadianes = Math.toRadians(this.grados);
        return Math.cos(anguloEnRadianes);
    }
    
    public double getTangent(){
        double anguloEnRadianes = Math.toRadians(this.grados);
        return Math.tan(anguloEnRadianes);
    }
    
    public boolean esAgudo(){
        return this.grados < 90 && this.grados >= 0;
    }
    
    public boolean esRecto(){
        return this.grados == 90;
    }
    
    public boolean esObtuso(){
        return this.grados > 90 && this.grados <= 360;
    }
    
    public double simplificar(){
        this.grados %= 360.0;
        
        if(this.grados < 0){
            this.grados += 360.0;
        }  
        return this.grados;
    }

    @Override
    public String toString() {
        return "Angle{" + "grados=" + this.grados + "º}";
    }
    
    public void visualizar(){
        System.out.println("El ángulo es de: " + this.grados + "º");
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Angle other = (Angle) obj;
        return Double.doubleToLongBits(this.grados) == Double.doubleToLongBits(other.grados);
    }
    
    //Métodos de clase
    public static double toGrados(double radianes){
        return Math.toDegrees(radianes);
    }
}
