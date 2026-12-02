package principal;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner cs = new Scanner (System.in);
		int opcion=0;
		
		do {
			System.out.println("MENU DE EXCURSIONES");
			System.out.println("A.- Matricular");
			System.out.println("B.- Listado de alumno/s");
			System.out.println("C.- Listado de toda la información disponible de un alumno/a ");
			System.out.println("D.- Modificar los datos de un alumno");
			System.out.println("E.- Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("F.- Dar de baja a un alumno/a ");
			System.out.println("G.- Salir");
			System.out.print("¿Qué quieres hacer? ");
			
			opcion = cs.nextLine().charAt(0); 
			
		
			switch(opcion) {
			
				case 'A': 
					matricular();  
					break;
					
				case 'B': 
					listado(); 
					break;
					
				case 'C': 
					listadoEspecifico(); 
					break;
					
				case 'D': 
					modificarDatos(); 
					break;
					
				case 'E': 
					modificarCampo(); 
					break;
					
				case 'F': 
					darDeBaja(); 
					break;
					
				case 'G': 
					
					break;
					
				default: 
					System.out.println("Opción no válida.");;
					break;
			}
		}	
		 while(opcion != 'G' && opcion != 'g'); {
			
			System.out.println("Saliendo...");
			
			cs.close();	}

	}
	
	public static void matricular() {
		
	}
	
	public static void listado() {
			
		}
	
	public static void listadoEspecifico() {
		
	}
	
	public static void modificarDatos() {
		
	}
	
	public static void modificarCampo() {
		
	}
	
	public static void darDeBaja() {
		
	}
}