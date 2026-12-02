package principal;

public class Campesino extends Personaje {
	private String herramienta;
	private int cosechaRecolectada;
	
	public Campesino(String nombre, int nivel, int puntosVida, String herramienta, int cosechaRecolectada) {
		super(nombre, nivel, puntosVida);
		this.herramienta = herramienta;
		this.cosechaRecolectada = cosechaRecolectada;
	}

	public String getHerramienta() {
		return herramienta;
	}

	public void setHerramienta(String herramienta) {
		this.herramienta = herramienta;
	}

	public int getCosechaRecolectada() {
		return cosechaRecolectada;
	}

	public void setCosechaRecolectada(int cosechaRecolectada) {
		this.cosechaRecolectada = cosechaRecolectada;
	}

	
	public String toString() {
		return super.toString() + "\nCampesino [herramienta=" + herramienta + ", cosechaRecolectada=" + cosechaRecolectada + "]";
	}
	
	

    @Override
    public void play() {
        if (herramienta.equalsIgnoreCase("Azada")) {
            cosechaRecolectada += 5;
        } else if (herramienta.equalsIgnoreCase("Hoz")) {
            cosechaRecolectada += 3;
        } else {
            cosechaRecolectada += 1;
        }
        System.out.println(getNombre() + " trabaja la tierra con " + herramienta + ". Cosecha recolectada: " + cosechaRecolectada);
    }

    public void venderCosecha() {
        int monedas = 100 * cosechaRecolectada;
        System.out.println(getNombre() + " vende su cosecha y gana " + monedas + " monedas.");
        cosechaRecolectada = 0;
    }

	
}
