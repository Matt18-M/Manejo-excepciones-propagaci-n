package com.krakedev.Exepciones.Taller;

import java.io.FileWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuardarContacto {
	
	private static final Logger log = LogManager.getLogger(GuardarContacto.class);

	public static void main(String[] args) {
		
		try {
			FileWriter escritor = new FileWriter("contactos.txt", true);
			
			escritor.write("Roberto\n");
			escritor.write("Molina\n");
			escritor.write("1234567890\n");
			escritor.write("-------------------------\n");
			
			escritor.close();
			
			log.info("Contacto guardado con éxito");
			
		} catch (IOException e) {
			log.error("Ocurrió un error al guardar el contacto", e);
		}
	}
}