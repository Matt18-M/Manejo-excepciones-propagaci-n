package com.krakedev.Exepciones.Taller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Test {

    private static final Logger log = LogManager.getLogger(Test.class);

    public static void main(String[] args) {

        String telefono = "0981234567"; 
        //String telefono = "123";    error provocado

        try {
            ValidarContacto.validarTelefono(telefono);

            GuardarContacto.main(null);

            LeerContacto.leer();

            log.info("Proceso completado con éxito");

        } catch (IllegalArgumentException e) {
            log.error("Error: teléfono inválido → " + e.getMessage());
        }
    }
}