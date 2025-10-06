// src/main/java/org/example/patronesautomovil/controller/FormularioController.java
package org.example.patronesautomovil.controller;

import org.example.patronesautomovil.database.FormularioDAO;
import org.example.patronesautomovil.model.bridge.*;
import java.sql.SQLException;
import java.util.List;

/**
 * FormularioController - Orquesta el patrón Bridge
 * Gestiona la creación y persistencia de formularios de matriculación
 */
public class FormularioController {
    private FormularioDAO formularioDAO;

    public FormularioController() throws SQLException {
        this.formularioDAO = new FormularioDAO();
    }

    /**
     * Crea un formulario según el país e implementación seleccionados
     * PATRÓN BRIDGE en acción: combina abstracción (país) con implementación (HTML/JavaFX)
     *
     * @param pais País del formulario (España, Portugal, México)
     * @param tipoImplementacion Tipo de renderizado (HTML o JAVAFX)
     * @return Formulario creado
     */
    public FormularioMatriculacion crearFormulario(String pais, String tipoImplementacion) {
        // Crear la implementación según el tipo
        FormularioImpl implementacion;

        if ("HTML".equalsIgnoreCase(tipoImplementacion)) {
            implementacion = new FormHtmlImpl();
        } else {
            implementacion = new FormJavaFXImpl();
        }

        // Crear la abstracción según el país (Factory Method implícito)
        FormularioMatriculacion formulario;

        switch (pais.toUpperCase()) {
            case "ESPAÑA":
            case "ESPANA":
                formulario = new FormularioMatriculacionEspaña(implementacion);
                break;

            case "PORTUGAL":
                formulario = new FormularioMatriculacionPortugal(implementacion);
                break;

            case "MÉXICO":
            case "MEXICO":
                formulario = new FormularioMatriculacionMexico(implementacion);
                break;

            default:
                throw new IllegalArgumentException("País no soportado: " + pais);
        }

        System.out.println(String.format(
                "[Bridge] Formulario creado: %s con implementación %s",
                pais, tipoImplementacion
        ));

        return formulario;
    }

    /**
     * Guarda un formulario en la base de datos
     */
    public boolean guardarFormulario(FormularioMatriculacion formulario) throws SQLException {
        return formularioDAO.guardarFormulario(formulario);
    }

    /**
     * Obtiene todos los formularios
     */
    public List<FormularioDAO.FormularioInfo> obtenerTodosLosFormularios() throws SQLException {
        return formularioDAO.obtenerTodosLosFormularios();
    }

    /**
     * Busca formularios por cliente
     */
    public List<FormularioDAO.FormularioInfo> buscarPorCliente(String clienteId) throws SQLException {
        return formularioDAO.buscarPorCliente(clienteId);
    }

    /**
     * Busca formularios por país
     */
    public List<FormularioDAO.FormularioInfo> buscarPorPais(String pais) throws SQLException {
        return formularioDAO.buscarPorPais(pais);
    }

    /**
     * Obtiene un formulario completo por ID
     */
    public FormularioDAO.FormularioCompleto obtenerFormularioPorId(String id) throws SQLException {
        return formularioDAO.obtenerFormularioPorId(id);
    }

    /**
     * Elimina un formulario
     */
    public boolean eliminarFormulario(String id) throws SQLException {
        return formularioDAO.eliminarFormulario(id);
    }

    /**
     * Obtiene estadísticas de formularios por país
     */
    public int contarFormulariosPorPais(String pais) throws SQLException {
        return formularioDAO.contarFormulariosPorPais(pais);
    }

    /**
     * Valida un formulario antes de guardarlo
     */
    public ValidationResult validarFormulario(FormularioMatriculacion formulario) {
        ValidationResult result = new ValidationResult();

        if (formulario.getClienteId() == null || formulario.getClienteId().isEmpty()) {
            result.addError("Debe seleccionar un cliente");
        }

        if (formulario.getVehiculoId() == null || formulario.getVehiculoId().isEmpty()) {
            result.addError("Debe seleccionar un vehículo");
        }

        if (formulario.getMatriculaAnterior() == null || formulario.getMatriculaAnterior().isEmpty()) {
            result.addError("Debe ingresar la matrícula anterior");
        } else if (!formulario.controlZonaMatricula(formulario.getMatriculaAnterior())) {
            result.addError("Formato de matrícula inválido para " + formulario.obtenerPais() +
                    ". Formato esperado: " + formulario.obtenerFormatoMatricula());
        }

        if (formulario.getIdentificacionPropietario() == null ||
                formulario.getIdentificacionPropietario().isEmpty()) {
            result.addError("Debe ingresar la identificación del propietario");
        } else if (!formulario.controlZonaIdentificacion(formulario.getIdentificacionPropietario())) {
            result.addError("Formato de " + formulario.obtenerNombreIdentificacion() +
                    " inválido. Formato esperado: " + formulario.obtenerFormatoIdentificacion());
        }

        if (formulario.getTipoTramite() == null) {
            result.addError("Debe seleccionar el tipo de trámite");
        }

        if (formulario.getUsoVehiculo() == null) {
            result.addError("Debe seleccionar el uso del vehículo");
        }

        return result;
    }

    /**
     * Clase interna para resultados de validación
     */
    public static class ValidationResult {
        private List<String> errors = new java.util.ArrayList<>();

        public void addError(String error) {
            errors.add(error);
        }

        public boolean isValid() {
            return errors.isEmpty();
        }

        public List<String> getErrors() {
            return errors;
        }

        public String getErrorMessage() {
            return String.join("\n", errors);
        }
    }
}