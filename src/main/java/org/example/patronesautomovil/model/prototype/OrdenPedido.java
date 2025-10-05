package org.example.patronesautomovil.model.prototype;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrdenPedido extends Documento {

    public OrdenPedido() {
        super(TipoDocumento.ORDEN_PEDIDO);
    }

    @Override
    public void visualiza() {
        System.out.println("=== ORDEN DE PEDIDO ===");
        System.out.println(contenido);
    }

    @Override
    public void imprime() {
        System.out.println("Imprimiendo orden de pedido: " + id);
    }

    @Override
    public String generarContenido(String clienteNombre, String vehiculoInfo, double importe) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fecha = LocalDateTime.now().format(formatter);

        return String.format("""
            ╔════════════════════════════════════════════╗
            ║         ORDEN DE PEDIDO                    ║
            ╚════════════════════════════════════════════╝
            
            Cliente: %s
            Vehículo: %s
            Importe: $%.2f
            Fecha: %s
            
            Orden ID: %s
            """, clienteNombre, vehiculoInfo, importe, fecha, id.substring(0, 8));
    }
}