// src/main/java/org/example/patronesautomovil/util/Validador.java
package org.example.patronesautomovil.util;

public class Validador {

    public static boolean validarModelo(String modelo) {
        return modelo != null && !modelo.trim().isEmpty() && modelo.length() >= 2;
    }

    public static boolean validarColor(String color) {
        return color != null && !color.trim().isEmpty();
    }

    public static boolean validarPotencia(int potencia) {
        return potencia > 0 && potencia <= 1500;
    }

    public static boolean validarEspacio(double espacio) {
        return espacio > 0 && espacio <= 10.0;
    }

    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }

    public static boolean validarMarca(String marca) {
        return marca != null && !marca.trim().isEmpty();
    }

    public static boolean validarAño(int año) {
        int añoActual = java.time.Year.now().getValue();
        return año >= 1900 && año <= añoActual + 1;
    }
}