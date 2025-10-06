// src/main/java/org/example/patronesautomovil/model/bridge/FormularioMatriculacion.java
package org.example.patronesautomovil.model.bridge;

import java.time.LocalDate;
import java.util.UUID;

/**
 * FormularioMatriculacion - Clase abstracta (ABSTRACCIÓN del patrón Bridge)
 * Mantiene una referencia a FormularioImpl (IMPLEMENTACIÓN)
 *
 * PATRÓN BRIDGE: Separa la abstracción (qué país) de la implementación (cómo se renderiza)
 */
public abstract class FormularioMatriculacion {
    protected String id;
    protected String clienteId;
    protected String vehiculoId;
    protected String matriculaAnterior;
    protected String identificacionPropietario;
    protected TipoTramite tipoTramite;
    protected UsoVehiculo usoVehiculo;
    protected LocalDate fechaSolicitud;

    // BRIDGE: Referencia a la implementación
    protected FormularioImpl implementacion;

    // Datos adicionales para el documento
    protected String clienteNombre;
    protected String vehiculoInfo;

    public FormularioMatriculacion(FormularioImpl implementacion) {
        this.id = UUID.randomUUID().toString();
        this.implementacion = implementacion;
        this.fechaSolicitud = LocalDate.now();
    }

    /**
     * Visualiza el formulario usando la implementación
     */
    public void visualiza() {
        if (implementacion instanceof FormHtmlImpl htmlImpl) {
            htmlImpl.agregarTitulo(
                    "SOLICITUD DE MATRICULACIÓN",
                    obtenerPais()
            );
        }

        implementacion.dibujaTexto("País: " + obtenerPais());
        implementacion.dibujaTexto("Número de matrícula anterior:");
        implementacion.dibujaTexto("Formato: " + obtenerFormatoMatricula());
    }

    /**
     * Administra las zonas de entrada del formulario
     */
    public boolean administraZona(String matricula, String identificacion) {
        this.matriculaAnterior = matricula;
        this.identificacionPropietario = identificacion;

        boolean matriculaValida = controlZonaMatricula(matricula);
        boolean identificacionValida = controlZonaIdentificacion(identificacion);

        return matriculaValida && identificacionValida;
    }

    /**
     * Genera el documento completo
     */
    public String generaDocumento() {
        if (implementacion instanceof FormHtmlImpl htmlImpl) {
            htmlImpl.agregarInfoBox(construirContenidoDocumento());
            implementacion.muestraFormularioCompleto("");
            return implementacion.obtenerContenidoGenerado();
        } else if (implementacion instanceof FormJavaFXImpl) {
            // Para JavaFX, construir el contenido de forma diferente
            StringBuilder doc = new StringBuilder();
            doc.append("=== FORMULARIO JAVAFX INTERACTIVO ===\n\n");
            doc.append(construirContenidoDocumentoTexto()); // Versión en texto plano
            return doc.toString();
        } else {
            implementacion.dibujaTexto("=== DOCUMENTO DE MATRICULACIÓN ===");
            implementacion.dibujaTexto(construirContenidoDocumentoTexto());
            implementacion.muestraFormularioCompleto("");
            return implementacion.obtenerContenidoGenerado();
        }
    }
    private String construirContenidoDocumentoTexto() {
        StringBuilder doc = new StringBuilder();
        doc.append("SOLICITUD DE MATRICULACIÓN\n\n");
        doc.append("País: ").append(obtenerPais()).append("\n");
        doc.append("Tipo de trámite: ").append(tipoTramite.getDescripcion()).append("\n");
        doc.append("Uso del vehículo: ").append(usoVehiculo.getDescripcion()).append("\n");
        doc.append("Fecha de solicitud: ").append(fechaSolicitud).append("\n\n");

        doc.append("Datos del propietario:\n");
        doc.append("Nombre: ").append(clienteNombre != null ? clienteNombre : "N/A").append("\n");
        doc.append(obtenerNombreIdentificacion()).append(": ").append(identificacionPropietario).append("\n\n");

        doc.append("Datos del vehículo:\n");
        doc.append(vehiculoInfo != null ? vehiculoInfo : "N/A").append("\n");
        doc.append("Matrícula anterior: ").append(matriculaAnterior).append("\n");

        return doc.toString();
    }

    private String construirContenidoDocumento() {
        StringBuilder doc = new StringBuilder();
        doc.append("<strong>SOLICITUD DE MATRICULACIÓN</strong><br><br>");
        doc.append("<strong>País:</strong> ").append(obtenerPais()).append("<br>");
        doc.append("<strong>Tipo de trámite:</strong> ").append(tipoTramite.getDescripcion()).append("<br>");
        doc.append("<strong>Uso del vehículo:</strong> ").append(usoVehiculo.getDescripcion()).append("<br>");
        doc.append("<strong>Fecha de solicitud:</strong> ").append(fechaSolicitud).append("<br><br>");

        doc.append("<strong>Datos del propietario:</strong><br>");
        doc.append("Nombre: ").append(clienteNombre != null ? clienteNombre : "N/A").append("<br>");
        doc.append(obtenerNombreIdentificacion()).append(": ").append(identificacionPropietario).append("<br><br>");

        doc.append("<strong>Datos del vehículo:</strong><br>");
        doc.append(vehiculoInfo != null ? vehiculoInfo : "N/A").append("<br>");
        doc.append("<strong>Matrícula anterior:</strong> ").append(matriculaAnterior).append("<br>");

        return doc.toString();
    }

    // MÉTODOS ABSTRACTOS - Varían por país (Hook Methods)
    public abstract boolean controlZonaMatricula(String matricula);
    public abstract boolean controlZonaIdentificacion(String identificacion);
    public abstract String obtenerPais();
    public abstract String obtenerFormatoMatricula();
    public abstract String obtenerFormatoIdentificacion();
    public abstract String obtenerNombreIdentificacion(); // "DNI", "NIF", "RFC"

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public String getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(String vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getMatriculaAnterior() { return matriculaAnterior; }
    public void setMatriculaAnterior(String matriculaAnterior) {
        this.matriculaAnterior = matriculaAnterior;
    }

    public String getIdentificacionPropietario() { return identificacionPropietario; }
    public void setIdentificacionPropietario(String identificacionPropietario) {
        this.identificacionPropietario = identificacionPropietario;
    }

    public TipoTramite getTipoTramite() { return tipoTramite; }
    public void setTipoTramite(TipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    public UsoVehiculo getUsoVehiculo() { return usoVehiculo; }
    public void setUsoVehiculo(UsoVehiculo usoVehiculo) {
        this.usoVehiculo = usoVehiculo;
    }

    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public FormularioImpl getImplementacion() { return implementacion; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public String getVehiculoInfo() { return vehiculoInfo; }
    public void setVehiculoInfo(String vehiculoInfo) {
        this.vehiculoInfo = vehiculoInfo;
    }

    @Override
    public String toString() {
        return String.format("Formulario %s - %s | %s | %s",
                obtenerPais(), tipoTramite, clienteNombre, fechaSolicitud);
    }
}