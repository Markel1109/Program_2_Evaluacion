package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;
import java.util.Scanner;

import clases.Alumno;
import clases.Ciclo;

public class Principal {

	public static void main(String[] args) {
		
		ArrayList <Alumno> alumnos = new ArrayList <Alumno> ();
		
		Scanner cs = new Scanner (System.in);
		alumnos.add(new Alumno("nif1", "Alba", LocalDate.parse("2025-01-01"), Ciclo.DAM, true));
		alumnos.add(new Alumno("nif2", "Pedro", LocalDate.parse("2010-01-01"), Ciclo.DAW, false));
		alumnos.add(new Alumno("nif1", "Juan", LocalDate.parse("2021-07-10"), Ciclo.DAW, true));
		char opcion;
		
		
		
		
		do {
			System.out.println("- ALUMNADO -");
			System.out.println("A.- Matricular");
			System.out.println("B.- Listado de alumno/s");
			System.out.println("C.- Listado de toda la información disponible de un alumno/a ");
			System.out.println("D.- Modificar los datos de un alumno");
			System.out.println("E.- Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("F.- Dar de baja a un alumno/a ");
			System.out.println("G.- Salir");
			System.out.print("¿Qué quieres hacer? ");
			
			opcion = cs.nextLine().toUpperCase().charAt(0); 
			
			
		
			switch(opcion) {
			
				case 'A': 
					matricular();  
					break;
					
				case 'B': 
					listado(alumnos); 
					break;
					
				case 'C': 
					listadoEspecifico(alumnos, cs); 
					break;
					
				case 'D': 
					modificarDatos(alumnos, cs); 
					break;
					
				case 'E': 
					modificarCampo(alumnos, cs); 
					break;
					
				case 'F': 
					darDeBaja(alumnos, cs); 
					break;
					
				case 'G': 
					
					break;
					
				default: 
					System.out.println("Opción no válida.");;
					break;
			}
		}	
		 while(opcion != 'G'); {
			
			System.out.println("Saliendo...");
			
			cs.close();	}

	}
	
	public static void matricular() {
		
	}
	
	public static void listado(ArrayList <Alumno> alumnos) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
			
		}
		}
	
	public static void listadoEspecifico(ArrayList <Alumno> alumnos, Scanner cs) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;
		
		ListIterator <Alumno> itAlumno = alumnos.listIterator();
		
		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();
			
			if(alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado = true;
				itAlumno.toString();
	}
	
		}	
		
		if (encontrado == false) {
			System.out.println("ERROR: no existe ningún alumno con ese NIF");
			return;
		}
	}
	
	public static void modificarDatos(ArrayList <Alumno> alumnos, Scanner cs) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;
		
		ListIterator<Alumno> itAlumno = alumnos.listIterator();
		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();
			
			if(alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado = true;
				
				System.out.println("Introduce el nuevo NIF (Enter para mantenerlo): " );
		        String nuevoNif = cs.nextLine();
		        if(!nuevoNif.equalsIgnoreCase("")) {
		        	alumno.setNif(nuevoNif);
		        }
		        
		        System.out.println("Introduce el nuevo Nombre (Enter para mantenerlo): " );
		        String nuevoNombre = cs.nextLine();
		        if(!nuevoNombre.equalsIgnoreCase("")) {
		        	alumno.setNombre(nuevoNombre);
		        }
		        
		        System.out.println("Introduce la nueva Fecha (AAAA-MM-DD)(Enter para mantenerla): " );
				LocalDate nuevaFecha = LocalDate.parse(cs.nextLine());
				if(nuevaFecha != null) {
		        	alumno.setFecha_nac(nuevaFecha);
		        }
		        
		        System.out.println("Introduce si es repetidor (Enter para mantenerlo): " );
		        String nuevoRepetidor = cs.nextLine();
		        if(!nuevoRepetidor.equalsIgnoreCase("") && nuevoRepetidor.equalsIgnoreCase("si")) {
		        	alumno.setRepetidor(true);
		        }
		        else {
		        	alumno.setRepetidor(false);
		        }
		            
		        }
					
			}
		
		
		if (encontrado == false) {
			System.out.println("ERROR: no existe ningún alumno con ese NIF");
			return;
		}
	}
	
	public static void modificarCampo(ArrayList <Alumno> alumnos, Scanner cs) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		
		System.out.println("Introduce la edad del alumno: ");
		int edad = Integer.parseInt(cs.nextLine());
		boolean encontrado = false;
		
		ListIterator <Alumno> itAlumno = alumnos.listIterator();
		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();
		
			if ((LocalDate.now().getYear()-alumno.getFecha_nac().getYear()) == edad) {
				
				encontrado = true;
				boolean repetidor = alumno.isRepetidor();
				alumno.setRepetidor(!repetidor);
			}
	}
		
		if (encontrado == false) {
			System.out.println("ERROR: no existe ningún alumno con ese NIF");
			return;
		}
		
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
			
		}
	}
	public static void darDeBaja(ArrayList <Alumno> alumnos, Scanner cs) {
		
		if(alumnos.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;
		
		ListIterator <Alumno> itAlumno = alumnos.listIterator();
		while(itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();
			
			if(alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado = true;
				itAlumno.remove();
						
			}
		}
		
		if (encontrado == false) {
			System.out.println("ERROR: no existe ningún alumno con ese NIF");
			return;
		}
		
		for(Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
			
		}
	}
}