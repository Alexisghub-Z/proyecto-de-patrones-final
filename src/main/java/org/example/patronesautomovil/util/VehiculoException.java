// src/main/java/org/example/patronesautomovil/util/VehiculoException.java
package org.example.patronesautomovil.util;

public class VehiculoException extends Exception {

    public VehiculoException(String mensaje) {
        super(mensaje);
    }

    public VehiculoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}