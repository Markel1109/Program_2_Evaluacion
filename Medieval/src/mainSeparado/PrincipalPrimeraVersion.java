package mainSeparado;

import principal.Campesino;
import principal.EnumAtaque;
import principal.Mago;
import principal.Soldado;

public class PrincipalPrimeraVersion {

	public static void main(String[] args) {
		
		Campesino campesino = new Campesino("Mateo", 2, 70, "Azada", 0);
        Mago mago = new Mago("Eldrin", 8, 90, 11, EnumAtaque.FUEGO);
        Soldado soldado = new Soldado("Ragnar", 6, 120, "Espada larga", 8);

        System.out.println("--- PRUEBA CAMPESINO ---");
	        campesino.presentarse();
	        campesino.play();
	        campesino.play();
	        campesino.venderCosecha();
	        campesino.recibirDaño(20);

        System.out.println("\n--- PRUEBA MAGO ---");
	        mago.presentarse();
	        mago.play();
	        mago.play();
	        mago.meditar(5);
	        mago.recibirDaño(20);

        System.out.println("\n--- PRUEBA SOLDADO ---");
	        soldado.presentarse();
	        soldado.play();
	        soldado.recibirDaño(20);
    }

	

}
