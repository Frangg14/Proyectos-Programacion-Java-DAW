

/** Recordad, una clase es como un modelo o guia para crear un tipo de dato con los atributos que 
 * definen dicha clase y con metodos que nos permiten obtener/asignar valores a dichos atributos*/

public class Cliente {

	/** Atributos,
	 * son como las variables globales, que puede utilizar toda función de un fichero de una clase, pero 
	 * en este caso, solo declaramos conceptos que queremos definir de la clase, es decir, valores que 
	 * queremos conocer de Cliente. NO se inicializan en la declaración */
	public String nombre;
	private String DNI;
	private int edad;
	private String direccion;
	
	
	
	
	/**Métodos,
	 * son lo que hasta ahora conociamos como funciones, pero que ahora denominamos métodos porque forman parte
	 * de la clase.	 */
	
	/** Constructores, podemos tener cero, uno o muchos constructores. Si no declaramos ninguno, la máquina 
	 * virtual de java, inicializa los atributos con sus valores por defecto, según el tipo. esto se conoce como
	 * contructor por defeccto y es tal cual como el que tenemos a continuación de este comentario. 
	 * Si declaramos uno, la máquina virtual de java ya no se preocupa de crearnos uno, solo tendremos el declarado 
	 * por nosotros.
	 * Podemos declarar todos los que queramos, pero deben ser con número de parametros diferentes o con tipos
	 * de parametros diferentes, es decir, puedo tener un contructor de dos parametros y declarar otro de dos
	 * parameteros, pero tienen que sesr de tipos diferentes para que podamos diferenciarlos */
	
	/*Constructor por defecto */
	Cliente() {
		nombre="";
		DNI="";
		edad=18;
		direccion="";
	}
	
	/* Otros constructores */
	Cliente(String pnom){
		nombre=pnom;
		DNI="";
		edad=18;
		direccion="";
	}
	
	Cliente(String pnom, String pDni) {
		nombre=pnom;
		DNI="21357159-L";
		edad=18;
		direccion="";
	}
	
	Cliente(String pnom, String pDni, String pdir) {
		this(pnom, pDni);
		edad=18;
		direccion=pdir;
	}

	
	
	/* Setters y Getters, se trata de funciones para asignar o conocer el valor de un atributo. Los
	 * Setters asignan un valor recibido como parámetro al atributo, deberiamos comprobar que es 
	 * un valor correcto, antes de la asignación.
	 * Getters, son métodos que devuelven el valor de nuestro atributo, podemos darle un formato de salida*/

	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDNI() {
		return DNI;
	}

	public void setDNI(String dNI) {
		DNI = dNI;
	}

	/* Devuelve el valor*/
	public int getEdad() {
		return edad;
	}

	/* Al asignar edad, debe ser un valor comprendido entre 1 y 100 años, por ejemplo, lo que no puede
	 * ser es recibir un valor negativo o demasiado grande */
	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	
	/** Otros métodos que necesitaremos en algún mmomento */
	
	/* Método que añade 1  la edad del cliente */
	private void CumplirAnyos() {
		this.edad++;
	}
	
	public void Cumpleanyos() {
		this.CumplirAnyos();
	}
	
	/*Devuelve datos del cliente formateados al gusto del programador o necesarios para continuar con la programación */
	public String ToString() {
		return "Cliente "+ this.nombre + " con DNI:"+this.DNI;
	}
	
	
	
}

