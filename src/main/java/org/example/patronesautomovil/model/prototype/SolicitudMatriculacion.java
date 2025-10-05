package org.example.patronesautomovil.model.prototype;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SolicitudMatriculacion extends Documento {

    public SolicitudMatriculacion() {
        super(TipoDocumento.SOLICITUD_MATRICULACION);
    }

    @Override
    public void visualiza() {
        System.out.println("=== SOLICITUD DE MATRICULACIÓN ===");
        System.out.println(contenido);
    }

    @Override
    public void imprime() {
        System.out.println("Imprimiendo solicitud de matriculación: " + id);
    }

    @Override
    public String generarContenido(String clienteNombre, String vehiculoInfo, double importe) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fecha = LocalDateTime.now().format(formatter);

        return String.format("""
            ╔════════════════════════════════════════════╗
            ║    SOLICITUD DE MATRICULACIÓN              ║
            ╚════════════════════════════════════════════╝
            
            Solicitante: %s
            Vehículo a matricular: %s
            Fecha de solicitud: %s
            
            Solicitud ID: %s
            
            Se solicita la matriculación del vehículo arriba
            mencionado conforme a la normativa vigente.
            """, clienteNombre, vehiculoInfo, fecha, id.substring(0, 8));
    }
}
