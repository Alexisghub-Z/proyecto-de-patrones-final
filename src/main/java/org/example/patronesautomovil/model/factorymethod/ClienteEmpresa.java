package org.example.patronesautomovil.model.factorymethod;

public class ClienteEmpresa extends Cliente {
    private String razonSocial;
    private String rfc;

    public ClienteEmpresa(String nombre, String apellido, String email,
                          String telefono, String direccion, double limiteCredito) {
        super(nombre, apellido, email, telefono, direccion);
        this.tipoCliente = TipoCliente.EMPRESA;
        this.limiteCredito = limiteCredito;
        this.razonSocial = nombre; // Por defecto
    }

    @Override
    protected Pedido creaPedido(double importe, String vehiculoId) {
        return new PedidoEmpresa(importe, this.id, vehiculoId, this.limiteCredito);
    }

    // Getters y Setters específicos
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
}
