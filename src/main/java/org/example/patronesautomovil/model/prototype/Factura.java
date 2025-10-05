package org.example.patronesautomovil.model.prototype;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Factura extends Documento {

    public Factura() {
        super(TipoDocumento.FACTURA);
    }

    @Override
    public void visualiza() {
        System.out.println("=== FACTURA ===");
        System.out.println(contenido);
    }

    @Override
    public void imprime() {
        System.out.println("Imprimiendo factura: " + id);
    }

    @Override
    public String generarContenido(String clienteNombre, String vehiculoInfo, double importe) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fecha = LocalDateTime.now().format(formatter);
        double iva = importe * 0.16;
        double total = importe + iva;

        return String.format("""
            ╔════════════════════════════════════════════╗
            ║              FACTURA                       ║
            ╚════════════════════════════════════════════╝
            
            Cliente: %s
            Fecha: %s
            
            CONCEPTO:
            %s
            
            Subtotal:        $%.2f
            IVA (16%%):       $%.2f
            ────────────────────────
            TOTAL:           $%.2f
            
            Factura ID: %s
            """, clienteNombre, fecha, vehiculoInfo, importe, iva, total, id.substring(0, 8));
    }
}