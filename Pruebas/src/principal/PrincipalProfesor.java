package principal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PrincipalProfesor {

	public static void main(String[] args) {
		
		HashMap<String,Profesor_HashMap> profesoresH = new HashMap<>();
		Profesor_HashMap profePrimero = new Profesor_HashMap(1,"nombre1");
		Profesor_HashMap profeSegundo = new Profesor_HashMap(0,"nombre2");
		Profesor_HashMap profeTercero = new Profesor_HashMap(2,null);
		Profesor_HashMap profeCuarto = null;
		
		profesoresH.put("nombre1", profePrimero);
		profesoresH.put("nombre2", profeSegundo);
		profesoresH.put("nombre3", profeTercero);
		profesoresH.put("nombre4", profeCuarto);
		
//		System.out.println(profesoresH.isEmpty());
//		System.out.println(profesoresH.size());
		
		Iterator <Map.Entry<String, Profesor_HashMap>> itProfesoresH = profesoresH.entrySet().iterator();
		while(itProfesoresH.hasNext()) {
			Map.Entry<String, Profesor_HashMap> nombreProfesor = itProfesoresH.next();
			String nombre = nombreProfesor.getKey();
			Profesor_HashMap profesor = nombreProfesor.getValue();
			if (profesor !=null)
			profesor.setGrado(profesor.getGrado()+100);
			System.out.println(profesor+"\n********");
		}

	}

}
