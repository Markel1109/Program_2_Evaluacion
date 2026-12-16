package clases;

import java.time.LocalDate;
import java.util.HashMap;



public class Cliente extends Persona {
	
	private LocalDate fechaAlta;
	private HashMap<String,Entrenamiento> entClienteH;
	private int contador;
	
	public Cliente(String dni, String nombre, LocalDate fechaAlta){
		super(dni, nombre);
		this.fechaAlta = fechaAlta;
		this.entClienteH = new HashMap<String, Entrenamiento>();
		this.contador = 0;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public HashMap<String, Entrenamiento> getEntClienteH() {
		return entClienteH;
	}

	public void setEntClienteH(HashMap<String, Entrenamiento> entClienteH) {
		this.entClienteH = entClienteH;
	}

	@Override
	public String toString() {
		return super.visualizar()+"\nCliente: "
				+ "\nFecha de Alta = " + fechaAlta
				+ "\nEntrenamientos = " + entClienteH;
	}
	
	public void agregarEntrenamiento(Entrenamiento entrenamiento) {
		
		entClienteH.put("\nWOD-"+(100+contador) , entrenamiento);
		contador++;
	}
	
}
