package clases;

import java.time.LocalDate;

public class Alumno implements Comparable <Alumno> {
	private String nif;
	private String nombre;
	private LocalDate fecha_nac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumno(String nif, String nombre, LocalDate fecha_nac, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fecha_nac = fecha_nac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFecha_nac() {
		return fecha_nac;
	}

	public void setFecha_nac(LocalDate fecha_nac) {
		this.fecha_nac = fecha_nac;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fecha_nac=" + fecha_nac + ", ciclo=" + ciclo
				+ ", repetidor=" + repetidor + "]";
	}

	@Override
	public int compareTo(Alumno otro) {
		
//		return this.nombre.compareToIgnoreCase(otro.nombre);
		return otro.getFecha_nac().getYear() - this.getFecha_nac().getYear();
//		if(otro.getCiclo() == this.getCiclo()) 
//			return this.nombre.compareToIgnoreCase(otro.nombre);
		
		
	}
	
	
}
