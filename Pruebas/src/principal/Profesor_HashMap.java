package principal;

public class Profesor_HashMap {

		private int grado;
		private String nombre;
		
		public int getGrado() {
			return grado;
		}

		public void setGrado(int grado) {
			this.grado = grado;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public Profesor_HashMap(int grado, String nombre) {
			super();
			this.grado = grado;
			this.nombre = nombre;
		}

		@Override
		public String toString() {
			return "Profesor_HashMap [grado=" + grado + ", nombre=" + nombre + "]";
		}
}
