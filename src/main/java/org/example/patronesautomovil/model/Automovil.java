// src/main/java/org/example/patronesautomovil/model/Automovil.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;
import org.example.patronesautomovil.util.Validador;
import java.time.LocalDate;
import java.util.UUID;

public abstract class Automovil {
    protected String imagenUrl;
    protected String id;
    protected String modelo;
    protected String color;
    protected int potencia; // en CV
    protected double espacio; // en m³
    protected TipoEnergia tipoEnergia;
    protected double precio;
    protected int año;
    protected EstadoVehiculo estado;
    protected LocalDate fechaRegistro;
    protected String marca;
    protected int kilometraje;

    public Automovil(String modelo, String color, int potencia, double espacio,
                     double precio, String marca, int año) throws VehiculoException {

        // Validaciones
        if (!Validador.validarModelo(modelo)) {
            throw new VehiculoException("Modelo inválido");
        }
        if (!Validador.validarColor(color)) {
            throw new VehiculoException("Color inválido");
        }
        if (!Validador.validarPotencia(potencia)) {
            throw new VehiculoException("Potencia inválida (debe ser entre 1 y 1500 CV)");
        }
        if (!Validador.validarEspacio(espacio)) {
            throw new VehiculoException("Espacio inválido");
        }
        if (!Validador.validarPrecio(precio)) {
            throw new VehiculoException("Precio inválido");
        }
        if (!Validador.validarMarca(marca)) {
            throw new VehiculoException("Marca inválida");
        }
        if (!Validador.validarAño(año)) {
            throw new VehiculoException("Año inválido");
        }

        this.id = UUID.randomUUID().toString();
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
        this.espacio = espacio;
        this.precio = precio;
        this.marca = marca;
        this.año = año;
        this.estado = EstadoVehiculo.DISPONIBLE;
        this.fechaRegistro = LocalDate.now();
        this.kilometraje = 0;
    }

    public abstract void mostrarCaracteristicas();
    public abstract double calcularConsumo();
    public abstract String obtenerTipoMotor();

    // Getters
    public String getId() { return id; }
    public String getModelo() { return modelo; }
    public String getColor() { return color; }
    public int getPotencia() { return potencia; }
    public double getEspacio() { return espacio; }
    public TipoEnergia getTipoEnergia() { return tipoEnergia; }
    public double getPrecio() { return precio; }
    public int getAño() { return año; }
    public EstadoVehiculo getEstado() { return estado; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public String getMarca() { return marca; }
    public int getKilometraje() { return kilometraje; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setEstado(EstadoVehiculo estado) { this.estado = estado; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }

    public void setPrecio(double precio) throws VehiculoException {
        if (!Validador.validarPrecio(precio)) {
            throw new VehiculoException("Precio inválido");
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d | %s | $%,.2f",
                marca, modelo, año, tipoEnergia.getDescripcion(), precio);
    }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
}
