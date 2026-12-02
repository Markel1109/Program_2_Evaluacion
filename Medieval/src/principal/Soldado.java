package principal;

public class Soldado extends Personaje {
	private String arma;
	private int armadura;
	
	public Soldado(String nombre, int nivel, int puntosVida, String arma, int armadura) {
		super(nombre, nivel, puntosVida);
		this.arma = arma;
		this.armadura = armadura;
	}

	public String getArma() {
		return arma;
	}

	public void setArma(String arma) {
		this.arma = arma;
	}

	public int getArmadura() {
		return armadura;
	}

	public void setArmadura(int armadura) {
		this.armadura = armadura;
	}

	
	public String toString() {
		return super.toString() + "\nSoldado [arma=" + arma + ", armadura=" + armadura + "]";
	}
	
	public void play() {
		
		if (arma.equalsIgnoreCase("LANZA")) {
			System.out.println(getNombre() + " ha utilizado un ataque físico con la " + (getArma()));
			System.out.println("5 puntos de daño infligido");
		}
		
		else if (arma.equalsIgnoreCase("ESPADA LARGA")) {
			System.out.println(getNombre() + " ha utilizado un ataque físico con la " + (getArma()));
			System.out.println("6 puntos de daño infligido");
		}
		
	}
	
	@Override
	public int recibirDaño(int cantidad) {
	    int dañoReducido = cantidad - armadura;
	    if (dañoReducido < 0) {
	        dañoReducido = 0;
	    }
	    int nuevaVida = getPuntosVida() - dañoReducido;
	    if (nuevaVida < 0) {
	        nuevaVida = 0;
	    }
	    setPuntosVida(nuevaVida);

	    System.out.println(getNombre() + " bloquea con su armadura (" + armadura + ") un daño inicial de " + cantidad
	            + " -> recibe " + dañoReducido + " de daño. Vida restante: " + getPuntosVida());
	    return dañoReducido;
	}
	
	public void soloSoldado() {
		System.out.println("Este metodo lo tiene solo el soldado");
	}
	
}
