package org.example.patronesautomovil.model.prototype;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CertificadoCesion extends Documento {

    public CertificadoCesion() {
        super(TipoDocumento.CERTIFICADO_CESION);
    }

    @Override
    public void visualiza() {
        System.out.println("=== CERTIFICADO DE CESIÓN ===");
        System.out.println(contenido);
    }

    @Override
    public void imprime() {
        System.out.println("Imprimiendo certificado de cesión: " + id);
    }

    @Override
    public String generarContenido(String clienteNombre, String vehiculoInfo, double importe) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fecha = LocalDateTime.now().format(formatter);

        return String.format("""
            ╔════════════════════════════════════════════╗
            ║      CERTIFICADO DE CESIÓN                 ║
            ╚════════════════════════════════════════════╝
            
            Por el presente documento se certifica la cesión de:
            
            Vehículo: %s
            Al nuevo propietario: %s
            Importe de la transacción: $%.2f
            Fecha de cesión: %s
            
            Certificado ID: %s
            """, vehiculoInfo, clienteNombre, importe, fecha, id.substring(0, 8));
    }
}