package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;



public class Ordenar {

	public static void main(String[] args) {

		ArrayList <String> nombresAL = new ArrayList <String> ();
		
//	nombresAL.add("Pepe");
//		nombresAL.add("Aratz");
//		nombresAL.add("Juan");
		
//		for(String nombre : nombresAL) 
//			System.out.println(nombre);
		
//		Collections.sort(nombresAL);
//		System.out.println();
		
//		for(String nombre : nombresAL) 
//			System.out.println(nombre);

		
	ArrayList <Alumno> alumnos = new ArrayList <Alumno> ();
		
		Scanner cs = new Scanner (System.in);
		alumnos.add(new Alumno("nif1", "Alba", LocalDate.parse("2025-01-01"), true));
		alumnos.add(new Alumno("nif2", "Pedro", LocalDate.parse("2010-07-10"), false));
		alumnos.add(new Alumno("nif1", "Juan", LocalDate.parse("2021-07-10"), true));
		char opcion;
		
		
		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
		Collections.sort(alumnos);
		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
	}

}
