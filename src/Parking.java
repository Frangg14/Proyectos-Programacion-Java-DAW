
/* Clase principal que realiza el trabajo solicitado, no hay diferencia entre la programación estructurada
 * y la POO, salvo que tocamos objetos, que son tipos de datos complejos y formados por varios atributos (variables)
 */
public class Parking {

	/*Función principal */
	public static void main(String[] args) {
		
		/* La clase es el modelo con la que construyo clientes o coches, pero 
		 * cuando creo objetos, cada objeto esta creado de la misma forma, pero cambian sus atributos, 
		 * significa que tenemos dos instancias de lamisma clase (dos objetos de la misma clase)
		 */
		Coche myCoche= new Coche ("Ford Mondeo", "8809DSF");
		Coche tuCoche=new Coche();
		
		System.out.println("Valores de mi coche");
		myCoche.ToString();
		
		System.out.println("Valores de tu coche");
		tuCoche.ToString();

		Cliente yo=new Cliente("Camilo Juan");
		Cliente tu=new Cliente("Alumno 1", "21212121-L");
		
		System.out.println("Valores de mi coche");
		yo.ToString();
		
		System.out.println("Valores de tu coche");
		tu.ToString();
		
		//yo.CumplirAnoys(); No puede ser utilizada
		int edad=yo.getEdad();
		System.out.println("Mi edad"+edad);
		yo.Cumpleanyos();
		edad=yo.getEdad();
		System.out.println("Mi edad"+edad);
		
	}

}
