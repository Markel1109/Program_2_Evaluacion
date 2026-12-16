package main;

import java.time.LocalDate;
import clases.Cliente;
import clases.Entrenamiento;

public class Gimnasio {

	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente("12345678N", "Pepe", LocalDate.parse("2026-12-16"));
		
		cliente1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("2026-12-16"), "Abdominales", 20));
		cliente1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("2026-12-16"), "Press Banca", 10));
		cliente1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("2026-12-16"), "Prensa", 10));
		
		System.out.println(cliente1);

	}

}
