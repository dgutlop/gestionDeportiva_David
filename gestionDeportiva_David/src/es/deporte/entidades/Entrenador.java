package es.deporte.entidades;

public class Entrenador {
	
	//Atributos
	
	private String nombre;
	private String equipo;
	private int anosExperiencia;
	
	//Constructores
	
		//Constructor vacio
	public Entrenador() {
		
	}
		//Constructor con parametros
	public Entrenador(String nombre, String equipo, int anosExperiencia) {
		
		this.nombre=nombre;
		this.equipo=equipo;
		this.anosExperiencia=anosExperiencia;
	
	//Getters y Setters	
		
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	public int getAnosExperiencia() {
		return anosExperiencia;
	}
	public void setAnosExperiencia(int anosExperiencia) {
		this.anosExperiencia = anosExperiencia;
	}
	
	//Metodos
	
		//Mostrar perfil
	
	public String mostrarPerfil() {
		
		return "Entrenador de " + getEquipo() + " con " + getAnosExperiencia() + " años de experiencia.";
	}
	
		//Aumentar Experiencia
	
	public void aumentarExperiencia(int anosExperiencia) {
		
		if (getAnosExperiencia()>0) {
			setAnosExperiencia(getAnosExperiencia()+anosExperiencia);
		} else {
			System.out.println("El valor no es correcto");
		}
		
	}
	
		//Comparar experiencia
	
	public boolean experienciaMayorQue (int valor) {
		
		return getAnosExperiencia()> valor;
				
	}
	
		//Nombre coincide
	
	public boolean nombreCoincide(String nombre) {
		
		return getNombre().equals(nombre);
		
		//To String
		
	}
	@Override
	public String toString() {
		return "Entrenador [nombre=" + nombre + ", equipo=" + equipo + ", anosExperiencia=" + anosExperiencia + "]";
	}
	
	
}
