package es.deporte.herramientas;

public class Estadisticas {
	
	public static double promedio(int a, int b) {
		
		return ((a+b)/2);
	}
	
	public static double diferencia(int a, int b) {
		
		return (a-b);
	}
	
	public static boolean esMayor(int a, int b) {
		
		return a>b;
		
	}
	
	public static boolean estaEnRango(int valor, int min, int max) {
		
	return (max>valor && min<valor);
	
	}
	
	public static boolean esMultiplicador(int valor){
		
		return valor%10==0;  
		
	}
	
	
	
	
	
	

}
