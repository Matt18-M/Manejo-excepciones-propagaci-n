package com.krakedev.Exepciones.Taller;

public class ValidarContacto {

    public static void validarTelefono(String telefono) throws IllegalArgumentException {

        if (telefono == null || telefono.length() != 10) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 10 dígitos");
        }
    }
}