package mainSeparado;

import principal.EnumAtaque;
import principal.Personaje;

import java.util.ArrayList;

import principal.Campesino;
import principal.Soldado;
import principal.Mago;

public class ReinoMedieval {

	public static void main(String[] args) {
		
		
		Personaje [] personaje = new Personaje [3];
	
		
	//	ReinoMedieval.rellenarPersonaje(personaje);
	//	ReinoMedieval.mostrarSoldado(personaje);
		
	//	System.out.println("Numero de personajes creados: " + Personaje.getNumeroPersonajes());
		
		ArrayList <Personaje> personajeAL = new ArrayList <Personaje>();
		
		for (int i=0; i<4 ; i++) {
			
			personajeAL.add(new Campesino ("Campesino" + i, 1 +i, 60+i*4, "Azada", 3+i));
			
		}
		
		//for (int i=0 ; i<personajeAL.size() ; i++) {
			
//			personajeAL.get(i).presentarse();
			
//		}
		
		personajeAL.remove(1);
		
		
		for (int i=0 ; i<personajeAL.size() ; i++) {
			
			if(personajeAL.get(i) != null);
				personajeAL.get(i).presentarse();
		}
		
	}

	public static void rellenarPersonaje(Personaje [] personaje) {
		
		
		personaje [0] = new Mago("Pedro", 2, 75, 7, EnumAtaque.FUEGO);		
		personaje [1] = new Soldado("Juan", 3, 100, "Lanza", 50);
		personaje [2] = new Campesino("Pepe", 1, 60, "Azada", 3);
		
	}
	
	public static void mostrarSoldado(Personaje [] personaje) {
		
		for (int i=0; i<personaje.length ; i++) {
			if(personaje[i] != null && personaje[i] instanceof Soldado) {
				personaje[i].presentarse();		
				personaje[i].play();
				
																		}
		}
		
	}
	
	
	
}
