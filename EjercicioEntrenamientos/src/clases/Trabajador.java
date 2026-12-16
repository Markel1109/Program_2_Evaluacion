package clases;

public class Trabajador extends Persona {
	
	private String usuario;
	private String contraseña;
	private Cargo cargo;
	
	public Trabajador(String dni, String nombre, String usuario, String contraseña, Cargo cargo) {
		super(dni, nombre);
		this.usuario = usuario;
		this.contraseña = contraseña;
		this.cargo = cargo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContraseña() {
		return contraseña;
	}

	public void setContraseña(String contraseña) {
		this.contraseña = contraseña;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	@Override
	public String toString() {
		return super.visualizar()+"\nTrabajador [usuario=" + usuario + ", contraseña=" + contraseña + ", cargo=" + cargo + "]";
	}
}
