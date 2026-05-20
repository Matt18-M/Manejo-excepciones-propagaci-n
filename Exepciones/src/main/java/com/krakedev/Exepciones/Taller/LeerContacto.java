package com.krakedev.Exepciones.Taller;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeerContacto {

	private static final Logger log = LogManager.getLogger(LeerContacto.class);

	public static void leer() {
		BufferedReader buffer = null;

		try {
			
			//FileReader lector = new FileReader("fantasma.txt"); error provocado
			FileReader lector = new FileReader("contactos.txt");
			buffer = new BufferedReader(lector);

			String linea;
			while ((linea = buffer.readLine()) != null) {
				System.out.println(linea);
			}

			log.info("Archivo leído correctamente");

		} catch (FileNotFoundException e) {
			log.error("El archivo no fue encontrado", e);

		} catch (IOException e) {
			log.error("Error al leer el archivo", e);

		} finally {
			try {
				if (buffer != null) {
					buffer.close();
				}
			} catch (IOException e) {
				log.error("Error al cerrar el lector", e);
			}
		}
	}
}