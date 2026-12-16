package base;

import java.io.IOException;

import java.util.logging.*;
import java.util.logging.FileHandler;



public class Ejercicio3Logger {
	
    public static void main(String[] args) {
    	
    	Logger logger = Logger.getLogger(Ejercicio3Logger.class.getName());
    	logger.setUseParentHandlers(false);
    	
    	FileHandler fileHandler = null;
    	
    	try {	
    	
    	fileHandler = new FileHandler("htmls/ficheroHTMl.html",true);
    	logger.addHandler(fileHandler);
     	fileHandler.setLevel(Level.INFO);
     	fileHandler.setFormatter(new HTMLFormatter());
    	}
    	catch (IOException mensaje) {
    		System.err.println("No se pudo crear el fichero log: " + mensaje.getMessage());
    		return;
    	}
    	
    	logger.setLevel(Level.ALL);
    	
    	logger.info("Inciando programa");
        	Calculator calc = new Calculator();

        logger.info("Suma de 3 + 4");
        	double r1 = calc.add(3, 4);
        logger.info("Resultado suma " + r1);
        
        logger.info("Resta de 7 - 4");
       		double r4 = calc.sub(7, 4);
       	logger.info("Resultado resta " + r4);
       	
       	logger.info("Mulitplicacion de 5 * 2");
       		double r2 = calc.mul(5, 2);
      	logger.info("Resultado multiplicacion " + r2);
      	
      	try {
      		logger.info("División de 10 / 0");
         calc.div(10, 0);
      	}
      	catch (Exception pepe){
      		logger.severe("Error de división " + pepe.getMessage());
      	}
      	logger.info("Programa finalizado");
    }
}