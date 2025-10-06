// src/main/java/org/example/patronesautomovil/model/bridge/FormularioMatriculacionEspaña.java
package org.example.patronesautomovil.model.bridge;

/**
 * FormularioMatriculacionEspaña - Implementación concreta para España
 * Validaciones específicas del sistema español
 */
public class FormularioMatriculacionEspaña extends FormularioMatriculacion {

    public FormularioMatriculacionEspaña(FormularioImpl implementacion) {
        super(implementacion);
    }

    @Override
    public boolean controlZonaMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return false;
        }

        matricula = matricula.trim().toUpperCase();

        // Formato español moderno: 1234-ABC (desde 2000)
        // 4 dígitos + guion + 3 letras
        boolean formatoModerno = matricula.matches("\\d{4}-[A-Z]{3}");

        // Formato español antiguo: M-1234-AA
        // 1-2 letras + guion + 4 dígitos + guion + 2 letras
        boolean formatoAntiguo = matricula.matches("[A-Z]{1,2}-\\d{4}-[A-Z]{2}");

        return formatoModerno || formatoAntiguo;
    }

    @Override
    public boolean controlZonaIdentificacion(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            return false;
        }

        dni = dni.trim().toUpperCase();

        // DNI español: 12345678-X
        // 8 dígitos + guion + 1 letra
        if (!dni.matches("\\d{8}-[A-Z]")) {
            return false;
        }

        // Validación adicional: la letra debe ser correcta según el algoritmo
        String numeros = dni.substring(0, 8);
        char letraProporcionada = dni.charAt(9);

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        int numero = Integer.parseInt(numeros);
        char letraCalculada = letras.charAt(numero % 23);

        return letraProporcionada == letraCalculada;
    }

    @Override
    public String obtenerPais() {
        return "España";
    }

    @Override
    public String obtenerFormatoMatricula() {
        return "1234-ABC (moderno) o M-1234-AA (antiguo)";
    }

    @Override
    public String obtenerFormatoIdentificacion() {
        return "12345678-X (8 dígitos + letra)";
    }

    @Override
    public String obtenerNombreIdentificacion() {
        return "DNI";
    }
}