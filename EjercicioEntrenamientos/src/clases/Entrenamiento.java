package clases;

import java.time.LocalDate;

public class Entrenamiento {
	
	private LocalDate fecha;
	private String nomEjer;
	private int numReps;
	
	public Entrenamiento(LocalDate fecha, String nomEjer, int numReps) {
		super();
		this.fecha = fecha;
		this.nomEjer = nomEjer;
		this.numReps = numReps;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getNomEjer() {
		return nomEjer;
	}

	public void setNomEjer(String nomEjer) {
		this.nomEjer = nomEjer;
	}

	public int getNumReps() {
		return numReps;
	}

	public void setNumReps(int numReps) {
		this.numReps = numReps;
	}

	@Override
	public String toString() {
		return "Entrenamiento [fecha=" + fecha + ", nomEjer=" + nomEjer + ", numReps=" + numReps + "]";
	}
	
}
