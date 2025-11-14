
/** Recordad, una clase es como un modelo o guía para crear un tipo de dato con los atributos que 
 * definen dicha clase y con métodos que nos permiten obtener/asignar valores a dichos atributos.
 * Son lo que hasrta ahora llamabamos variables globales y funciones.*/

public class Coche {

	/** Atributos,
	 * son como las variables globales, que puede utilizar toda función de un fichero de una clase, pero 
	 * en este caso, solo declaramos conceptos que queremos definir de la clase, es decir, valores que 
	 * queremos conocer de Coche. NO se inicializan en la declaración */
	public String modelo;
	private String matricula;
	public int edad;
	public int puertas;
	private int cilindrada;
	
	
	/**Métodos,
	 * son lo que hasta ahora conociamos como funciones, pero que ahora denominamos métodos porque forman parte
	 * de la clase.	 */
	
	/** Constructores, podemos tener cero, uno o muchos constructores. Si no declaramos ninguno, la máquina 
	 * virtual de java, inicializa los atributos con sus valores por defecto, según el tipo. esto se conoce como
	 * contructor por defeccto y es tal cual como el que tenemos a continuación de este comentario. 
	 * Si declaramos uno, la máquina virtual de java ya no se preocupa de crearnos uno, solo tendremos el declarado 
	 * por nosotros.
	 * Podemos declarar todos los que queramos, pero deben ser con número de parámetros diferentes o con tipos
	 * de parámetros diferentes, es decir, puedo tener un contructor de dos parametros y declarar otro de dos
	 * parameteros, pero tienen que sesr de tipos diferentes para que podamos diferenciarlos */
	Coche() {
		modelo="";
		matricula="";
		edad=0;
		puertas=4;
		cilindrada=0;
	}
	
	Coche (String pmod, String pmat) {
		modelo=pmod;
		matricula=pmat;
		edad=0;
		puertas=4;
		cilindrada=0;
	}
	
	
	/* Contructor no permitido. Se repite un constructor declara anteriormente con 2 parámetros String. ERROR
	Coche (String pmat, String pmod) {
		modelo=pmod;
		matricula=pmat;
		edad=0;
		puertas=4;
		cilindrada=0;
	}*/
	
	
	
	/* Setters y Getters, se trata de funciones para asignar o conocer el valor de un atributo. Los
	 * Setters asignan un valor recibido como parámetro al atributo, deberiamos comprobar que es 
	 * un valor correcto, antes de la asignación.
	 * Getters, son métodos que devuelven el valor de nuestro atributo, podemos darle un formato de salida.
	 * 
	 * Los nombres se han estandarizado, pero no son obligatorios, podemo darles el nombre que queramos en
	 * lugar de set y get. por ejemplo. AsignarMatricula(String)*/
	
	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getPuertas() {
		return puertas;
	}

	public void setPuertas(int puertas) {
		this.puertas = puertas;
	}

	public int getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(int cilindrada) {
		this.cilindrada = cilindrada;
	}
	
	
	
	/** Otros métodos que necesitaremos en algún mmomento */
	
	/* Método que añade 1  la edad del cliente */
	private void CumplirAnyos() {
		this.edad++;
	}
	
	/*Devuelve datos del cliente formateados al gusto del programador o necesarios para continuar con la programación */
	public String ToString() {
		return "Coche de modelo "+ this.modelo + " con matricula:"+this.matricula;
	}
	
	
	
}
