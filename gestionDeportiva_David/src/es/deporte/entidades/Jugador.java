package es.deporte.entidades;

public class Jugador {
	
	//Atributos
	
		public static final int MAX_GOLES=100; 
			
		public String nombre;
		private int edad;
		private int goles;
		private int anosExperiencia;
		
	//Constructores
		
		//Constructor vacio
		
		public Jugador() {
			
		}
		
		//Constructor con parametros
		
		public Jugador(String nombre, int edad, int goles, int anosExperiencia) {
		
			this.nombre=nombre;
			this.edad=edad;
			this.goles=goles;
			this.anosExperiencia=anosExperiencia;			
			
		}
		
		//Constructor con solo nombre
		
		public Jugador(String nombre) {
			
			this.nombre=nombre;
			
		}
		
		// Getters y Setters

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public int getEdad() {
			return edad;
		}

		// No permitir valores negativos en Edad
		public void setEdad(int edad) {
			if (edad>=0) {
				this.edad = edad;
			} else {
				System.out.println("La edad introducida no es válida");
			};
		}

		public int getGoles() {
			return goles;
		}

		public void setGoles(int goles) {
			this.goles = goles;
		}

		public int getAnosExperiencia() {
			return anosExperiencia;
		}

		public void setAnosExperiencia(int anosExperiencia) {
			this.anosExperiencia = anosExperiencia;
		}

		public static int getMaxGoles() {
			return MAX_GOLES;
		}
		
		
		//Métodos
		
		//PresentarJugador
		
		public void presentarJugador() {
			
			System.out.println("El jugador " + getNombre()+ " tiene " + getEdad() + " años.");
			
		}
		
		//Rendimiento
		
		public String rendimiento() {
			
			if (getGoles()>=30) {
				return "Excelente";
			} else {
				if (getGoles()>=15) {
					return "Bueno";
				} else {
					return "Regular";
				}
			}
		
		}
		
		// Incrementar goles
		
		public void incrementarGoles(int goles) {
			
			if (getGoles()<getMaxGoles()) {
				setGoles(getGoles()+goles);
			}
			
		}
		
		// Comparar goles
		
		public String compararGoles(int goles) {
			
			if (getGoles()>goles) {
				return "Más";
			} else {
				if (getGoles()<goles) {
					return "Menos";
				} else {
					return "Igual";
				}
			}
			
		}
		
		// Evaluar Desempeño
		
		public String evaluarDesempeno() {
			
			if (getEdad()<25 || getAnosExperiencia()<2) {
				return "Novato";
			} else {
				if (getEdad()>40 || getAnosExperiencia()>10){
					return "Veterano";
				} else {
					return "Experimentado";
				}
			}
		}

		//To string
		
		@Override
		public String toString() {
			return "Jugador [getNombre()=" + getNombre() + ", getEdad()=" + getEdad() + ", getGoles()=" + getGoles()
					+ ", rendimiento()=" + rendimiento() + "]";
		}

		
		
		
		
}
