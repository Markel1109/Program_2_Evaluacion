package principal;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;

import clases.Alumno;
import clases.Ciclo;

public class principalHashMap {

	public static void main(String[] args) {
		
		HashMap<String,Alumno> alumnosH= new HashMap <String,Alumno>();
		
		Alumno alumnoPrimero = new Alumno ("nif1", "Alba", LocalDate.parse("2025-01-01"), Ciclo.DAM, true);
		Alumno alumnoSegundo = new Alumno ("nif2", "Pedro", LocalDate.parse("2010-01-01"), Ciclo.DAW, false);
		
		alumnosH.put("nif1", alumnoPrimero);
		alumnosH.put("nif2", alumnoSegundo);
		
		Iterator <HashMap.Entry<String,Alumno>> itAlumnosH = alumnosH.entrySet().iterator();
		while(itAlumnosH.hasNext()) {
				
		HashMap.Entry <String,Alumno> parejaClaveValor = itAlumnosH.next();
		String nif = parejaClaveValor.getKey();
		Alumno alumno = parejaClaveValor.getValue();
		System.out.println(alumno);
		
		
		}
		
	}

}
