// src/main/java/org/example/patronesautomovil/model/bridge/FormularioMatriculacionPortugal.java
package org.example.patronesautomovil.model.bridge;

/**
 * FormularioMatriculacionPortugal - Implementación concreta para Portugal
 * Validaciones específicas del sistema portugués
 */
public class FormularioMatriculacionPortugal extends FormularioMatriculacion {

    public FormularioMatriculacionPortugal(FormularioImpl implementacion) {
        super(implementacion);
    }

    @Override
    public boolean controlZonaMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return false;
        }

        matricula = matricula.trim().toUpperCase();

        // Formato portugués: AA-12-34
        // 2 letras + guion + 2 dígitos + guion + 2 dígitos
        return matricula.matches("[A-Z]{2}-\\d{2}-\\d{2}");
    }

    @Override
    public boolean controlZonaIdentificacion(String nif) {
        if (nif == null || nif.trim().isEmpty()) {
            return false;
        }

        nif = nif.trim();

        // NIF portugués: 9 dígitos
        if (!nif.matches("\\d{9}")) {
            return false;
        }

        // Validación adicional del NIF portugués
        return validarNIFPortugues(nif);
    }

    private boolean validarNIFPortugues(String nif) {
        try {
            int[] numeros = new int[9];
            for (int i = 0; i < 9; i++) {
                numeros[i] = Integer.parseInt(String.valueOf(nif.charAt(i)));
            }

            // Algoritmo de validación del NIF portugués
            int suma = 0;
            for (int i = 0; i < 8; i++) {
                suma += numeros[i] * (9 - i);
            }

            int resto = suma % 11;
            int digitoControl = (resto < 2) ? 0 : 11 - resto;

            return digitoControl == numeros[8];
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String obtenerPais() {
        return "Portugal";
    }

    @Override
    public String obtenerFormatoMatricula() {
        return "AA-12-34 (2 letras + 4 dígitos)";
    }

    @Override
    public String obtenerFormatoIdentificacion() {
        return "123456789 (9 dígitos)";
    }

    @Override
    public String obtenerNombreIdentificacion() {
        return "NIF";
    }
}