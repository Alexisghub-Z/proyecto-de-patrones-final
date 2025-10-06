// src/main/java/org/example/patronesautomovil/model/bridge/FormularioMatriculacionMexico.java
package org.example.patronesautomovil.model.bridge;

/**
 * FormularioMatriculacionMexico - Implementación concreta para México
 * Validaciones específicas del sistema mexicano
 */
public class FormularioMatriculacionMexico extends FormularioMatriculacion {

    public FormularioMatriculacionMexico(FormularioImpl implementacion) {
        super(implementacion);
    }

    @Override
    public boolean controlZonaMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return false;
        }

        matricula = matricula.trim().toUpperCase();

        // Formato mexicano moderno: ABC-12-34 o ABC-123-A
        // 3 letras + guion + 2-3 dígitos + guion + 1-2 caracteres alfanuméricos
        return matricula.matches("[A-Z]{3}-\\d{2,3}-[A-Z0-9]{1,2}");
    }

    @Override
    public boolean controlZonaIdentificacion(String rfc) {
        if (rfc == null || rfc.trim().isEmpty()) {
            return false;
        }

        rfc = rfc.trim().toUpperCase();

        // RFC mexicano: AAAA123456XXX (13 caracteres)
        // 4 letras + 6 dígitos (fecha nacimiento YYMMDD) + 3 caracteres alfanuméricos
        if (!rfc.matches("[A-Z]{4}\\d{6}[A-Z0-9]{3}")) {
            return false;
        }

        // Validación adicional: verificar que la fecha sea válida
        String fecha = rfc.substring(4, 10);
        return validarFechaRFC(fecha);
    }

    private boolean validarFechaRFC(String fecha) {
        try {
            int año = Integer.parseInt(fecha.substring(0, 2));
            int mes = Integer.parseInt(fecha.substring(2, 4));
            int dia = Integer.parseInt(fecha.substring(4, 6));

            // Validar mes (1-12)
            if (mes < 1 || mes > 12) return false;

            // Validar día según el mes
            if (dia < 1 || dia > 31) return false;
            if ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30) return false;
            if (mes == 2 && dia > 29) return false;

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String obtenerPais() {
        return "México";
    }

    @Override
    public String obtenerFormatoMatricula() {
        return "ABC-123-A (3 letras + 3 dígitos + 1 letra)";
    }

    @Override
    public String obtenerFormatoIdentificacion() {
        return "AAAA123456XXX (13 caracteres)";
    }

    @Override
    public String obtenerNombreIdentificacion() {
        return "RFC";
    }
}