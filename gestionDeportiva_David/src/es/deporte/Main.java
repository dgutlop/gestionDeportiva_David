package es.deporte;

import es.deporte.entidades.Entrenador;
import es.deporte.entidades.Jugador;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//Mostrar mensaje de inicio del programa
		
		System.out.println("Bienvenido al programa de Gestion Deportiva David");	

	//Crear dos jugadores
		
		Jugador j1= new Jugador("David", 33, 15, 2);
		Jugador j2= new Jugador("Pepe", 28, 17, 8);
		
	// Mostrar toString
		
		System.out.println(j1.toString());
		System.out.println(j2.toString());
		
	// Mostrar rendimiento
		
		System.out.println(j1.rendimiento());
		System.out.println(j2.rendimiento());
		
	// Mostrar Comparar goles
		
		System.out.println(j1.compararGoles(45));
		System.out.println(j2.compararGoles(12));
		
	//Mostrar evaluar desempeño
		
		System.out.println(j1.evaluarDesempeno());
		System.out.println(j2.evaluarDesempeno());
	
	//Modificar edad con Setter
		
		//Mostrar evaluar desempeño
		
				System.out.println(j1.evaluarDesempeno());
				System.out.println(j2.evaluarDesempeno());
	
	//Crear un entrenador
				
		Entrenador e1 = new Entrenador("Juan", "Valencia", 18);
		
	// Mostrar 	perfil
		
		System.out.println(e1.mostrarPerfil());
		
	// Aumentar experiencia
		
		e1.aumentarExperiencia(7);

		System.out.println(e1.mostrarPerfil());
		
	// Comparar experiencia
		
		System.out.println(e1.experienciaMayorQue(33));
		
	// Verificar nombre
		
		System.out.println(e1.nombreCoincide("Juan"));
	
		
		// Usar metodos estadisticos PDTE
		
		
		
			// Promedio
		System.out.println();
	
	}
	
	
	
	


}
